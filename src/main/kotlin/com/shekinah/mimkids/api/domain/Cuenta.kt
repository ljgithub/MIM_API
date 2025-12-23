package com.shekinah.mimkids.api.domain

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "tbl_cuenta", schema = "public")
data class Cuenta(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cuenta")
    val id: Long? = null,

    @Column(name = "id_rol")
    var idRol: Long,

    @Column(name = "socialid_cuenta")
    var socialId: String?,

    @Column(name = "email_cuenta", unique = true)
    var email: String,

    @Column(name = "username_cuenta")
    var username: String,

    @Column(name = "password_cuenta")
    var password: String,

    @Column(name = "fecha_creacion_cuenta")
    var fechaCreacion: LocalDateTime = LocalDateTime.now(),

    @Column(name = "status_cuenta")
    var status: Boolean = true,

    @Column(name = "fecha_ingreso")
    var fechaIngreso: LocalDateTime?,

    @Column(name = "profesion")
    var profesion: String?,

    @Column(name = "telefonomovil")
    var telefonoMovil: String?
)
