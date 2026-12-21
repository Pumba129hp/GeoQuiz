package com.example.geoquiz

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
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
    }
}