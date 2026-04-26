package com.example.todonotes.ui

import android.os.Bundle
import androidx.activity.addCallback
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.example.todonotes.R
import com.example.todonotes.databinding.ActivityCreateNewBinding
import com.example.todonotes.roomDB.ToDo
import com.example.todonotes.viewModel.AddNewPeopleViewModel

class Create : AppCompatActivity() {
    private lateinit var todo: ToDo

    private lateinit var binding: ActivityCreateNewBinding
    private lateinit var viewModel: AddNewPeopleViewModel


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityCreateNewBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        viewModel = ViewModelProvider(this)[AddNewPeopleViewModel::class.java]


        binding.materialToolbar3.title = "Create a new To Do"
        binding.save.setOnClickListener {
            saveData()
        }
        onBackPressedDispatcher.addCallback(this) {
            saveData()
            finish()
        }
    }

    private fun saveData() {
        todo =
            ToDo(0, binding.title.text.toString(), binding.description.text.toString())
        viewModel.insertNewToDo(todo, this)
        finish()
    }

}