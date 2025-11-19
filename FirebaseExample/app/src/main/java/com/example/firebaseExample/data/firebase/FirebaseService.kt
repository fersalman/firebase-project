package com.example.firebaseExample.data.firebase

import com.example.firebaseExample.domain.model.New
import com.google.firebase.database.FirebaseDatabase
import kotlinx.coroutines.tasks.await

class FirebaseService {

    private val db = FirebaseDatabase.getInstance("https://proyecto-con-firebase-ea942-default-rtdb.europe-west1.firebasedatabase.app/")
    private val newsRef = db.getReference("news")

    suspend fun getAllNews(): List<New> {
        val snapshot = newsRef.get().await()
        return snapshot.children.mapNotNull {
            it.getValue(New::class.java)?.copy(id = it.key)
        }
    }
    suspend fun addNew(new: New) {
        try {
            val title = new.title
            if (title!= null) {
                newsRef.child(title).setValue(new).await()
            }
        } catch (e: Exception) {
            throw e
        }
    }
}

