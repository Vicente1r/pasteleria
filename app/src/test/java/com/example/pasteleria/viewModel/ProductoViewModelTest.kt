package com.example.pasteleria.viewmodel

import com.example.pasteleria.data.model.Producto
// ARREGLO: Importar la clase del repositorio que necesita el ViewModel
import com.example.pasteleria.data.repository.ProductoRepository
import com.example.pasteleria.viewModel.ProductoViewModel
import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe
// ARREGLO: Importar la función para crear mocks
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain

@OptIn(ExperimentalCoroutinesApi::class)
class ProductoViewModelTest : StringSpec({

    val testDispatcher = StandardTestDispatcher()
    // ARREGLO: Declarar una variable para el repositorio simulado
    lateinit var mockRepository: ProductoRepository

    beforeSpec {
        Dispatchers.setMain(testDispatcher)
    }

    // ARREGLO: Añadir un bloque que crea un mock nuevo antes de cada test
    beforeEach {
        mockRepository = mockk(relaxed = true)
    }

    afterSpec {
        Dispatchers.resetMain()
    }

    "estado inicial de productos es una lista vacia" {
        // En este test, la inicialización es síncrona, no es necesario el dispatcher.
        // ARREGLO: Pasar el mock del repositorio al constructor
        val viewModel = ProductoViewModel(repository = mockRepository)
        val listaActual = viewModel.productos.value
        listaActual.size shouldBe 0
    }

    "guardarProducto agrega correctamente un producto a la lista" {
        runTest(testDispatcher) {

            // ARREGLO: Pasar el mock del repositorio y el dispatcher de prueba
            val viewModel = ProductoViewModel(
                repository = mockRepository,
                dispatcher = testDispatcher
            )

            val nuevoProducto = Producto(
                id = 1,
                codigo = "A001",
                categoria = "Hogar",
                nombre = "Mesa",
                precio = 50000.0,
                descripcion = "Mesa de madera",
                personalizable = false,
                imagenResId = 0
            )

            viewModel.guardarProducto(nuevoProducto)

            // Esto forzará la finalización de la coroutine que lanzaste.
            advanceUntilIdle()

            val listaActual = viewModel.productos.value
            listaActual.size shouldBe 1
            listaActual[0].nombre shouldBe "Mesa"
            listaActual[0] shouldBe nuevoProducto
        }
    }
})
