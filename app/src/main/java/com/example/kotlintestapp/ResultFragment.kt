
package com.example.kotlintestapp

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class ResultFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_result, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val resultText = view.findViewById<TextView>(R.id.txt_result)
        val restartButton = view.findViewById<Button>(R.id.btn_restart)

        val score = arguments?.getInt("score") ?: 0

        val finalResult = when (score) {
            in 0..2 -> {
                "Начинающий\n\nПравильных ответов: $score из 5\n\nСтоит повторить учебный материал и попробовать ещё раз."
            }

            in 3..4 -> {
                "Хороший результат!\n\nПравильных ответов: $score из 5\n\nОсновы Kotlin усвоены. Есть небольшие пробелы, которые можно исправить."
            }

            5 -> {
                "Отлично!\n\nПравильных ответов: $score из 5\n\nВсе ответы правильные! Ты отлично знаешь основы Kotlin."
            }

            else -> {
                "Тест завершён\n\nПравильных ответов: $score из 5"
            }
        }

        resultText.text = finalResult

        restartButton.setOnClickListener {

            requireActivity().getSharedPreferences(
                "QuizResults",
                Context.MODE_PRIVATE
            ).edit()
                .clear()
                .apply()

            findNavController().navigate(
                R.id.action_resultFragment_to_loginFragment
            )
        }
    }
}
