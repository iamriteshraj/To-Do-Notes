package com.example.todonotes.interfaces

import com.example.todonotes.roomDB.ToDo

interface IClickOnItem {
    fun onItemClickOfToDoItem(todo: ToDo)
}