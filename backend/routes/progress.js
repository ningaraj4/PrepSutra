const express = require('express');
const router = express.Router();

// @route   POST /api/progress/sync
// @desc    Sync user progress
// @access  Private
router.post('/sync', async (req, res) => {
  try {
    const { totalQuestions, correctAnswers, streak, points } = req.body;
    const user = req.user;

    // Update user progress
    user.totalQuestions = Math.max(user.totalQuestions, totalQuestions || 0);
    user.correctAnswers = Math.max(user.correctAnswers, correctAnswers || 0);
    user.streak = streak || user.streak;
    user.points = Math.max(user.points, points || 0);
    user.lastActiveDate = new Date();

    await user.save();

    res.json({
      success: true,
      message: 'Progress synced successfully',
      user
    });
  } catch (error) {
    console.error('Sync progress error:', error);
    res.status(500).json({
      success: false,
      message: 'Internal server error'
    });
  }
});

module.exports = router;
