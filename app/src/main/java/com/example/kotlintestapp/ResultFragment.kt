package com.example.kotlintestapp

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

        resultText.text = "Правильных ответов: $score из 5"

        restartButton.setOnClickListener {
            findNavController().navigate(
                R.id.action_resultFragment_to_loginFragment
            )
        }
    }
}
