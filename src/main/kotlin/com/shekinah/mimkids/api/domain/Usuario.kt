package com.shekinah.mimkids.api.domain

import jakarta.persistence.*

@Entity
@Table(name = "tbl_usuario")
class Usuario(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario")
    var id: Long = 0,

    @Column(name = "id_cuenta")
    var idCuenta: Long,

    @Column(name = "nombre_usuario")
    var nombre: String,

    @Column(name = "nickname_usuario")
    var nickname: String,

    @Column(name = "edad_usuario")
    var edad: Int,

    @Column(name = "sexo_usuario")
    var sexo: String,

    @Column(name = "estudios_usuario")
    var estudios: String,

    @Column(name = "lateralidad_usuario")
    var lateralidad: String,

    @Column(name = "media_nota_usuario")
    var mediaNota: Double,

    @Column(name = "personalidad_usuario")
    var personalidad: String,

    @Column(name = "deficiencia_usuario")
    var deficiencia: Boolean,

    @Column(name = "avatar")
    var avatar: String
)
