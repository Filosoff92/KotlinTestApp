package com.example.kotlintestapp.database

object QuizData {

    suspend fun fillDatabase(dao: QuizDao) {
        if (dao.getAllQuestions().isNotEmpty()) return

        dao.insertQuestions(
            listOf(
                QuestionEntity(
                    id = 1,
                    questionText = "Как объявить переменную Kotlin, предназначенную только для чтения?"
                ),
                QuestionEntity(
                    id = 2,
                    questionText = "Как называется разбиение функции с несколькими аргументами на последовательность вызовов функций с одним аргументом?"
                ),
                QuestionEntity(
                    id = 3,
                    questionText = "Укажите все верные утверждения о языке Kotlin.",
                    multipleChoice = true
                ),
                QuestionEntity(
                    id = 4,
                    questionText = "Как называется подход, позволяющий зафиксировать некоторые параметры функции и получить функцию с меньшим количеством аргументов?"
                ),
                QuestionEntity(
                    id = 5,
                    questionText = "Какой вариант кода соответствует императивной реализации цикла?"
                )
            )
        )

        dao.insertAnswers(
            listOf(
                AnswerEntity(questionId = 1, answerText = "val VarName: Type", isCorrect = true),
                AnswerEntity(questionId = 1, answerText = "var VarName: Type", isCorrect = false),
                AnswerEntity(questionId = 1, answerText = "const VarName: Type", isCorrect = false),
                AnswerEntity(questionId = 1, answerText = "let VarName: Type", isCorrect = false),

                AnswerEntity(questionId = 2, answerText = "Каррирование (Currying)", isCorrect = true),
                AnswerEntity(questionId = 2, answerText = "Наследование", isCorrect = false),
                AnswerEntity(questionId = 2, answerText = "Инкапсуляция", isCorrect = false),
                AnswerEntity(questionId = 2, answerText = "Полиморфизм", isCorrect = false),

                AnswerEntity(questionId = 3, answerText = "Можно расширять функциональность классов без создания новых классов", isCorrect = true),
                AnswerEntity(questionId = 3, answerText = "Код Kotlin более громоздкий по сравнению с языками-предшественниками", isCorrect = false),
                AnswerEntity(questionId = 3, answerText = "Kotlin компилируется в JVM или JavaScript посредством LLVM", isCorrect = false),
                AnswerEntity(questionId = 3, answerText = "Kotlin интегрируется с Maven, Gradle и другими системами сборки", isCorrect = true),

                AnswerEntity(questionId = 4, answerText = "Частичное применение функции", isCorrect = true),
                AnswerEntity(questionId = 4, answerText = "Каррирование", isCorrect = false),
                AnswerEntity(questionId = 4, answerText = "Рекурсия", isCorrect = false),
                AnswerEntity(questionId = 4, answerText = "Перегрузка функций", isCorrect = false),

                AnswerEntity(questionId = 5, answerText = "Вариант 1 — цикл while с изменением переменной", isCorrect = true),
                AnswerEntity(questionId = 5, answerText = "Вариант 2 — хвостовая рекурсия (tailrec)", isCorrect = false)
            )
        )
    }
}