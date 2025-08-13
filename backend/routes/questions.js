const express = require('express');
const Question = require('../models/Question');
const Category = require('../models/Category');
const { validateQuestion } = require('../middleware/validation');
const { requireAdmin } = require('../middleware/auth');
const router = express.Router();

// @route   GET /api/questions
// @desc    Get questions with filtering and pagination
// @access  Private
router.get('/', async (req, res) => {
  try {
    const {
      category,
      difficulty,
      year,
      page = 1,
      limit = 20,
      search
    } = req.query;

    const pageNum = parseInt(page);
    const limitNum = parseInt(limit);
    const skip = (pageNum - 1) * limitNum;

    // Build query
    let query = { isActive: true };

    if (category) {
      query.categoryId = category;
    }

    if (difficulty) {
      query.difficulty = difficulty;
    }

    if (year) {
      query.year = parseInt(year);
    }

    if (search) {
      query.$text = { $search: search };
    }

    // Execute query with pagination
    const questions = await Question.find(query)
      .populate('categoryId', 'name color')
      .sort({ createdAt: -1 })
      .skip(skip)
      .limit(limitNum)
      .lean();

    const total = await Question.countDocuments(query);
    const totalPages = Math.ceil(total / limitNum);

    res.json({
      success: true,
      questions,
      pagination: {
        total,
        page: pageNum,
        totalPages,
        hasNext: pageNum < totalPages,
        hasPrev: pageNum > 1
      }
    });
  } catch (error) {
    console.error('Get questions error:', error);
    res.status(500).json({
      success: false,
      message: 'Internal server error'
    });
  }
});

// @route   GET /api/questions/random
// @desc    Get random questions for quiz
// @access  Private
router.get('/random', async (req, res) => {
  try {
    const { category, limit = 10, difficulty } = req.query;

    if (!category) {
      return res.status(400).json({
        success: false,
        message: 'Category is required for random questions'
      });
    }

    let query = { categoryId: category, isActive: true };
    if (difficulty) {
      query.difficulty = difficulty;
    }

    const questions = await Question.aggregate([
      { $match: query },
      { $sample: { size: parseInt(limit) } },
      {
        $lookup: {
          from: 'categories',
          localField: 'categoryId',
          foreignField: '_id',
          as: 'category'
        }
      },
      {
        $unwind: '$category'
      }
    ]);

    res.json({
      success: true,
      questions
    });
  } catch (error) {
    console.error('Get random questions error:', error);
    res.status(500).json({
      success: false,
      message: 'Internal server error'
    });
  }
});

// @route   POST /api/questions/submit
// @desc    Submit answer for a question
// @access  Private
router.post('/submit', async (req, res) => {
  try {
    const { questionId, userAnswer, timeSpent } = req.body;

    if (!questionId || userAnswer === undefined) {
      return res.status(400).json({
        success: false,
        message: 'Question ID and user answer are required'
      });
    }

    const question = await Question.findById(questionId);
    if (!question) {
      return res.status(404).json({
        success: false,
        message: 'Question not found'
      });
    }

    const isCorrect = question.correctAnswer === parseInt(userAnswer);
    const points = isCorrect ? getPointsForDifficulty(question.difficulty) : 0;

    // Update question statistics
    await question.recordAttempt(isCorrect);

    // Update user progress
    await req.user.updateProgress(isCorrect, points);

    res.json({
      success: true,
      isCorrect,
      correctAnswer: question.correctAnswer,
      explanation: question.explanation,
      points,
      userStats: {
        totalQuestions: req.user.totalQuestions + 1,
        correctAnswers: req.user.correctAnswers + (isCorrect ? 1 : 0),
        points: req.user.points + points,
        streak: isCorrect ? req.user.streak + 1 : 0
      }
    });
  } catch (error) {
    console.error('Submit answer error:', error);
    res.status(500).json({
      success: false,
      message: 'Internal server error'
    });
  }
});

// @route   POST /api/questions
// @desc    Create a new question (Admin only)
// @access  Private (Admin)
router.post('/', requireAdmin, validateQuestion, async (req, res) => {
  try {
    const questionData = {
      ...req.body,
      createdBy: req.user._id
    };

    // Verify category exists
    const category = await Category.findById(req.body.categoryId);
    if (!category) {
      return res.status(404).json({
        success: false,
        message: 'Category not found'
      });
    }

    const question = new Question(questionData);
    await question.save();

    await question.populate('categoryId', 'name color');

    res.status(201).json({
      success: true,
      message: 'Question created successfully',
      question
    });
  } catch (error) {
    console.error('Create question error:', error);
    res.status(500).json({
      success: false,
      message: 'Internal server error'
    });
  }
});

// @route   PUT /api/questions/:id
// @desc    Update a question (Admin only)
// @access  Private (Admin)
router.put('/:id', requireAdmin, validateQuestion, async (req, res) => {
  try {
    const question = await Question.findByIdAndUpdate(
      req.params.id,
      req.body,
      { new: true, runValidators: true }
    ).populate('categoryId', 'name color');

    if (!question) {
      return res.status(404).json({
        success: false,
        message: 'Question not found'
      });
    }

    res.json({
      success: true,
      message: 'Question updated successfully',
      question
    });
  } catch (error) {
    console.error('Update question error:', error);
    res.status(500).json({
      success: false,
      message: 'Internal server error'
    });
  }
});

// @route   DELETE /api/questions/:id
// @desc    Delete a question (Admin only)
// @access  Private (Admin)
router.delete('/:id', requireAdmin, async (req, res) => {
  try {
    const question = await Question.findByIdAndUpdate(
      req.params.id,
      { isActive: false },
      { new: true }
    );

    if (!question) {
      return res.status(404).json({
        success: false,
        message: 'Question not found'
      });
    }

    res.json({
      success: true,
      message: 'Question deleted successfully'
    });
  } catch (error) {
    console.error('Delete question error:', error);
    res.status(500).json({
      success: false,
      message: 'Internal server error'
    });
  }
});

// Helper function to calculate points based on difficulty
function getPointsForDifficulty(difficulty) {
  switch (difficulty) {
    case 'EASY': return 5;
    case 'MEDIUM': return 10;
    case 'HARD': return 15;
    default: return 10;
  }
}

module.exports = router;
