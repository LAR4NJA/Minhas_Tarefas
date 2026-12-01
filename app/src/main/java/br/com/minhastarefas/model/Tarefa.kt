package br.com.minhastarefas.model

data class Tarefa(
    val id: Long = 0L,
    val titulo: String,
    val descricao: String,
    val concluida: Boolean = false
)