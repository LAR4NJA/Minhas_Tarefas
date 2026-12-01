package br.com.minhastarefas.data

import br.com.minhastarefas.model.Tarefa

interface TarefaDao {
    fun inserir(tarefa: Tarefa): Long
    fun listar(): List<Tarefa>

    fun atualizarConclusao(id: Long, concluida: Boolean): Int

    fun excluir(id: Long): Int
    fun fechar()
}