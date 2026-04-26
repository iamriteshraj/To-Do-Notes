package com.example.todonotes.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.todonotes.databinding.ToDoItemBinding
import com.example.todonotes.interfaces.IClickOnItem
import com.example.todonotes.roomDB.ToDo

class ToDoAdapter(private var toDoList: ArrayList<ToDo>, private var onItemClick: IClickOnItem) :
    RecyclerView.Adapter<ToDoAdapter.ViewHolder>() {
    class ViewHolder(var binding: ToDoItemBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {

        return ViewHolder(
            ToDoItemBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )


    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.binding.title.text = toDoList[position].title
        holder.binding.cardView.setOnClickListener {
            onItemClick.onItemClickOfToDoItem(toDoList[position])
        }


        val randomColor = Color.rgb(
            (100..255).random(),
            (100..255).random(),
            (100..255).random()
        )

        holder.binding.cardView.setCardBackgroundColor(randomColor)

        if (toDoList[position].idComplete) {

            holder.binding.isComplete.visibility = View.VISIBLE
        } else
            holder.binding.isComplete.visibility = View.GONE


    }

    override fun getItemCount(): Int {
        return toDoList.size

    }
}