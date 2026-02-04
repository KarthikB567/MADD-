package com.example.pr_1

import android.graphics.Color
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    var fontSize = 20f
    var count = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val layout = findViewById<LinearLayout>(R.id.mainLayout)
        val title = findViewById<TextView>(R.id.txtTitle)

        // GUI COMPONENTS
        findViewById<Button>(R.id.btnFontSize).setOnClickListener {
            fontSize += 2
            title.textSize = fontSize
        }

        findViewById<Button>(R.id.btnFontColor).setOnClickListener {
            title.setTextColor(Color.GREEN)
        }

        findViewById<Button>(R.id.btnBgColor).setOnClickListener {
            layout.setBackgroundColor(Color.BLUE)
        }

        // CHECK IN / CHECK OUT
        val txtCount = findViewById<TextView>(R.id.txtCount)

        findViewById<Button>(R.id.btnIn).setOnClickListener {
            count++
            txtCount.text = count.toString()
        }

        findViewById<Button>(R.id.btnOut).setOnClickListener {
            if (count > 0) count--
            txtCount.text = count.toString()
        }

        // BMI CALCULATOR
        val weight = findViewById<EditText>(R.id.edtWeight)
        val height = findViewById<EditText>(R.id.edtHeight)
        val txtBMI = findViewById<TextView>(R.id.txtBMI)

        findViewById<Button>(R.id.btnBMI).setOnClickListener {
            val w = weight.text.toString().toDouble()
            val h = height.text.toString().toDouble() / 100
            val bmi = w / (h * h)
            txtBMI.text = "Your BMI: %.2f".format(bmi)
        }

        // TEMPERATURE CONVERTER
        val temp = findViewById<EditText>(R.id.edtTemp)
        val txtTemp = findViewById<TextView>(R.id.txtTempResult)

        findViewById<Button>(R.id.btnCelsius).setOnClickListener {
            val f = temp.text.toString().toDouble()
            txtTemp.text = "Celsius: ${(f - 32) * 5 / 9}"
        }

        findViewById<Button>(R.id.btnFahrenheit).setOnClickListener {
            val c = temp.text.toString().toDouble()
            txtTemp.text = "Fahrenheit: ${(c * 9 / 5) + 32}"
        }

        findViewById<Button>(R.id.btnClear).setOnClickListener {
            temp.text.clear()
            txtTemp.text = ""
            txtBMI.text = ""
        }
    }
}
