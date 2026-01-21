package com.example.bowlingopponent

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private lateinit var textResult: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        textResult = findViewById(R.id.text_result)
        val rollButton: Button = findViewById(R.id.roll_button)

        rollButton.setOnClickListener {
            rollAndDisplayResult()
        }
    }

    private fun rollDice(): Int {
        return Random.nextInt(1, 11)
    }

    private fun rollAndDisplayResult() {
        val firstNumber = rollDice()
        var result = ""

        when (firstNumber) {
            in 1..6 -> { // Hit Middle
                result += "First Roll: $firstNumber (Hit Middle)\n"
                val newNum = rollDice()
                when (newNum) {
                    in 1..5 -> result += "Second Roll: $newNum -> Strike"
                    6 -> { // HP
                        result += "Second Roll: $newNum -> HP\n"
                        val hpNum = rollDice()
                        result += "Third Roll: $hpNum -> " + when (hpNum) {
                            in 1..5 -> "15"
                            6 -> "miss-5"
                            7 -> "5-miss"
                            8 -> "3-5"
                            9 -> "5-2"
                            10 -> "miss-3"
                            else -> ""
                        }
                    }
                    7 -> { // LC
                        result += "Second Roll: $newNum -> LC\n"
                        val lcNum = rollDice()
                        result += "Third Roll: $lcNum -> " + when (lcNum) {
                            in 1..7 -> "Spare"
                            8, 9 -> "miss-2"
                            10 -> "miss-miss"
                            else -> ""
                        }
                    }
                    8 -> { // RC
                        result += "Second Roll: $newNum -> RC\n"
                        val rcNum = rollDice()
                        result += "Third Roll: $rcNum -> " + when (rcNum) {
                            in 1..7 -> "Spare"
                            8, 9 -> "miss-2"
                            10 -> "miss-miss"
                            else -> ""
                        }
                    }
                    9 -> { // Chop-Off
                        result += "Second Roll: $newNum -> Chop-Off\n"
                        val chopNum = rollDice()
                        result += "Third Roll: $chopNum -> " + when (chopNum) {
                            in 1..6 -> "Spare"
                            7 -> "3-2"
                            8 -> "miss-5"
                            9 -> "2-3"
                            10 -> "miss-miss"
                            else -> ""
                        }
                    }
                    10 -> { // Aces
                        result += "Second Roll: $newNum -> Aces\n"
                        val acesNum = rollDice()
                        result += "Third Roll: $acesNum -> " + when (acesNum) {
                            in 1..6 -> "15"
                            7 -> "miss-2"
                            8, 9 -> "2-miss"
                            10 -> "miss-miss"
                            else -> ""
                        }
                    }
                }
            }
            in 7..10 -> { // Miss Middle
                result += "First Roll: $firstNumber (Miss Middle)\n"
                val newNum = rollDice()
                result += "Second Roll: $newNum -> " + when (newNum) {
                    in 1..4 -> "5-Spare"
                    5 -> "3-Spare"
                    in 6..7 -> "5-5-5"
                    8 -> "5-5-miss"
                    9 -> "5-miss-5"
                    10 -> "3-10-miss"
                    else -> ""
                }
            }
        }
        textResult.text = result
    }
}
