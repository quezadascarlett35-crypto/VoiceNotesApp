package com.example.voicenotes1

import android.content.Context

object NotesStorage {

    val listaNotas = mutableListOf<String>()

    fun guardarNotas(context: Context) {

        val prefs = context.getSharedPreferences("notas", Context.MODE_PRIVATE)

        val editor = prefs.edit()

        val texto = listaNotas.joinToString("||")

        editor.putString("lista", texto)

        editor.apply()
    }

    fun cargarNotas(context: Context) {

        val prefs = context.getSharedPreferences("notas", Context.MODE_PRIVATE)

        val texto = prefs.getString("lista", "")

        if (!texto.isNullOrEmpty()) {

            listaNotas.clear()

            listaNotas.addAll(texto.split("||"))
        }
    }
}