package com.example.test2

import kotlin.math.pow
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.test2.ui.theme.Test2Theme

class MainActivity : ComponentActivity() {
    lateinit var resultTextView: TextView
    lateinit var firstNumber: EditText
    lateinit var secondNumber: EditText
    lateinit var buttonAdd: Button
    lateinit var buttonSub: Button
    lateinit var buttonMulti: Button
    lateinit var buttonDiv: Button
    lateinit var buttonExp: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContentView(R.layout.activity_main)

        resultTextView = findViewById(R.id.resultTextView)
        firstNumber = findViewById(R.id.firstNumber)
        secondNumber = findViewById(R.id.secondNumber)
        buttonAdd = findViewById(R.id.buttonAdd)
        buttonSub = findViewById(R.id.buttonSub)
        buttonMulti = findViewById(R.id.buttonMulti)
        buttonDiv = findViewById(R.id.buttonDiv)
        buttonExp = findViewById(R.id.buttonExp)

        buttonAdd.setOnClickListener {
            val text1 = firstNumber.text.toString()
            val text2= secondNumber.text.toString()

            if(CheckField(text1, text2)) {
                val num1 = text1.toInt()
                val num2 = text2.toInt()
                resultTextView.text = getString(R.string.textResult) + Add(num1, num2).toString()
            }
        }

        buttonSub.setOnClickListener {
            val text1 = firstNumber.text.toString()
            val text2= secondNumber.text.toString()

            if(CheckField(text1, text2)) {
                val num1 = text1.toInt()
                val num2 = text2.toInt()
                resultTextView.text = getString(R.string.textResult) + Sub(num1, num2).toString()
            }
        }

        buttonMulti.setOnClickListener {
            val text1 = firstNumber.text.toString()
            val text2= secondNumber.text.toString()

            if(CheckField(text1, text2)) {
                val num1 = text1.toInt()
                val num2 = text2.toInt()
                resultTextView.text = getString(R.string.textResult) + Multi(num1, num2).toString()
            }
        }

        buttonDiv.setOnClickListener {
            val text1 = firstNumber.text.toString()
            val text2= secondNumber.text.toString()

            if(CheckField(text1, text2)) {
                val num1 = text1.toInt()
                val num2 = text2.toInt()
                resultTextView.text = getString(R.string.textResult) + Div(num1, num2).toString()
            }
        }

        buttonExp.setOnClickListener {
            val text1 = firstNumber.text.toString()
            val text2= secondNumber.text.toString()

            if(CheckField(text1, text2)) {
                val num1 = text1.toInt()
                val num2 = text2.toInt()
                resultTextView.text = getString(R.string.textResult) + Exp(num1, num2).toString()
            }
        }


    }

    override fun onStart() {
        super.onStart()

    }

    override fun onPause() {
        super.onPause()

    }

    fun CheckField(text1: String, text2: String) : Boolean {
        if(text1.isEmpty() || text2.isEmpty()) {
            resultTextView.text = getString(R.string.erEmptyField)
            return false
        }
        return true
    }

    fun Add(a: Int, b: Int): Int{ return a + b }

    fun Sub(a: Int, b: Int): Int{ return a - b }

    fun Multi(a: Int, b: Int): Int{ return a * b }

    fun Div(a: Int, b: Int): Int { return a / b }

    fun Exp(a: Int, b: Int): Int{
        val num1: Float = a.toFloat()
        val num2: Float = b.toFloat()

        return (num1.pow(num2)).toInt()
    }
}