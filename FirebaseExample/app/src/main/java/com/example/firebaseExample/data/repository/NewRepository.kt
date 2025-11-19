package com.example.firebaseExample.data.repository

import com.example.firebaseExample.data.firebase.FirebaseService
import com.example.firebaseExample.domain.model.New

class NewRepository(){
    private val database = FirebaseService()

    suspend fun getAllNews(): List<New> {
        return database.getAllNews()
    }

    suspend fun addNew(new: New) {
        database.addNew(new)
    }
}
