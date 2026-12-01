package br.com.minhastarefas

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.com.minhastarefas.data.TarefaDao
import br.com.minhastarefas.data.TarefaDaoSQLite
import br.com.minhastarefas.model.Tarefa
import com.google.android.material.materialswitch.MaterialSwitch
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class FormTarefaActivity : AppCompatActivity() {

    private lateinit var dao: TarefaDao

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_form_tarefa)

        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById(R.id.main)
        ) { view, insets ->
            val barras = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )
            val teclado = insets.getInsets(
                WindowInsetsCompat.Type.ime()
            )

            view.setPadding(
                barras.left,
                barras.top,
                barras.right,
                maxOf(barras.bottom, teclado.bottom)
            )
            insets
        }

        dao = TarefaDaoSQLite(this)

        findViewById<Button>(R.id.btnCancelar).setOnClickListener {
            finish()
        }

        findViewById<Button>(R.id.btnSalvar).setOnClickListener {
            salvarTarefa()
        }
    }

    private fun salvarTarefa() {
        val tilTitulo = findViewById<TextInputLayout>(R.id.tilTitulo)
        val edtTitulo = findViewById<TextInputEditText>(R.id.edtTitulo)
        val edtDescricao = findViewById<TextInputEditText>(R.id.edtDescricao)
        val swtConcluida = findViewById<MaterialSwitch>(R.id.swtConcluida)

        val titulo = edtTitulo.text.toString().trim()
        val descricao = edtDescricao.text.toString().trim()

        tilTitulo.error = null

        if (titulo.isEmpty()) {
            tilTitulo.error = getString(R.string.erro_titulo)
            edtTitulo.requestFocus()
            return
        }

        val tarefa = Tarefa(
            titulo = titulo,
            descricao = descricao,
            concluida = swtConcluida.isChecked
        )

        val id = dao.inserir(tarefa)

        if (id == -1L) {
            Toast.makeText(
                this,
                R.string.erro_salvar,
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        Toast.makeText(
            this,
            R.string.tarefa_salva,
            Toast.LENGTH_SHORT
        ).show()

        finish()
    }

    override fun onDestroy() {
        dao.fechar()
        super.onDestroy()
    }
}