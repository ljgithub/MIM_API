package com.shekinah.mimkids.api.repository

import com.shekinah.mimkids.api.domain.Cuenta
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.Optional

@Repository
interface CuentaRepository : JpaRepository<Cuenta, Long> {
    fun findByEmail(email: String): Optional<Cuenta>
}
