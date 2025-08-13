const Joi = require('joi');

const validateRegister = (req, res, next) => {
  const schema = Joi.object({
    name: Joi.string().min(2).max(50).required().messages({
      'string.min': 'Name must be at least 2 characters long',
      'string.max': 'Name cannot exceed 50 characters',
      'any.required': 'Name is required'
    }),
    email: Joi.string().email().required().messages({
      'string.email': 'Please provide a valid email address',
      'any.required': 'Email is required'
    }),
    password: Joi.string().min(6).required().messages({
      'string.min': 'Password must be at least 6 characters long',
      'any.required': 'Password is required'
    })
  });

  const { error } = schema.validate(req.body);
  if (error) {
    return res.status(400).json({
      success: false,
      message: error.details[0].message
    });
  }
  next();
};

const validateLogin = (req, res, next) => {
  const schema = Joi.object({
    email: Joi.string().email().required().messages({
      'string.email': 'Please provide a valid email address',
      'any.required': 'Email is required'
    }),
    password: Joi.string().required().messages({
      'any.required': 'Password is required'
    })
  });

  const { error } = schema.validate(req.body);
  if (error) {
    return res.status(400).json({
      success: false,
      message: error.details[0].message
    });
  }
  next();
};

const validateQuestion = (req, res, next) => {
  const schema = Joi.object({
    categoryId: Joi.string().required().messages({
      'any.required': 'Category ID is required'
    }),
    questionText: Joi.string().min(10).max(2000).required().messages({
      'string.min': 'Question text must be at least 10 characters long',
      'string.max': 'Question text cannot exceed 2000 characters',
      'any.required': 'Question text is required'
    }),
    options: Joi.array().items(Joi.string().min(1).max(500)).min(2).max(6).required().messages({
      'array.min': 'Question must have at least 2 options',
      'array.max': 'Question cannot have more than 6 options',
      'any.required': 'Options are required'
    }),
    correctAnswer: Joi.number().integer().min(0).required().messages({
      'number.min': 'Correct answer index must be 0 or greater',
      'any.required': 'Correct answer index is required'
    }),
    explanation: Joi.string().max(1000).optional(),
    difficulty: Joi.string().valid('EASY', 'MEDIUM', 'HARD').default('MEDIUM'),
    year: Joi.number().integer().min(1990).max(new Date().getFullYear()).optional(),
    tags: Joi.array().items(Joi.string().max(50)).optional()
  });

  const { error } = schema.validate(req.body);
  if (error) {
    return res.status(400).json({
      success: false,
      message: error.details[0].message
    });
  }
  next();
};

const validateCategory = (req, res, next) => {
  const schema = Joi.object({
    name: Joi.string().min(2).max(100).required().messages({
      'string.min': 'Category name must be at least 2 characters long',
      'string.max': 'Category name cannot exceed 100 characters',
      'any.required': 'Category name is required'
    }),
    description: Joi.string().min(10).max(500).required().messages({
      'string.min': 'Description must be at least 10 characters long',
      'string.max': 'Description cannot exceed 500 characters',
      'any.required': 'Description is required'
    }),
    imageUrl: Joi.string().uri().optional(),
    sortOrder: Joi.number().integer().min(0).default(0),
    color: Joi.string().pattern(/^#([A-Fa-f0-9]{6}|[A-Fa-f0-9]{3})$/).default('#6366f1'),
    icon: Joi.string().max(50).optional()
  });

  const { error } = schema.validate(req.body);
  if (error) {
    return res.status(400).json({
      success: false,
      message: error.details[0].message
    });
  }
  next();
};

module.exports = {
  validateRegister,
  validateLogin,
  validateQuestion,
  validateCategory
};
