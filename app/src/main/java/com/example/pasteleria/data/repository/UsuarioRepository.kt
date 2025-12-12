package com.example.pasteleria.data.repository

import com.example.pasteleria.data.dao.UsuarioDao
import com.example.pasteleria.data.model.Usuario

class UsuarioRepository(val usuarioDao: UsuarioDao) {
    suspend fun insertarUsuario(usuario: Usuario) {
        usuarioDao.insertarUsuario(usuario)
    }

    suspend fun buscarUsuario(correo: String, contrasena: String): Usuario
    ? {
        return usuarioDao.findUserByEmailAndPassword(correo, contrasena)
    }
}