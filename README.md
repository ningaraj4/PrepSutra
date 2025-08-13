# PrepSutra - Complete UPSC Preparation Platform

A full-scale Android application with Node.js backend API system designed to handle millions of users efficiently. PrepSutra provides comprehensive UPSC preparation tools including quizzes, mock tests, news summaries, study planners, and progress tracking.

## 🚀 Features

### Android App Features
- **Authentication**: Email/password + Google Sign-In integration
- **Quiz System**: MCQs with different difficulty levels and categories
- **Mock Tests**: Timed practice tests with detailed analytics
- **Study Planner**: Personalized study plans with progress tracking
- **News Summarizer**: UPSC-relevant news with AI-powered summaries
- **PYQ Analyzer**: Previous year questions with detailed explanations
- **Progress Tracking**: Comprehensive analytics and performance metrics
- **Bookmarks**: Save important questions and articles
- **Leaderboards**: Compete with other users
- **Offline Support**: Last-synced data available offline
- **Dark Mode**: Eye-friendly interface
- **Push Notifications**: Updates and reminders

### Backend API Features
- **Scalable Architecture**: Node.js + Express + MongoDB Atlas
- **JWT Authentication**: Secure user authentication
- **Google OAuth**: Social login integration
- **RESTful APIs**: Well-structured API endpoints
- **Data Validation**: Input validation with Joi
- **Rate Limiting**: Protection against abuse
- **Error Handling**: Comprehensive error management
- **Logging**: Winston-based logging system
- **Security**: Helmet, CORS, and encryption
- **Caching**: Redis integration for performance
- **Database Optimization**: Proper indexing and queries

## 🏗️ Architecture

### Android App Architecture
- **Language**: Kotlin
- **UI Framework**: Jetpack Compose + Material 3
- **Architecture Pattern**: MVVM + Clean Architecture
- **Dependency Injection**: Hilt
- **Database**: Room Database (SQLite)
- **Networking**: Retrofit + OkHttp
- **Async Operations**: Coroutines + Flow
- **Image Loading**: Coil
- **Navigation**: Navigation Compose
- **Security**: EncryptedSharedPreferences

### Backend Architecture
- **Runtime**: Node.js
- **Framework**: Express.js
- **Database**: MongoDB Atlas (Cloud)
- **Caching**: Redis (Optional)
- **Authentication**: JWT + Google OAuth
- **Validation**: Joi
- **Security**: Helmet, CORS, Rate Limiting
- **Logging**: Winston
- **Deployment**: Vercel/Render/AWS Lambda

## 📱 Android App Structure

```
app/src/main/java/com/example/prepsutra/
├── data/
│   ├── local/
│   │   ├── entities/          # Room entities
│   │   ├── dao/              # Data Access Objects
│   │   ├── converters/       # Type converters
│   │   └── PrepSutraDatabase.kt
│   ├── remote/
│   │   ├── api/              # Retrofit API interfaces
│   │   └── dto/              # Data Transfer Objects
│   ├── repository/           # Repository implementations
│   └── mappers/              # Data mappers
├── domain/
│   ├── model/                # Domain models
│   ├── repository/           # Repository interfaces
│   └── usecase/              # Business logic
├── presentation/
│   ├── auth/                 # Authentication screens
│   ├── quiz/                 # Quiz screens
│   ├── dashboard/            # Dashboard screens
│   ├── profile/              # Profile screens
│   └── components/           # Reusable UI components
├── di/                       # Dependency injection modules
└── util/                     # Utility classes
```

## 🔧 Backend API Structure

```
backend/
├── models/                   # MongoDB models
├── routes/                   # API routes
├── middleware/               # Custom middleware
├── controllers/              # Route controllers
├── utils/                    # Utility functions
├── config/                   # Configuration files
├── logs/                     # Log files
└── server.js                 # Main server file
```

## 🚀 Getting Started

### Prerequisites
- **Android Development**: Android Studio Arctic Fox or later, Kotlin 1.8+
- **Backend Development**: Node.js 18+, MongoDB Atlas account
- **Optional**: Redis for caching

