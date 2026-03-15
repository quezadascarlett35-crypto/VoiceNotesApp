package com.example.voicenotes1

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AlertDialog

class NotesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_notes)

        val list = findViewById<ListView>(R.id.listaNotas)
        val btnVolver = findViewById<Button>(R.id.btnVolver)

        NotesStorage.cargarNotas(this)

        btnVolver.setOnClickListener {
            finish()
        }

        val adapter = ArrayAdapter(
            this,
            R.layout.item_nota,
            R.id.text1,
            NotesStorage.listaNotas
        )

        list.adapter = adapter
        list.choiceMode = ListView.CHOICE_MODE_MULTIPLE

        list.setOnItemLongClickListener { _, _, position, _ ->

            AlertDialog.Builder(this)
                .setTitle("Eliminar nota")
                .setMessage("¿Seguro que deseas eliminar esta nota?")
                .setPositiveButton("Sí") { _, _ ->

                    NotesStorage.listaNotas.removeAt(position)

                    NotesStorage.guardarNotas(this)

                    recreate()
                }
                .setNegativeButton("Cancelar", null)
                .show()

            true
        }
    }
}