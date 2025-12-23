package com.shekinah.mimkids.api.repository

import com.shekinah.mimkids.api.domain.Usuario
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface UsuarioRepository : JpaRepository<Usuario, Long> {
    fun findByIdCuenta(idCuenta: Long): List<Usuario>
}
