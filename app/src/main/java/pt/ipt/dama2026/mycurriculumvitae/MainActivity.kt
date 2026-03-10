package pt.ipt.dama2026.mycurriculumvitae

import android.content.Context
import android.os.Bundle
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // se o utilizador 'clicou' no botão, avalia se pode mostra o Currículo
        findViewById<Button>(R.id.btt_Continuar).setOnClickListener {
            mostraCurriculum(it)
        }
    }

    /**
     * Mostra o currículo do utilizador,
     * caso o utilizador cumprir com as condições necessárias para a apresentação
     */
    fun mostraCurriculum(view : View) {
        /*
        * Condições para mostrar o currículo:
        * se (foi escrita a palavra Sim na textbox), mostra o currículo
        *    torna visível o currículo
        *    torna invisível o botão
        *    torna invisível a textbox
        *    esconder o teclado
        * senão, nada faz
         */

        // criar o 'ponteiro' para a textbox
        val txt = findViewById<EditText>(R.id.editTextText)

        // avaliar se o conteúdo da textbox
        if (txt.text.toString().uppercase().equals("SIM")) {
            // mostrar o currículo
            findViewById<TextView>(R.id.curriculum).visibility = Button.VISIBLE
            // esconder o botão
            findViewById<Button>(R.id.btt_Continuar).visibility = Button.GONE
            // esconder a textbox
            txt.visibility = EditText.GONE
            // esconder o teclado
            val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            imm.hideSoftInputFromWindow(view.windowToken,0)        }
    }
}