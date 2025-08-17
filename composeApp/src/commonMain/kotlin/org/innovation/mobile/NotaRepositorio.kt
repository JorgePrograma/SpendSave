package org.innovation.mobile

import org.innovation.mobile.data.database.dao.NotaDao
import org.innovation.mobile.data.database.entity.Nota

class NotaRepositorio(private val notaDao: NotaDao) {
    suspend fun guardarNota(titulo: String, contenido: String): Long {
        val nota = Nota(titulo = titulo, contenido = contenido)
        return notaDao.insertarNota(nota)
    }

    suspend fun obtenerTodasLasNotas(): List<Nota> {
        return notaDao.obtenerTodasLasNotas()
    }

    suspend fun eliminarTodasLasNotas() {
        notaDao.eliminarTodasLasNotas()
    }
}
