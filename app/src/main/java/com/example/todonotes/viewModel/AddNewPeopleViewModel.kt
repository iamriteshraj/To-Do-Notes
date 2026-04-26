package com.example.todonotes.viewModel

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.todonotes.reop.Repo
import com.example.todonotes.roomDB.RoomInstance
import com.example.todonotes.roomDB.ToDo
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class AddNewPeopleViewModel : ViewModel() {


    private val _todoList = MutableLiveData<ArrayList<ToDo>>()
    val todoList: LiveData<ArrayList<ToDo>> = _todoList

    fun getAllTODOList(context: Context) {
        Repo.loadData(context).observeForever { list ->
            _todoList.postValue(ArrayList(list))
        }
    }


    fun insertNewToDo(todo: ToDo, context: Context) {

        CoroutineScope(Dispatchers.IO).launch {
            RoomInstance.getRoomInstance(context).toDoDAO().insertToDo(todo)


        }


    }

    fun updateTick(todo: ToDo, newIsComplete: Boolean, context: Context) {

        CoroutineScope(Dispatchers.IO).launch {
            RoomInstance.getRoomInstance(context)
                .toDoDAO()
                .updateIsComplete(todo.number, newIsComplete)
        }
    }

    fun deleteTODo(todo: ToDo, context: Context) {

        CoroutineScope(Dispatchers.IO).launch {
            RoomInstance.getRoomInstance(context)
                .toDoDAO()
                .deleteToDo(todo)


        }
    }

    fun updateExistingToDo(todo: ToDo, context: Context) {
        CoroutineScope(Dispatchers.IO)
            .launch {

                RoomInstance.getRoomInstance(context)
                    .toDoDAO()
                    .updateToDoByNumber(
                        todo.number,
                        todo.title,
                        todo.description
                    )


            }

    }
}