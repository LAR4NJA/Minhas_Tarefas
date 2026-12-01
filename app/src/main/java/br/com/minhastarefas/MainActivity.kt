package br.com.minhastarefas

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import br.com.minhastarefas.data.TarefaDao
import br.com.minhastarefas.data.TarefaDaoSQLite
import androidx.appcompat.app.AlertDialog

class MainActivity : AppCompatActivity() {

    private lateinit var dao: TarefaDao
    private lateinit var tarefaAdapter: TarefaAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        dao = TarefaDaoSQLite(this)

        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById(R.id.main)
        ) { v, insets ->
            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )

            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )

            insets
        }

        tarefaAdapter = TarefaAdapter(
            aoAlterarConclusao = { id, concluida ->
                dao.atualizarConclusao(id, concluida)
                carregarTarefas()
            },
            aoExcluirTarefa = { id ->
                AlertDialog.Builder(this)
                    .setTitle("Excluir tarefa")
                    .setMessage("Deseja excluir esta tarefa?")
                    .setPositiveButton("Excluir") { _, _ ->
                        dao.excluir(id)
                        carregarTarefas()
                    }
                    .setNegativeButton("Cancelar", null)
                    .show()
            }
        )

        // Configura a lista vertical e conecta o adapter.
        val rvTarefas = findViewById<RecyclerView>(R.id.rvTarefas)

        rvTarefas.layoutManager = LinearLayoutManager(this)
        rvTarefas.adapter = tarefaAdapter

        findViewById<Button>(R.id.btnAdicionar).setOnClickListener {
            val intent = Intent(this, FormTarefaActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        carregarTarefas()
    }

    private fun carregarTarefas() {
        val tarefas = dao.listar()
        val concluidas = tarefas.count { it.concluida }

        tarefaAdapter.atualizarLista(tarefas)

        val txtResumo = findViewById<TextView>(R.id.txtResumo)
        val txtVazio = findViewById<TextView>(R.id.txtVazio)
        val rvTarefas = findViewById<RecyclerView>(R.id.rvTarefas)

        txtResumo.text = getString(
            R.string.resumo_tarefas,
            tarefas.size,
            concluidas
        )

        txtVazio.visibility =
            if (tarefas.isEmpty()) View.VISIBLE else View.GONE

        rvTarefas.visibility =
            if (tarefas.isEmpty()) View.GONE else View.VISIBLE
    }

    override fun onDestroy() {
        dao.fechar()
        super.onDestroy()
    }
}