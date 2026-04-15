package com.pdm0126.taller1_00056024

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.datasource.LoremIpsum
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pdm0126.taller1_00056024.ui.theme.AndroidPediaByMaravillaTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.style.TextAlign

data class Question(
    val id: Int,
    val question: String,
    val options: List<String>,
    val correctAnswer: String,
    val funFact: String
)

val listQuestions = listOf(
    Question(
        id = 1,
        question = "¿En qué año fue fundada Android Inc. y quién fue uno de sus fundadores?",
        options = listOf(
            "2003 - Andy Rubin",
            "2001 - Steve Jobs",
            "2005 - Mark Zuckerberg",
            "2008 - Rich Miner"
        ),
        correctAnswer = "1",
        funFact = "Android inicialmente no iba a ser para teléfonos, sino un sistema para cámaras digitales."
    ),
    Question(
        id = 2,
        question = "¿Qué versión de Android introdujo el rediseño conocido como 'Material You'?",
        options = listOf(
            "Android 7.0 Nougat",
            "Android 10",
            "Android 14",
            "Android 12"
        ),
        correctAnswer = "4",
        funFact = "'Material You' permitió una personalización más profunda de la interfaz de usuario."
    ),
    Question(
        id = 3,
        question = "¿En qué año adquirió Google a Android Inc.?",
        options = listOf(
            "2006",
            "2005",
            "2008",
            "2007"
        ),
        correctAnswer = "2",
        funFact = "Esta adquisición tuvo un monto aproximado de 50 millones de dólares y marcó el inicio del desarrollo de un sistema operativo de codigo abierto basado en Linux"
    )
)


@Composable
fun AndroidPediaApp(modifier: Modifier = Modifier) {
    var currentScreen by rememberSaveable { mutableIntStateOf(1) }
    var score by rememberSaveable { mutableIntStateOf(0) }
    var currentIndex by rememberSaveable { mutableIntStateOf(0) }

    when (currentScreen) {
        1 -> StartScreen(onClickButton = { currentScreen = 2 })
        2 -> QuizScreen(
            question = listQuestions[currentIndex],
            currentIndex = currentIndex,
            totalQuestions = listQuestions.size,
            score = score,
            onAnswerCorrect = {
                score++
            },
            onNext = {
                if (currentIndex < listQuestions.size - 1) {
                    currentIndex++
                } else {
                    currentScreen = 3
                }
            }
        )

        3 -> ResultsScreen(
            score = score,
            total = listQuestions.size,
            onRestart = {
                score = 0
                currentIndex = 0
                currentScreen = 2
            }
        )
    }

}

@Composable
fun StartScreen(
    onClickButton: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(id = R.color.beige))
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.weight(1f))

        Text(
            text = "AndroidPedia",
            fontSize = 40.sp,
            color = colorResource(id = R.color.night_blue),
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 10.dp)
        )
        Text(
            text = "¿Cuánto sabes de Android?",
            color = colorResource(id = R.color.deep_space),
            fontSize = 20.sp
        )
        Spacer(modifier = Modifier.height(30.dp))

        Button(
            onClick = onClickButton,
            shape = RoundedCornerShape(35.dp),
            colors = ButtonDefaults.buttonColors(containerColor = colorResource(id = R.color.blush))
        ) {
            Text(
                text = "Comenzar Quiz",
                fontSize = 17.sp,
                color = colorResource(id = R.color.deep_space),
                modifier = Modifier.padding(top = 5.dp, bottom = 5.dp)
            )
        }

        Spacer(modifier = Modifier.weight(1f))
        Text(
            text = "Stephanie Alessandra Vásquez Maravilla | 00056024",
            fontSize = 15.sp,
            color = colorResource(id = R.color.blush),
            textAlign = TextAlign.Center

        )
        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Composable
