package com.example.homework3

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.EditText
import android.widget.Button
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    private var isToggled = false

    private val englishVocabulary = mapOf(
        0 to "zero", 1 to "one", 2 to "two", 3 to "three", 4 to "four", 5 to "five",
        6 to "six", 7 to "seven", 8 to "eight", 9 to "nine", 10 to "ten",
        11 to "eleven", 12 to "twelve", 13 to "thirteen", 14 to "fourteen",
        15 to "fifteen", 16 to "sixteen", 17 to "seventeen", 18 to "eighteen",
        19 to "nineteen",
        20 to "twenty", 30 to "thirty", 40 to "forty", 50 to "fifty",
        60 to "sixty", 70 to "seventy", 80 to "eighty", 90 to "ninety",
        100 to "hundred", 1000 to "thousand"
    )
    private val georgianVocabulary = mapOf(
        0 to "ნული", 1 to "ერთი", 2 to "ორი", 3 to "სამი", 4 to "ოთხი", 5 to "ხუთი", 6 to "ექვსი",
        7 to "შვიდი", 8 to "რვა", 9 to "ცხრა", 10 to "ათი", 11 to "თერთმეტი", 12 to "თორმეტი",
        13 to "ცამეტი", 14 to "თოთხმეტი", 15 to "თხუთმეტი", 16 to "თექვსმეტი",
        17 to "ჩვიდმეტი", 18 to "თვრამეტი", 19 to "ცხრამეტი",
        20 to "ოცი",30 to "ოცდაათი",40 to "ორმოცი",
        50 to "ორმოცდაათი",
        60 to "სამოცი", 70 to "სამოცდაათი", 80 to "ოთხმოცი", 90 to "ოთხმოცდაათი",
        100 to "ასი", 1000 to "ათასი"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val numberInput: EditText = findViewById(R.id.numberInput)
        val convertButton: Button = findViewById(R.id.convertButton)
        val toggleButton: Button = findViewById(R.id.toggleButton)
        val result: TextView = findViewById(R.id.result)

        convertButton.setOnClickListener {
            convertNumber(numberInput, result)
        }

        toggleButton.setOnClickListener {
            toggleToEnglish(toggleButton)
        }
    }

    private fun convertNumber(input: EditText, output: TextView) {
        val inputText = input.text.toString()
        if (inputText.isEmpty()) {
            output.text = "გთხოვთ, შემოიყვანეთ რიცხვი."
            return
        }
        val number = inputText.toIntOrNull()
        if (number == null) {
            output.text = "გთხოვთ, შემოიყვანეთ მხოლოდ რიცხვი."
            return
        }

        if (number < 1 || number > 1000) {
            output.text = "გთხოვთ, შეიყვანოთ რიცხვი [1,1000] სეგმენტიდან."
            return
        }


        val resultWord = convertNumberToWords(number, isToggled)
        output.text = resultWord
    }

    private fun toggleToEnglish(button: Button) {
        isToggled = !isToggled
        if (isToggled) {
            button.text = "Toggle (English)"
        } else {
            button.text = "Toggle (ქართული)"
        }
    }

    private fun convertNumberToWords(number: Int, isEnglish: Boolean): String {
        val map = if (isEnglish) englishVocabulary else georgianVocabulary
        if (number == 1000) {
            return map[1000] ?: "thousand/ათასი"
        }
        val words = mutableListOf<String>()
        val hundreds = number / 100
        var remainder = number % 100


        if (hundreds > 0) {
            if (isEnglish) {
                words.add(map[hundreds] ?: "")
                words.add(map[100] ?: "")
            } else {
                if(hundreds>1&&remainder>0) {

                    words.add(map[hundreds]?.dropLast(1) + map[100]?.dropLast(1) ?: "")
                }
                else if(hundreds>1&&remainder==0){
                    words.add(map[hundreds]?.dropLast(1)+map[100]?:"")
                }
                else if(hundreds==1&&remainder>0){
                    words.add(map[100]?.dropLast(n=1)?:"")
                }
                else if(hundreds==1&&remainder==0){
                    words.add(map[100]?:"")
                }

            }
        }

        if (remainder <= 19&&remainder>0) {
            words.add(map[remainder] ?: "")
        }
        else if(remainder>19){
            if (isEnglish) {
                val tens = (remainder / 10) * 10
                val ones = remainder % 10
                words.add(map[tens] ?: "")
                if (ones > 0) {
                    words.add(map[ones] ?: "")
                }
            } else {

                val baseTwenty = remainder / 20
                val leftover = remainder % 20

                if (baseTwenty > 0) {
                    val georgianTens = baseTwenty * 20
                    if(leftover>0&&leftover<=19) {
                        words.add(map[georgianTens]?.dropLast(1) +"და"+map[leftover] ?: "")
                    } else if(leftover==0){
                        words.add(map[georgianTens]?:"")
                    }

                }

            }

        }


        return words.filter { it.isNotEmpty() }.joinToString(" ")
    }

}