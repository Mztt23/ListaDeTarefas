package com.example.listadetarefas

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.listadetarefas.Tarefas.Task
import com.google.android.material.button.MaterialButton
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {
    private val tasks = mutableListOf(
        Task("Comprar mantimentos", "Ir ao supermercado comprar leite, pão e frutas"),
        Task("Estudar Kotlin", "Revisar conceitos de corrotinas e RecyclerView"),
        Task("Reunião com equipe", "Discutir progresso do projeto às 14h")
    )

    private lateinit var adapter: TaskAdapter
    private lateinit var recyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = TaskAdapter(tasks) { position ->
            tasks[position].isCompleted = true
            adapter.notifyItemChanged(position)
            Toast.makeText(this, R.string.task_completed, Toast.LENGTH_SHORT).show()
        }
        recyclerView.adapter = adapter

        val addButton: MaterialButton = findViewById(R.id.addButton)
        addButton.setOnClickListener {
            showAddTaskDialog()
        }
    }

    private fun showAddTaskDialog() {
        val dialogView = layoutInflater.inflate(R.layout.dialog_add_task, null)
        val nameInput: TextInputEditText = dialogView.findViewById(R.id.nameInput)
        val descriptionInput: TextInputEditText = dialogView.findViewById(R.id.descriptionInput)

        MaterialAlertDialogBuilder(this)
            .setTitle(R.string.add_task_dialog_title)
            .setView(dialogView)
            .setPositiveButton(R.string.add_button) { _, _ ->
                val name = nameInput.text.toString().trim()
                val description = descriptionInput.text.toString().trim()
                if (name.isNotEmpty() && description.isNotEmpty()) {
                    tasks.add(Task(name, description))
                    adapter.notifyItemInserted(tasks.size - 1)
                    recyclerView.scrollToPosition(tasks.size - 1)
                } else {
                    Toast.makeText(this, R.string.empty_fields_error, Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton(R.string.cancel_button, null)
            .show()
    }
}