### Android App Setup

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd PrepSutra
   ```

2. **Open in Android Studio**
   - Open Android Studio
   - Select "Open an existing project"
   - Navigate to the PrepSutra folder

3. **Configure API Base URL**
   - Update the base URL in `NetworkModule.kt`
   - Replace with your backend API URL

4. **Build and Run**
   ```bash
   ./gradlew assembleDebug
   ```

### Backend Setup

1. **Navigate to backend directory**
   ```bash
   cd backend
   ```

2. **Install dependencies**
   ```bash
   npm install
   ```

3. **Environment Configuration**
   ```bash
   cp .env.example .env
   ```
   
   Update `.env` with your configuration:
   - MongoDB Atlas connection string
   - JWT secret key
   - Google OAuth client ID
   - Other optional services

4. **Start the server**
   ```bash
   # Development
   npm run dev
   
   # Production
   npm start
   ```

## 📊 Database Schema

### MongoDB Collections

#### Users Collection
```javascript
{
  _id: ObjectId,
  name: String,
  email: String,
  password: String (hashed),
  googleId: String,
  profileImage: String,
  totalQuestions: Number,
  correctAnswers: Number,
  streak: Number,
  points: Number,
  preferences: Object,
  createdAt: Date,
  updatedAt: Date
}
```

#### Questions Collection
```javascript
{
  _id: ObjectId,
  categoryId: ObjectId,
  questionText: String,
  options: [String],
  correctAnswer: Number,
  explanation: String,
  difficulty: String,
  year: Number,
  tags: [String],
  createdAt: Date,
  updatedAt: Date
}
```

#### Categories Collection
```javascript
{
  _id: ObjectId,
  name: String,
  description: String,
  imageUrl: String,
  color: String,
  sortOrder: Number,
  createdAt: Date,
  updatedAt: Date
}
```

## 🔌 API Endpoints

### Authentication
- `POST /api/auth/register` - User registration
- `POST /api/auth/login` - User login
- `POST /api/auth/google-login` - Google OAuth login
- `POST /api/auth/logout` - User logout
- `GET /api/auth/profile` - Get user profile

### Categories
- `GET /api/categories` - Get all categories
- `POST /api/categories` - Create category (Admin)
- `PUT /api/categories/:id` - Update category (Admin)
- `DELETE /api/categories/:id` - Delete category (Admin)

### Questions
- `GET /api/questions` - Get questions with filters
- `GET /api/questions/random` - Get random questions
- `POST /api/questions/submit` - Submit answer
- `POST /api/questions` - Create question (Admin)
- `PUT /api/questions/:id` - Update question (Admin)

### Progress & Leaderboard
- `POST /api/progress/sync` - Sync user progress
- `GET /api/leaderboard` - Get leaderboard
- `GET /api/leaderboard/me` - Get user rank

## 🚀 Deployment

### Backend Deployment (Vercel)

1. **Install Vercel CLI**
   ```bash
   npm i -g vercel
   ```

2. **Deploy**
   ```bash
   cd backend
   vercel --prod
   ```

3. **Configure Environment Variables**
   - Add all environment variables in Vercel dashboard
   - Update MongoDB Atlas IP whitelist

### Android App Deployment

1. **Generate Release APK**
   ```bash
   ./gradlew assembleRelease
   ```

2. **Generate Signed APK**
   - Create keystore file
   - Configure signing in `app/build.gradle.kts`
   - Build signed APK

## 🔧 Configuration

### MongoDB Atlas Setup
1. Create MongoDB Atlas account
2. Create new cluster
3. Configure network access (IP whitelist)
4. Create database user
5. Get connection string

### Google OAuth Setup
1. Go to Google Cloud Console
2. Create new project or select existing
3. Enable Google+ API
4. Create OAuth 2.0 credentials
5. Add authorized domains

### Redis Setup (Optional)
1. Install Redis locally or use cloud service
2. Update REDIS_URL in environment variables
3. Uncomment Redis code in server.js

## 📈 Performance Optimization

### Backend Optimizations
- **Database Indexing**: Proper indexes on frequently queried fields
- **Caching**: Redis for frequently accessed data
- **Compression**: Gzip compression for responses
- **Rate Limiting**: Prevent API abuse
- **Connection Pooling**: MongoDB connection optimization

### Android App Optimizations
- **Offline-First**: Room database caching
- **Image Optimization**: Coil with proper caching
- **Lazy Loading**: Efficient list rendering
- **Background Sync**: WorkManager for data synchronization
- **Memory Management**: Proper lifecycle handling

## 🧪 Testing

### Backend Testing
```bash
# Run tests
npm test

# Run with coverage
npm run test:coverage
```

### Android Testing
```bash
# Unit tests
./gradlew test

# Instrumentation tests
./gradlew connectedAndroidTest
```

## 📱 APK Build

To build the APK for testing:

```bash
# Debug APK
./gradlew assembleDebug

# Release APK (requires signing configuration)
./gradlew assembleRelease
```

APK will be generated in `app/build/outputs/apk/`

## 🤝 Contributing

1. Fork the repository
2. Create feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit changes (`git commit -m 'Add AmazingFeature'`)
4. Push to branch (`git push origin feature/AmazingFeature`)
5. Open Pull Request

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 🆘 Support

For support and questions:
- Create an issue in the repository
- Contact the development team
- Check the documentation

## 🔮 Future Enhancements

- **AI Integration**: Advanced question recommendations
- **Video Content**: Integration with educational videos
- **Social Features**: Study groups and discussions
- **Advanced Analytics**: Detailed performance insights
- **Multi-language Support**: Regional language support
- **Offline Content**: Downloadable study materials
- **Voice Assistant**: Voice-based quiz interaction

---

**PrepSutra** - Empowering UPSC aspirants with comprehensive preparation tools! 🚀📚
