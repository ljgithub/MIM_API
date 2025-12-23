package com.shekinah.mimkids.api.config

import io.jsonwebtoken.Jwts
import io.jsonwebtoken.security.Keys
import org.springframework.stereotype.Service
import java.util.*
import javax.crypto.SecretKey

@Service
class JwtService {
    // LLAVE SECRETA (En producción debe venir de variables de entorno)
    private val secretString = "una_llave_super_secreta_y_larga_para_mimkids_api_2025"
    private val key: SecretKey = Keys.hmacShaKeyFor(secretString.toByteArray())
    private val expirationTime = 86400000 // 24 horas en ms

    fun generateToken(username: String): String {
        return Jwts.builder()
            .subject(username)
            .issuedAt(Date())
            .expiration(Date(System.currentTimeMillis() + expirationTime))
            .signWith(key)
            .compact()
    }

    fun getUsernameFromToken(token: String): String? {
        return try {
            Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .payload
                .subject
        } catch (e: Exception) {
            null
        }
    }
}
