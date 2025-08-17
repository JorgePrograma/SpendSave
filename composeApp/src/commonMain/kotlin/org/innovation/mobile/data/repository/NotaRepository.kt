package org.innovation.mobile.data.repository


import kotlinx.coroutines.flow.Flow
import org.innovation.mobile.data.database.dao.NotaDao
import org.innovation.mobile.data.database.entity.Nota

class NotaRepository(private val notaDao: NotaDao) {
    suspend fun guardarNota(titulo: String, contenido: String): Long {
        val nota = Nota(titulo = titulo, contenido = contenido)
        return notaDao.insertarNota(nota)
    }

    fun obtenerTodasLasNotasFlow(): Flow<List<Nota>> {
        return notaDao.obtenerTodasLasNotasFlow()
    }

    suspend fun obtenerTodasLasNotas(): List<Nota> {
        return notaDao.obtenerTodasLasNotas()
    }

    suspend fun eliminarTodasLasNotas() {
        notaDao.eliminarTodasLasNotas()
    }
}