fun OptionButton(
    text: String,
    isCorrect: Boolean,
    isSelected: Boolean,
    hasAnswered: Boolean,
    onOptionClick: () -> Unit
) {
    val neutralColor = colorResource(id = R.color.blush)
    val correctColor = colorResource(id = R.color.mystic_green)
    val incorrectColor = colorResource(id = R.color.blush)
    val bodyColor = colorResource(id = R.color.beige)
    val finalColor = when {
        !hasAnswered -> neutralColor
        isCorrect -> correctColor
        isSelected && !isCorrect -> incorrectColor
        else -> neutralColor.copy(alpha = 0.1f)
    }

    Button(
        onClick = onOptionClick,
        enabled = !hasAnswered,
        colors = ButtonDefaults.buttonColors(
            containerColor = finalColor,
            disabledContainerColor = finalColor,
            contentColor = bodyColor
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = text,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun QuizScreen(
    question: Question,
    currentIndex: Int,
    totalQuestions: Int,
    score: Int,
    onAnswerCorrect: () -> Unit,
    onNext: () -> Unit
) {
    var selectedIndex by rememberSaveable { mutableIntStateOf(-1) }
    var hasAnswered by rememberSaveable { mutableStateOf(false) }
    val buttonColor = colorResource(id = R.color.blush)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(id = R.color.beige))
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        if (!hasAnswered) {
            Spacer(modifier = Modifier.weight(1f))
        } else {
            Spacer(modifier = Modifier.height(20.dp))
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 20.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Pregunta ${currentIndex + 1} de $totalQuestions",
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = "Puntaje: $score / $totalQuestions",
                fontWeight = FontWeight.SemiBold
            )
        }

        Spacer(modifier = Modifier.height(15.dp))

        Card(modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp)) {
            Text(
                text = question.question,
                textAlign = TextAlign.Justify
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Row(modifier = Modifier.fillMaxWidth()) {
            question.options.forEachIndexed { index, option ->
                if (index < 2) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .padding(5.dp)
                    ) {
                        OptionButton(
                            text = option,
                            isCorrect = question.correctAnswer == (index + 1).toString(),
                            isSelected = selectedIndex == index,
                            hasAnswered = hasAnswered,
                            onOptionClick = {
                                selectedIndex = index
                                hasAnswered = true
                                if (question.correctAnswer == (index + 1).toString()) onAnswerCorrect()
                            }
                        )
                    }
                }
            }
        }
        Row(modifier = Modifier.fillMaxWidth()) {
            question.options.forEachIndexed { index, option ->
                if (index >= 2) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .padding(5.dp)
                    ) {
                        OptionButton(
                            text = option,
                            isCorrect = question.correctAnswer == (index + 1).toString(),
                            isSelected = selectedIndex == index,
                            hasAnswered = hasAnswered,
                            onOptionClick = {
                                selectedIndex = index
                                hasAnswered = true
                                if (question.correctAnswer == (index + 1).toString()) onAnswerCorrect()
                            }
                        )
                    }
                }
            }
        }
        if (!hasAnswered) {
            Spacer(modifier = Modifier.weight(1f))
        }

        if (hasAnswered) {
            Spacer(modifier = Modifier.height(50.dp))

            Text(
                text = "Fun fact! ",
                fontWeight = FontWeight.SemiBold,
                fontSize = 15.sp,
                textAlign = TextAlign.Left,
                modifier = Modifier.fillMaxWidth()
            )
            Text(
                text = question.funFact,
                fontSize = 15.sp,
                textAlign = TextAlign.Justify
            )

            Button(
                onClick = {
                    selectedIndex = -1
                    hasAnswered = false
                    onNext()
                }, colors = ButtonDefaults.buttonColors(containerColor = buttonColor),
                modifier = Modifier.align(Alignment.End)
            ) {
                Text(if (currentIndex < totalQuestions - 1) "Siguiente" else "Ver resultado")
            }
            Spacer(modifier = Modifier.height(20.dp))
        }
    }

}

@Composable
fun ResultsScreen(
    score: Int,
    total: Int,
    onRestart: () -> Unit
) {
    val buttonColor = colorResource(id = R.color.blush)
    val messageResult = when (score) {
        total -> "¡Eres un experto!"
        2 -> "¡Buen trabajo!"
        else -> "Puedes mejorar, ¡sigue intentando!"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(id = R.color.beige))
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Obtuviste ${score} de ${total}",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = colorResource(id = R.color.night_blue),
        )
        Spacer(modifier = Modifier.height(15.dp))

        Text(
            text = messageResult,
            textAlign = TextAlign.Center,
            fontSize = 20.sp,
            color = colorResource(id = R.color.deep_space)
        )

        Spacer(modifier = Modifier.height(40.dp))

        Button(
            onClick = onRestart,
            colors = ButtonDefaults.buttonColors(containerColor = buttonColor)
        ) {
            Text(
                text = "Reiniciar Quiz",
                fontSize = 20.sp,
                color = colorResource(id = R.color.deep_space),
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AndroidPediaAppPreview() {
    AndroidPediaByMaravillaTheme() {
        AndroidPediaApp()
    }
}