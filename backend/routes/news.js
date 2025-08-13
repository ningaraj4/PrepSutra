const express = require('express');
const router = express.Router();

// @route   GET /api/news
// @desc    Get news articles with pagination
// @access  Private
router.get('/', async (req, res) => {
  try {
    const { category, page = 1, limit = 20 } = req.query;
    
    // Mock news data for now - in production, this would fetch from database
    const mockNews = [
      {
        _id: '1',
        title: 'UPSC Civil Services Exam 2024: Important Updates',
        content: 'Latest updates regarding UPSC Civil Services examination...',
        summary: 'Key changes in UPSC exam pattern and syllabus',
        category: 'UPSC Updates',
        source: 'UPSC Official',
        publishedAt: new Date().toISOString(),
        createdAt: new Date().toISOString()
      }
    ];

    res.json({
      success: true,
      articles: mockNews,
      total: mockNews.length,
      page: parseInt(page),
      totalPages: 1
    });
  } catch (error) {
    console.error('Get news error:', error);
    res.status(500).json({
      success: false,
      message: 'Internal server error'
    });
  }
});

module.exports = router;
