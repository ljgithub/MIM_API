package com.shekinah.mimkids.api.controller

import com.shekinah.mimkids.api.domain.Usuario
import com.shekinah.mimkids.api.repository.UsuarioRepository
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/usuarios")
class UsuarioController(private val usuarioRepository: UsuarioRepository) {

    @GetMapping("/cuenta/{idCuenta}")
    fun getByCuenta(@PathVariable idCuenta: Long): List<Usuario> {
        return usuarioRepository.findByIdCuenta(idCuenta)
    }

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): Usuario {
        return usuarioRepository.findById(id).orElseThrow { RuntimeException("Usuario no encontrado") }
    }

    @PostMapping
    fun create(@RequestBody usuario: Usuario): Usuario {
        return usuarioRepository.save(usuario)
    }

    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @RequestBody usuarioDetails: Usuario): Usuario {
        val usuario = usuarioRepository.findById(id).orElseThrow { RuntimeException("Usuario no encontrado") }
        
        usuario.nombre = usuarioDetails.nombre
        usuario.nickname = usuarioDetails.nickname
        usuario.edad = usuarioDetails.edad
        usuario.sexo = usuarioDetails.sexo
        usuario.estudios = usuarioDetails.estudios
        usuario.lateralidad = usuarioDetails.lateralidad
        usuario.mediaNota = usuarioDetails.mediaNota
        usuario.personalidad = usuarioDetails.personalidad
        usuario.deficiencia = usuarioDetails.deficiencia
        usuario.avatar = usuarioDetails.avatar
        
        return usuarioRepository.save(usuario)
    }
}
