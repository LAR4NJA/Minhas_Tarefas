package br.com.minhastarefas

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import br.com.minhastarefas.model.Tarefa

class TarefaAdapter(
    private val aoAlterarConclusao: (Long, Boolean) -> Unit,
    private val aoExcluirTarefa: (Long) -> Unit
) : RecyclerView.Adapter<TarefaAdapter.TarefaViewHolder>() {

    private var tarefas: List<Tarefa> = emptyList()

    class TarefaViewHolder(view: View) : RecyclerView.ViewHolder(view) {

        val txtTitulo: TextView =
            view.findViewById(R.id.txtTituloTarefa)

        val txtDescricao: TextView =
            view.findViewById(R.id.txtDescricaoTarefa)

        val chkConcluida: CheckBox =
            view.findViewById(R.id.chkConcluida)

        val btnExcluir: Button =
            view.findViewById(R.id.btnExcluirTarefa)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): TarefaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_tarefa, parent, false)

        return TarefaViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: TarefaViewHolder,
        position: Int
    ) {
        val tarefa = tarefas[position]

        holder.txtTitulo.text = tarefa.titulo
        holder.txtDescricao.text = tarefa.descricao

        holder.chkConcluida.setOnCheckedChangeListener(null)
        holder.chkConcluida.isChecked = tarefa.concluida

        holder.chkConcluida.setOnCheckedChangeListener { _, marcada ->
            aoAlterarConclusao(tarefa.id, marcada)
        }

        holder.btnExcluir.setOnClickListener {
            aoExcluirTarefa(tarefa.id)
        }
    }

    override fun getItemCount(): Int {
        return tarefas.size
    }

    fun atualizarLista(novasTarefas: List<Tarefa>) {
        tarefas = novasTarefas
        notifyDataSetChanged()
    }
}