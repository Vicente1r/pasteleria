package com.example.pasteleria.data.repository

import com.example.pasteleria.data.dao.ProductoDao
import com.example.pasteleria.data.model.Producto
import kotlinx.coroutines.flow.Flow

class ProductoRepository (private val productoDao: ProductoDao){

    suspend fun insertarProducto(producto: Producto){
        productoDao.insertarProducto(producto)
    }

    fun obtenerProductos(): Flow<List<Producto>> {
        return productoDao.obtenerProductos()
    }
    suspend fun actualizarProducto(producto: Producto){
        productoDao.actualizarProducto(producto)
    }
    fun obtenerProductoPorId(id: Int): Flow<Producto> {
        return productoDao.obtenerProductoPorId(id)
    }
    suspend fun eliminarProducto(producto: Producto) {
        productoDao.eliminarTodosLosProductos()

    }



}