package com.example.listadetarefas.Tarefas

data class Task(val name: String, val description: String, var isCompleted: Boolean = false)
