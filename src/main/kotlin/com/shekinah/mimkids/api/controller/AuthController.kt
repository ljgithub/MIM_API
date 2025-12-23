package com.shekinah.mimkids.api.controller

import com.shekinah.mimkids.api.config.JwtService
import com.shekinah.mimkids.api.dto.LoginRequest
import com.shekinah.mimkids.api.dto.LoginResponse
import com.shekinah.mimkids.api.repository.CuentaRepository
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/auth")
class AuthController(
    private val cuentaRepository: CuentaRepository,
    private val jwtService: JwtService,
    private val passwordEncoder: PasswordEncoder
) {

    @PostMapping("/login")
    fun login(@RequestBody request: LoginRequest): LoginResponse {
        val cuentaOptional = cuentaRepository.findByEmail(request.email)
        
        if (cuentaOptional.isPresent) {
            val cuenta = cuentaOptional.get()
            
            // Verificamos si la contraseña coincide. 
            // Soporta tanto BCrypt ($2a$) como texto plano (migración)
            val isPasswordMatch = if (cuenta.password.startsWith("$2a$")) {
                passwordEncoder.matches(request.pass, cuenta.password)
            } else {
                request.pass == cuenta.password
            }

            if (isPasswordMatch) {
                // Si la contraseña era texto plano, la hasheamos ahora mismo
                if (!cuenta.password.startsWith("$2a$")) {
                    cuenta.password = passwordEncoder.encode(request.pass)
                    cuentaRepository.save(cuenta)
                }

                val token = jwtService.generateToken(cuenta.email)
                
                return LoginResponse(
                    success = true,
                    message = "Login exitoso",
                    idCuenta = cuenta.id,
                    username = cuenta.username,
                    token = token
                )
            }
        }
        
        return LoginResponse(
            success = false,
            message = "Credenciales incorrectas"
        )
    }
}
