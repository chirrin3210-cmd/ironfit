package com.example.gymcrud.data.repository

import android.content.ContentValues
import android.content.Context
import com.example.gymcrud.data.db.DatabaseHelper
import com.example.gymcrud.data.model.Asistencia
import com.example.gymcrud.data.model.Miembro

class GymRepository(private val context: Context) {

    private val dbHelper = DatabaseHelper(context)

    // Miembros
    fun insertarMiembro(miembro: Miembro): Long {
        val db = dbHelper.writableDatabase
        val cv = ContentValues().apply {
            put("nombre", miembro.nombre)
            put("telefono", miembro.telefono)
            put("membresia", miembro.membresia)
            put("fechaRegistro", miembro.fechaRegistro)
        }
        val id = db.insert("miembro", null, cv)
        db.close()
        return id
    }

    fun actualizarMiembro(miembro: Miembro): Int {
        val db = dbHelper.writableDatabase
        val cv = ContentValues().apply {
            put("nombre", miembro.nombre)
            put("telefono", miembro.telefono)
            put("membresia", miembro.membresia)
            put("fechaRegistro", miembro.fechaRegistro)
        }
        val rows = db.update("miembro", cv, "id = ?", arrayOf(miembro.id.toString()))
        db.close()
        return rows
    }

    fun eliminarMiembro(id: Long): Int {
        val db = dbHelper.writableDatabase
        val rows = db.delete("miembro", "id = ?", arrayOf(id.toString()))
        db.close()
        return rows
    }

    fun obtenerMiembros(): List<Miembro> {
        val lista = mutableListOf<Miembro>()
        val db = dbHelper.readableDatabase
        val cursor = db.rawQuery("SELECT id, nombre, telefono, membresia, fechaRegistro FROM miembro ORDER BY nombre", null)
        cursor.use {
            while (it.moveToNext()) {
                val m = Miembro(
                    id = it.getLong(0),
                    nombre = it.getString(1),
                    telefono = it.getStringOrNull(2),
                    membresia = it.getStringOrNull(3),
                    fechaRegistro = it.getStringOrNull(4)
                )
                lista.add(m)
            }
        }
        db.close()
        return lista
    }

    // Asistencias
    fun registrarAsistencia(asistencia: Asistencia): Long {
        val db = dbHelper.writableDatabase
        val cv = ContentValues().apply {
            put("idMiembro", asistencia.idMiembro)
            put("fecha", asistencia.fecha)
        }
        val id = db.insert("asistencia", null, cv)
        db.close()
        return id
    }

    fun obtenerAsistenciasPorMiembro(idMiembro: Long): List<Asistencia> {
        val lista = mutableListOf<Asistencia>()
        val db = dbHelper.readableDatabase
        val cursor = db.rawQuery("SELECT id, idMiembro, fecha FROM asistencia WHERE idMiembro = ? ORDER BY fecha DESC", arrayOf(idMiembro.toString()))
        cursor.use {
            while (it.moveToNext()) {
                val a = Asistencia(
                    id = it.getLong(0),
                    idMiembro = it.getLong(1),
                    fecha = it.getString(2)
                )
                lista.add(a)
            }
        }
        db.close()
        return lista
    }

    // Helper extension to read nullable columns
    private fun android.database.Cursor.getStringOrNull(index: Int): String? =
        if (isNull(index)) null else getString(index)
}
