const express = require('express');
const User = require('../models/User');
const router = express.Router();

// @route   GET /api/leaderboard
// @desc    Get leaderboard with top users
// @access  Private
router.get('/', async (req, res) => {
  try {
    const { page = 1, limit = 50 } = req.query;
    const pageNum = parseInt(page);
    const limitNum = parseInt(limit);
    const skip = (pageNum - 1) * limitNum;

    // Get top users by points
    const users = await User.find({ isActive: true })
      .select('name profileImage points totalQuestions correctAnswers')
      .sort({ points: -1, correctAnswers: -1 })
      .skip(skip)
      .limit(limitNum)
      .lean();

    // Add rank to each user
    const leaderboard = users.map((user, index) => ({
      ...user,
      rank: skip + index + 1,
      accuracy: user.totalQuestions > 0 ? Math.round((user.correctAnswers / user.totalQuestions) * 100) : 0
    }));

    const total = await User.countDocuments({ isActive: true });

    res.json({
      success: true,
      leaderboard,
      pagination: {
        total,
        page: pageNum,
        totalPages: Math.ceil(total / limitNum)
      }
    });
  } catch (error) {
    console.error('Get leaderboard error:', error);
    res.status(500).json({
      success: false,
      message: 'Internal server error'
    });
  }
});

// @route   GET /api/leaderboard/me
// @desc    Get current user's rank
// @access  Private
router.get('/me', async (req, res) => {
  try {
    const userId = req.user._id;

    // Count users with higher points
    const higherRankedCount = await User.countDocuments({
      isActive: true,
      $or: [
        { points: { $gt: req.user.points } },
        { 
          points: req.user.points,
          correctAnswers: { $gt: req.user.correctAnswers }
        }
      ]
    });

    const userRank = higherRankedCount + 1;

    res.json({
      success: true,
      rank: userRank,
      user: {
        name: req.user.name,
        profileImage: req.user.profileImage,
        points: req.user.points,
        totalQuestions: req.user.totalQuestions,
        correctAnswers: req.user.correctAnswers,
        accuracy: req.user.accuracy
      }
    });
  } catch (error) {
    console.error('Get user rank error:', error);
    res.status(500).json({
      success: false,
      message: 'Internal server error'
    });
  }
});

module.exports = router;
