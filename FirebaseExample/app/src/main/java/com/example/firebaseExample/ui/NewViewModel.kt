package com.example.firebaseExample.ui

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.firebaseExample.domain.model.New
import com.example.firebaseExample.data.repository.NewRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class NewViewModel : ViewModel() {

    private val repo = NewRepository()
    val newsList = MutableLiveData<List<New>>()
    val error = MutableLiveData<String?>()

    fun addNew(title: String, content: String, authorId:String) {
        val new = New(title = title, content = content, authorId = authorId)
        viewModelScope.launch(Dispatchers.IO) {
                repo.addNew(new)
        }
    }

    fun getAllNews() {
        viewModelScope.launch {
            try {
                val news = repo.getAllNews()
                newsList.postValue(news)
                error.postValue(null)
            } catch (e: Exception) {
                error.postValue(e.message)
            }
        }
    }

}


