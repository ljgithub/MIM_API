package com.shekinah.mimkids.api.dto

data class LoginRequest(
    val email: String,
    val pass: String
)

data class LoginResponse(
    val success: Boolean,
    val message: String,
    val idCuenta: Long? = null,
    val username: String? = null,
    val token: String? = null
)
