package com.example.prepsutra.presentation.quiz

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizScreen(
    categoryId: String,
    onNavigateBack: () -> Unit
) {
    var currentQuestionIndex by remember { mutableIntStateOf(0) }
    var selectedAnswer by remember { mutableIntStateOf(-1) }
    var isBookmarked by remember { mutableStateOf(false) }
    var showResult by remember { mutableStateOf(false) }
    var score by remember { mutableIntStateOf(0) }
    
    // Mock quiz data
    val questions = remember {
        listOf(
            QuizQuestion(
                id = "1",
                question = "Who was the first President of India?",
                options = listOf(
                    "Dr. Rajendra Prasad",
                    "Dr. A.P.J. Abdul Kalam",
                    "Dr. Sarvepalli Radhakrishnan",
                    "Zakir Hussain"
                ),
                correctAnswer = 0,
                explanation = "Dr. Rajendra Prasad was the first President of India, serving from 1950 to 1962."
            ),
            QuizQuestion(
                id = "2",
                question = "Which article of the Indian Constitution deals with the Right to Equality?",
                options = listOf(
                    "Article 12",
                    "Article 14",
                    "Article 19",
                    "Article 21"
                ),
                correctAnswer = 1,
                explanation = "Article 14 of the Indian Constitution guarantees equality before law and equal protection of laws."
            ),
            QuizQuestion(
                id = "3",
                question = "The Tropic of Cancer passes through how many Indian states?",
                options = listOf(
                    "6 states",
                    "7 states",
                    "8 states",
                    "9 states"
                ),
                correctAnswer = 2,
                explanation = "The Tropic of Cancer passes through 8 Indian states: Gujarat, Rajasthan, Madhya Pradesh, Chhattisgarh, Jharkhand, West Bengal, Tripura, and Mizoram."
            )
        )
    }
    
    val currentQuestion = questions.getOrNull(currentQuestionIndex)
    
    if (showResult) {
        QuizResultScreen(
            score = score,
            totalQuestions = questions.size,
            onRetakeQuiz = {
                currentQuestionIndex = 0
                selectedAnswer = -1
                showResult = false
                score = 0
            },
            onNavigateBack = onNavigateBack
        )
    } else {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            // Top Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 24.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onNavigateBack) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                }
                
                Text(
                    text = "Question ${currentQuestionIndex + 1}/${questions.size}",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium
                )
                
                IconButton(
                    onClick = { isBookmarked = !isBookmarked }
                ) {
                    Icon(
                        if (isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                        contentDescription = "Bookmark",
                        tint = if (isBookmarked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                    )
                }
            }
            
            // Progress Bar
            LinearProgressIndicator(
                progress = (currentQuestionIndex + 1).toFloat() / questions.size,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 32.dp),
                color = MaterialTheme.colorScheme.primary
            )
            
            currentQuestion?.let { question ->
                // Question
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 32.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                ) {
                    Text(
                        text = question.question,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.padding(20.dp),
                        textAlign = TextAlign.Start
                    )
                }
                
                // Options
                question.options.forEachIndexed { index, option ->
                    OptionCard(
                        option = option,
                        isSelected = selectedAnswer == index,
                        onSelect = { selectedAnswer = index },
                        modifier = Modifier.padding(bottom = 12.dp)
                    )
                }
                
                Spacer(modifier = Modifier.weight(1f))
                
                // Submit Button
                Button(
                    onClick = {
                        if (selectedAnswer == question.correctAnswer) {
                            score++
                        }
                        
                        if (currentQuestionIndex < questions.size - 1) {
                            currentQuestionIndex++
                            selectedAnswer = -1
                        } else {
                            showResult = true
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(12.dp),
                    enabled = selectedAnswer != -1
                ) {
                    Text(
                        text = if (currentQuestionIndex < questions.size - 1) "Next Question" else "Finish Quiz",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OptionCard(
    option: String,
    isSelected: Boolean,
    onSelect: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onSelect,
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) 
                MaterialTheme.colorScheme.primaryContainer 
            else 
                MaterialTheme.colorScheme.surface
        ),
        border = if (isSelected) 
            CardDefaults.outlinedCardBorder().copy(
                brush = null,
                width = 2.dp
            ) 
        else null
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            RadioButton(
                selected = isSelected,
                onClick = onSelect,
                colors = RadioButtonDefaults.colors(
                    selectedColor = MaterialTheme.colorScheme.primary
                )
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = option,
                fontSize = 16.sp,
                color = if (isSelected) 
                    MaterialTheme.colorScheme.onPrimaryContainer 
                else 
                    MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
fun QuizResultScreen(
    score: Int,
    totalQuestions: Int,
    onRetakeQuiz: () -> Unit,
    onNavigateBack: () -> Unit
) {
    val percentage = (score.toFloat() / totalQuestions * 100).toInt()
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Result Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 32.dp),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Quiz Completed!",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Text(
                    text = "$score/$totalQuestions",
                    fontSize = 48.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                
                Text(
                    text = "$percentage% Accuracy",
                    fontSize = 18.sp,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }
        
        // Action Buttons
        Button(
            onClick = onRetakeQuiz,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .padding(bottom = 12.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(
                text = "Retake Quiz",
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
        
        OutlinedButton(
            onClick = onNavigateBack,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(
                text = "Back to Dashboard",
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

data class QuizQuestion(
    val id: String,
    val question: String,
    val options: List<String>,
    val correctAnswer: Int,
    val explanation: String
)
