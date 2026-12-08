package com.example.kotlintestapp.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface QuizDao {

    @Insert
    suspend fun insertQuestions(questions: List<QuestionEntity>)

    @Insert
    suspend fun insertAnswers(answers: List<AnswerEntity>)

    @Query("SELECT * FROM questions ORDER BY id")
    suspend fun getAllQuestions(): List<QuestionEntity>

    @Query("SELECT * FROM answers WHERE questionId = :questionId ORDER BY id")
    suspend fun getAnswersForQuestion(questionId: Int): List<AnswerEntity>
}