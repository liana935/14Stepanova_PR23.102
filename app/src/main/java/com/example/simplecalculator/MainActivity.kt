package com.example.simplecalculator

import android.os.Bundle
import android.text.TextUtils
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var etNum1: EditText
    private lateinit var etNum2: EditText
    private lateinit var tvResult: TextView
    private lateinit var btnAdd: Button
    private lateinit var btnSub: Button
    private lateinit var btnMult: Button
    private lateinit var btnDiv: Button
    private lateinit var btnClear: Button
    private lateinit var btnQuit: Button

    private var oper = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Находим элементы
        etNum1 = findViewById(R.id.etNum1)
        etNum2 = findViewById(R.id.etNum2)
        tvResult = findViewById(R.id.tvResult)
        btnAdd = findViewById(R.id.btnAdd)
        btnSub = findViewById(R.id.btnSub)
        btnMult = findViewById(R.id.btnMult)
        btnDiv = findViewById(R.id.btnDiv)
        btnClear = findViewById(R.id.btnClear)
        btnQuit = findViewById(R.id.btnQuit)

        // Обработчики кнопок
        btnAdd.setOnClickListener { calculate('+') }
        btnSub.setOnClickListener { calculate('-') }
        btnMult.setOnClickListener { calculate('*') }
        btnDiv.setOnClickListener { calculate('/') }

        // Кнопка очистки
        btnClear.setOnClickListener {
            etNum1.setText("")
            etNum2.setText("")
            tvResult.text = "Результат"
        }

        // Кнопка выхода
        btnQuit.setOnClickListener {
            finish()
        }
    }

    private fun calculate(op: Char) {
        // Проверяем поля на пустоту
        if (TextUtils.isEmpty(etNum1.text.toString()) ||
            TextUtils.isEmpty(etNum2.text.toString())
        ) {
            Toast.makeText(this, "Введите оба числа!", Toast.LENGTH_SHORT).show()
            return
        }

        // Читаем числа
        val num1 = etNum1.text.toString().toFloat()
        val num2 = etNum2.text.toString().toFloat()
        var result = 0f

        // Определяем операцию
        when (op) {
            '+' -> {
                oper = "+"
                result = num1 + num2
            }
            '-' -> {
                oper = "−"
                result = num1 - num2
            }
            '*' -> {
                oper = "×"
                result = num1 * num2
            }
            '/' -> {
                // Проверка деления на ноль
                if (num2 == 0f) {
                    tvResult.text = "Ошибка: деление на 0"
                    return
                }
                oper = "÷"
                result = num1 / num2
            }
        }

        // Формируем строку вывода
        tvResult.text = "$num1 $oper $num2 = $result"
    }
}