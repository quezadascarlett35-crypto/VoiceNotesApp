package com.example.voicenotes1

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.speech.RecognizerIntent
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class RecordActivity : AppCompatActivity() {

    private lateinit var textoNota: TextView
    private val SPEECH_REQUEST = 1

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_record)

        textoNota = findViewById(R.id.txtNota)

        val btnMic = findViewById<ImageButton>(R.id.btnMic)
        val btnGuardar = findViewById<Button>(R.id.btnGuardar)
        val btnVerNotas = findViewById<Button>(R.id.btnVerNotas)

        btnMic.setOnClickListener {

            val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH)

            intent.putExtra(
                RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
            )

            startActivityForResult(intent, SPEECH_REQUEST)
        }

        btnGuardar.setOnClickListener {

            NotesStorage.listaNotas.add(textoNota.text.toString())

            NotesStorage.guardarNotas(this)

            textoNota.text = "Aquí aparecerá tu nota"
        }

        btnVerNotas.setOnClickListener {

            startActivity(Intent(this, NotesActivity::class.java))
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {

        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == SPEECH_REQUEST && resultCode == Activity.RESULT_OK) {

            val result = data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)

            textoNota.text = result?.get(0) ?: ""
        }
    }
}