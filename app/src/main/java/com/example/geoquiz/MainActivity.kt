package com.example.geoquiz

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.geoquiz.ui.theme.GeoQuizTheme

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val question:TextView = findViewById(R.id.question)

        val buttonTrue:Button = findViewById(R.id.btnTrue)
        val buttonFalse:Button = findViewById(R.id.btnFalse)
        val buttonNext:Button = findViewById(R.id.btnNext)

        val quesList = arrayOf(
            "Canberra is the capital of Australia.", //true
            "The Pacific Ocean is larger than the Atlantic Ocean.", //true
            "The Suez Canal connects the Red Sea and the Indian Ocean.", //false
            "The source of the Nile River is in Egypt.", //false
            "The Amazon River is the longest river in the Americas.", //true
            "Lake Baikal is the world's oldest and deepest freshwater lake." //true
        )

        val answers = booleanArrayOf(true, true, false, false, true, true)

        var currentIndex = 0
        var correctAns = 0
        var isAnswered = false

        fun showQuestion() {
            question.text = quesList[currentIndex]
            isAnswered = false

            buttonTrue.visibility = View.VISIBLE
            buttonFalse.visibility = View.VISIBLE

            if (currentIndex == quesList.size - 1) {
                buttonNext.isEnabled = false
                buttonNext.visibility = View.INVISIBLE
            }
        }

        fun checkAnswer(answer:Boolean) {
            if (isAnswered)
                return

            isAnswered = true

            if (answer == answers[currentIndex])
                correctAns++

            buttonTrue.visibility = View.INVISIBLE
            buttonFalse.visibility = View.INVISIBLE

            if (currentIndex == quesList.size - 1) {
                Toast.makeText(
                    this,
                    "Правильных ответов: $correctAns из ${quesList.size}",
                    Toast.LENGTH_LONG
                ).show()
            }
        }

        buttonTrue.setOnClickListener {
            checkAnswer(true)
        }

        buttonFalse.setOnClickListener {
            checkAnswer(false)
        }

        buttonNext.setOnClickListener {
            if (!isAnswered)
                return@setOnClickListener

            if (currentIndex < quesList.size - 1) {
                currentIndex++
                showQuestion()
            }
        }

        showQuestion() //Start quiz
    }
}