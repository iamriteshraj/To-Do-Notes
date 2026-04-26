package com.example.todonotes.ui

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.example.todonotes.R
import com.example.todonotes.adapter.ToDoAdapter
import com.example.todonotes.databinding.ActivityMainBinding
import com.example.todonotes.interfaces.IClickOnItem
import com.example.todonotes.roomDB.ToDo
import com.example.todonotes.viewModel.AddNewPeopleViewModel

class Home : AppCompatActivity(), IClickOnItem {
    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: AddNewPeopleViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        viewModel = ViewModelProvider(this)[AddNewPeopleViewModel::class.java]
        binding.add.setOnClickListener {
            val intent = Intent(this, Create::class.java)
            startActivity(intent)
        }

    }

    override fun onResume() {
        viewModel.getAllTODOList(this)
        viewModel.todoList.observe(this){
            binding.recyclerView.adapter = ToDoAdapter(it, this@Home)
            Log.d("ABCDEF",it.size.toString())

        }
        super.onResume()
    }

    override fun onItemClickOfToDoItem(todo: ToDo) {
        startActivity(Intent(this, Update::class.java).putExtra("todo", todo))
    }
}