const mongoose = require('mongoose');

const questionSchema = new mongoose.Schema({
  categoryId: {
    type: mongoose.Schema.Types.ObjectId,
    ref: 'Category',
    required: [true, 'Category ID is required']
  },
  questionText: {
    type: String,
    required: [true, 'Question text is required'],
    trim: true,
    maxlength: [2000, 'Question text cannot exceed 2000 characters']
  },
  options: [{
    type: String,
    required: true,
    trim: true,
    maxlength: [500, 'Option cannot exceed 500 characters']
  }],
  correctAnswer: {
    type: Number,
    required: [true, 'Correct answer index is required'],
    min: [0, 'Correct answer index must be 0 or greater'],
    validate: {
      validator: function(value) {
        return value < this.options.length;
      },
      message: 'Correct answer index must be less than options length'
    }
  },
  explanation: {
    type: String,
    trim: true,
    maxlength: [1000, 'Explanation cannot exceed 1000 characters']
  },
  difficulty: {
    type: String,
    enum: ['EASY', 'MEDIUM', 'HARD'],
    default: 'MEDIUM'
  },
  year: {
    type: Number,
    min: [1990, 'Year must be 1990 or later'],
    max: [new Date().getFullYear(), 'Year cannot be in the future']
  },
  tags: [{
    type: String,
    trim: true,
    lowercase: true
  }],
  isActive: {
    type: Boolean,
    default: true
  },
  attemptCount: {
    type: Number,
    default: 0,
    min: 0
  },
  correctCount: {
    type: Number,
    default: 0,
    min: 0
  },
  source: {
    type: String,
    trim: true,
    maxlength: [100, 'Source cannot exceed 100 characters']
  },
  createdBy: {
    type: mongoose.Schema.Types.ObjectId,
    ref: 'User'
  }
}, {
  timestamps: true,
  toJSON: { virtuals: true },
  toObject: { virtuals: true }
});

// Virtual for success rate
questionSchema.virtual('successRate').get(function() {
  if (this.attemptCount === 0) return 0;
  return Math.round((this.correctCount / this.attemptCount) * 100);
});

// Indexes for performance
questionSchema.index({ categoryId: 1 });
questionSchema.index({ difficulty: 1 });
questionSchema.index({ year: -1 });
questionSchema.index({ tags: 1 });
questionSchema.index({ isActive: 1 });
questionSchema.index({ createdAt: -1 });

// Text index for search functionality
questionSchema.index({
  questionText: 'text',
  explanation: 'text',
  tags: 'text'
});

// Validate options array
questionSchema.pre('save', function(next) {
  if (this.options.length < 2) {
    return next(new Error('Question must have at least 2 options'));
  }
  if (this.options.length > 6) {
    return next(new Error('Question cannot have more than 6 options'));
  }
  next();
});

// Update attempt statistics
questionSchema.methods.recordAttempt = function(isCorrect) {
  this.attemptCount += 1;
  if (isCorrect) {
    this.correctCount += 1;
  }
  return this.save();
};

module.exports = mongoose.model('Question', questionSchema);
