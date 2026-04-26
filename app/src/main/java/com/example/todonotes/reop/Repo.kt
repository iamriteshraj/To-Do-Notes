package com.example.todonotes.reop

import android.content.Context
import androidx.lifecycle.MutableLiveData
import com.example.todonotes.roomDB.RoomInstance
import com.example.todonotes.roomDB.ToDo
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

object Repo {
    fun loadData(context: Context) :MutableLiveData<List<ToDo>>{
         val _todoList = MutableLiveData<List<ToDo>>()


        CoroutineScope(Dispatchers.IO).launch {
            val list = RoomInstance.getRoomInstance(context).toDoDAO().getAllToDoList()
            _todoList.postValue(list)
        }

        return _todoList
    }
}