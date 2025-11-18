package com.example.gymcrud.data.db

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.example.gymcrud.data.model.AsistenciaDetalle

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE miembro (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nombre TEXT NOT NULL,
                telefono TEXT,
                membresia TEXT,
                fechaRegistro TEXT
            );
            """.trimIndent()
        )

        db.execSQL(
            """
            CREATE TABLE asistencia (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                idMiembro INTEGER NOT NULL,
                fecha TEXT NOT NULL,
                FOREIGN KEY(idMiembro) REFERENCES miembro(id)
            );
            """.trimIndent()
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS asistencia")
        db.execSQL("DROP TABLE IF EXISTS miembro")
        onCreate(db)
    }

    /**
     * OBTENER ASISTENCIAS CON FILTROS + BÚSQUEDA
     */
    fun obtenerAsistencias(
    filtro: String,
    buscar: String?,
    fechaDesde: String?,
    fechaHasta: String?
): List<AsistenciaDetalle> {

    val db = readableDatabase
    val lista = mutableListOf<AsistenciaDetalle>()

    var query = """
        SELECT m.nombre, a.fecha
        FROM asistencia a
        JOIN miembro m ON m.id = a.idMiembro
        WHERE m.nombre LIKE ?
    """

    val args = mutableListOf("%$buscar%")

    when (filtro) {
        "hoy" ->
            query += " AND date(a.fecha) = date('now')"

        "semana" ->
            query += " AND date(a.fecha) >= date('now','-6 days')"

        "mes" ->
            query += " AND strftime('%Y-%m', a.fecha) = strftime('%Y-%m','now')"

        "rango" -> {

            // *** VALIDACIÓN CORRECTA ***
            if (fechaDesde.isNullOrEmpty() || fechaHasta.isNullOrEmpty()) {
                // ❗ Si falta una fecha, NO ejecutes consulta, evita crash
                return emptyList()
            }

            query += " AND date(a.fecha) BETWEEN ? AND ?"
            args.add(fechaDesde)
            args.add(fechaHasta)
        }
    }

    val cursor = db.rawQuery(query, args.toTypedArray())
    if (cursor.moveToFirst()) {
        do {
            val nombre = cursor.getString(0)
            val fechaCompleta = cursor.getString(1)

            val partes = fechaCompleta.split(" ")
            val fecha = partes.getOrNull(0) ?: ""
            val hora = partes.getOrNull(1) ?: ""

            lista.add(
                AsistenciaDetalle(
                    nombre = nombre,
                    fecha = fecha,
                    hora = hora
                )
            )
        } while (cursor.moveToNext())
    }
    cursor.close()

    return lista
}

    companion object {
        private const val DATABASE_NAME = "gymcrud.db"
        private const val DATABASE_VERSION = 1
    }
}
