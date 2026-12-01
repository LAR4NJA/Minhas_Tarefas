package br.com.minhastarefas.data

import android.content.ContentValues
import android.content.Context
import br.com.minhastarefas.model.Tarefa

class TarefaDaoSQLite(context: Context) : TarefaDao {

    private val helper = BancoHelper(context)

    override fun inserir(tarefa: Tarefa): Long {
        val valores = ContentValues().apply {
            put("titulo", tarefa.titulo)
            put("descricao", tarefa.descricao)
            put("concluida", if (tarefa.concluida) 1 else 0)
        }

        return helper.writableDatabase.insert(
                "tarefas",
                null,
                valores
        )
    }

    override fun listar(): List<Tarefa> {
        val tarefas = mutableListOf<Tarefa>()

        val cursor = helper.readableDatabase.query(
                "tarefas",
                null,
                null,
                null,
                null,
                null,
                "titulo COLLATE NOCASE ASC"
        )

        cursor.use {
            while (it.moveToNext()) {
                val tarefa = Tarefa(
                        id = it.getLong(it.getColumnIndexOrThrow("id")),
                        titulo = it.getString(it.getColumnIndexOrThrow("titulo")),
                        descricao = it.getString(it.getColumnIndexOrThrow("descricao")),
                        concluida = it.getInt(it.getColumnIndexOrThrow("concluida")) == 1
                )

                tarefas.add(tarefa)
            }
        }

        return tarefas
    }

    override fun atualizarConclusao(
        id: Long,
        concluida: Boolean
    ): Int {
        val valores = ContentValues().apply {
            put("concluida", if (concluida) 1 else 0)
        }

        return helper.writableDatabase.update(
            "tarefas",
            valores,
            "id = ?",
            arrayOf(id.toString())
        )
    }

    override fun excluir(id: Long): Int {
        return helper.writableDatabase.delete(
            "tarefas",
            "id = ?",
            arrayOf(id.toString())
        )
    }

    override fun fechar() {
        helper.close()
    }
}