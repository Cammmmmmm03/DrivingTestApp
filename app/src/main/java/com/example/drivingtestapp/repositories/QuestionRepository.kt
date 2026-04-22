package com.example.drivingtestapp.repositories

import android.util.Log
import com.google.firebase.firestore.FirebaseFirestore
import com.example.drivingtestapp.models.Question

class QuestionRepository {

    private val db = FirebaseFirestore.getInstance()

    fun getQuestions(onResult: (List<Question>) -> Unit) {
        db.collection("questions")
            .get()
            .addOnSuccessListener { result ->
                val list = mutableListOf<Question>()

                for (doc in result) {
                    try {
                        val q = doc.toObject(Question::class.java)
                        if (q != null) {
                            list.add(q)
                        }
                    } catch (e: Exception) {
                        Log.e("FIREBASE", "Lỗi map dữ liệu", e)
                    }
                }

                Log.d("FIREBASE", "Load xong: ${list.size} câu")
                onResult(list)
            }
            .addOnFailureListener {
                Log.e("FIREBASE", "Lỗi load", it)
                onResult(emptyList())
            }
    }
}
