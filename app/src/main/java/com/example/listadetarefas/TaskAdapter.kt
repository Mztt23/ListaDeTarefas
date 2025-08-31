package com.example.listadetarefas

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.listadetarefas.Tarefas.Task
import com.google.android.material.button.MaterialButton

class TaskAdapter(
    private val tasks: MutableList<Task>,
    private val onCompleteClicked: (Int) -> Unit
) : RecyclerView.Adapter<TaskAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val nameTextView: TextView = view.findViewById(R.id.nameTextView)
        val descriptionTextView: TextView = view.findViewById(R.id.descriptionTextView)
        val completeButton: MaterialButton = view.findViewById(R.id.completeButton)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_task, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val task = tasks[position]
        holder.nameTextView.text = task.name
        holder.descriptionTextView.text = task.description

        // Atualiza a aparência com base no status de conclusão
        if (task.isCompleted) {
            holder.nameTextView.setTextColor(
                ContextCompat.getColor(holder.itemView.context, android.R.color.darker_gray)
            )
            holder.descriptionTextView.setTextColor(
                ContextCompat.getColor(holder.itemView.context, android.R.color.darker_gray)
            )
            holder.completeButton.text = holder.itemView.context.getString(R.string.completed_button)
            holder.completeButton.isEnabled = false
        } else {
            holder.nameTextView.setTextColor(
                ContextCompat.getColor(holder.itemView.context, android.R.color.black)
            )
            holder.descriptionTextView.setTextColor(
                ContextCompat.getColor(holder.itemView.context, android.R.color.black)
            )
            holder.completeButton.text = holder.itemView.context.getString(R.string.complete_button)
            holder.completeButton.isEnabled = true
        }

        holder.completeButton.setOnClickListener {
            onCompleteClicked(position)
        }
    }

    override fun getItemCount() = tasks.size
}
