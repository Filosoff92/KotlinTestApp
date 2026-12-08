package com.example.kotlintestapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.CheckBox
import android.widget.LinearLayout
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.kotlintestapp.database.AnswerEntity
import com.example.kotlintestapp.database.DatabaseProvider
import com.example.kotlintestapp.database.QuestionEntity
import com.example.kotlintestapp.database.QuizData
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class TestFragment : Fragment() {

    private lateinit var progressText: TextView
    private lateinit var questionText: TextView
    private lateinit var answersContainer: LinearLayout
    private lateinit var answerButton: Button

    private var questions = listOf<QuestionEntity>()
    private var currentAnswers = listOf<AnswerEntity>()
    private var currentQuestionIndex = 0
    private var score = 0

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_test, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        progressText = view.findViewById(R.id.txt_progress)
        questionText = view.findViewById(R.id.txt_question)
        answersContainer = view.findViewById(R.id.answers_container)
        answerButton = view.findViewById(R.id.btn_answer)

        loadQuestions()
    }

    private fun loadQuestions() {
        viewLifecycleOwner.lifecycleScope.launch {
            try {
                val dao = DatabaseProvider.getDatabase(requireContext()).quizDao()

                val loadedQuestions = withContext(Dispatchers.IO) {
                    QuizData.fillDatabase(dao)
                    dao.getAllQuestions()
                }

                questions = loadedQuestions

                if (questions.isNotEmpty()) {
                    showQuestion()
                } else {
                    Toast.makeText(
                        requireContext(),
                        "Вопросы не найдены",
                        Toast.LENGTH_LONG
                    ).show()
                }
            } catch (e: Exception) {
                Toast.makeText(
                    requireContext(),
                    "Ошибка загрузки вопросов: ${e.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    private fun showQuestion() {
        if (currentQuestionIndex >= questions.size) return

        val question = questions[currentQuestionIndex]

        progressText.text =
            "Вопрос ${currentQuestionIndex + 1} из ${questions.size}"

        questionText.text = question.questionText
        answersContainer.removeAllViews()
        answerButton.isEnabled = false

        viewLifecycleOwner.lifecycleScope.launch {
            try {
                val dao = DatabaseProvider
                    .getDatabase(requireContext())
                    .quizDao()

                currentAnswers = withContext(Dispatchers.IO) {
                    dao.getAnswersForQuestion(question.id)
                }

                if (question.multipleChoice) {
                    currentAnswers.forEach { answer ->
                        val checkBox = CheckBox(requireContext()).apply {
                            text = answer.answerText
                            textSize = 16f
                            setPadding(8, 16, 8, 16)
                            tag = answer.id
                        }

                        answersContainer.addView(checkBox)
                    }
                } else {
                    val radioGroup = RadioGroup(requireContext()).apply {
                        orientation = RadioGroup.VERTICAL
                    }

                    currentAnswers.forEach { answer ->
                        val radioButton = RadioButton(requireContext()).apply {
                            id = View.generateViewId()
                            text = answer.answerText
                            textSize = 16f
                            setPadding(8, 16, 8, 16)
                            tag = answer.id
                        }

                        radioGroup.addView(radioButton)
                    }

                    answersContainer.addView(radioGroup)
                }

                answerButton.isEnabled = true

            } catch (e: Exception) {
                Toast.makeText(
                    requireContext(),
                    "Ошибка загрузки ответов: ${e.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
        }

        answerButton.setOnClickListener {
            checkAnswer(question)
        }
    }

    private fun checkAnswer(question: QuestionEntity) {
        val selectedIds = mutableSetOf<Int>()

        if (question.multipleChoice) {
            for (i in 0 until answersContainer.childCount) {
                val checkBox = answersContainer.getChildAt(i) as CheckBox

                if (checkBox.isChecked) {
                    selectedIds.add(checkBox.tag as Int)
                }
            }
        } else {
            val radioGroup =
                answersContainer.getChildAt(0) as? RadioGroup

            val selectedId = radioGroup?.checkedRadioButtonId ?: -1

            if (selectedId != -1) {
                val selectedButton =
                    radioGroup?.findViewById<RadioButton>(selectedId)

                selectedButton?.let {
                    selectedIds.add(it.tag as Int)
                }
            }
        }

        if (selectedIds.isEmpty()) {
            Toast.makeText(
                requireContext(),
                "Выберите ответ",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        // Сохраняем выбранные ответы пользователя
        val preferences = requireActivity().getSharedPreferences(
            "QuizResults",
            android.content.Context.MODE_PRIVATE
        )

        preferences.edit()
            .putStringSet(
                "question_${question.id}",
                selectedIds.map { it.toString() }.toSet()
            )
            .apply()

        // Получаем правильные ответы
        val correctIds = currentAnswers
            .filter { it.isCorrect }
            .map { it.id }
            .toSet()

        // Начисляем балл за полностью правильный ответ
        if (selectedIds == correctIds) {
            score++
        }

        answerButton.isEnabled = false
        currentQuestionIndex++

        if (currentQuestionIndex < questions.size) {
            showQuestion()
        } else {
            val bundle = Bundle().apply {
                putInt("score", score)
            }

            findNavController().navigate(
                R.id.action_testFragment_to_resultFragment,
                bundle
            )
        }
    }
}
