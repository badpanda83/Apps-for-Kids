package com.brainbreak.challenge

import com.brainbreak.data.Difficulty
import kotlin.random.Random

data class MathProblem(
    val question: String,
    val choices: List<Int>,
    val correctIndex: Int
)

object MathProblemGenerator {

    fun generate(difficulty: Difficulty): MathProblem {
        return when (difficulty) {
            Difficulty.EASY -> generateEasy()
            Difficulty.MEDIUM -> generateMedium()
            Difficulty.HARD -> generateHard()
        }
    }

    private fun generateEasy(): MathProblem {
        val a = Random.nextInt(1, 10)
        val b = Random.nextInt(1, 10)
        val useAddition = Random.nextBoolean()
        return if (useAddition) {
            buildProblem("$a + $b", a + b)
        } else {
            val (big, small) = if (a >= b) a to b else b to a
            buildProblem("$big - $small", big - small)
        }
    }

    private fun generateMedium(): MathProblem {
        val type = Random.nextInt(3)
        return when (type) {
            0 -> { // Two-digit addition
                val a = Random.nextInt(10, 100)
                val b = Random.nextInt(10, 100)
                buildProblem("$a + $b", a + b)
            }
            1 -> { // Two-digit subtraction
                val a = Random.nextInt(20, 100)
                val b = Random.nextInt(10, a)
                buildProblem("$a - $b", a - b)
            }
            else -> { // Simple multiplication (tables up to 5)
                val a = Random.nextInt(2, 6)
                val b = Random.nextInt(2, 10)
                buildProblem("$a × $b", a * b)
            }
        }
    }

    private fun generateHard(): MathProblem {
        val useMultiplication = Random.nextBoolean()
        return if (useMultiplication) {
            val a = Random.nextInt(6, 13)
            val b = Random.nextInt(6, 13)
            buildProblem("$a × $b", a * b)
        } else {
            val b = Random.nextInt(2, 13)
            val answer = Random.nextInt(2, 13)
            val a = b * answer
            buildProblem("$a ÷ $b", answer)
        }
    }

    private fun buildProblem(questionText: String, correct: Int): MathProblem {
        val wrongAnswers = mutableSetOf<Int>()
        while (wrongAnswers.size < 3) {
            val offset = Random.nextInt(-5, 6)
            val candidate = correct + offset
            if (candidate != correct && candidate >= 0) {
                wrongAnswers.add(candidate)
            }
        }
        val allChoices = (wrongAnswers.toList() + correct).shuffled()
        val correctIndex = allChoices.indexOf(correct)
        return MathProblem(
            question = "$questionText = ?",
            choices = allChoices,
            correctIndex = correctIndex
        )
    }
}
