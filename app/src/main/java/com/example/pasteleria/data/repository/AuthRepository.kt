// data/repository/AuthRepository.kt
package com.example.pasteleria.data.repository
import com.example.pasteleria.data.model.Credential
import com.example.pasteleria.data.model.Post
import com.example.pasteleria.data.remote.RetrofitInstance

class AuthRepository(
    private val credentials: List<Credential> = listOf(
        Credential.Admin,
        Credential.Cliente
    )
) {
    fun login(correo: String, clave: String): Credential? {
        return credentials.find {
            it.username == correo && it.password == clave
        }
    }
}
// Este repositorio se encarga de acceder a los datos usando Retrofit
class PostRepository {

    // Función que obtiene los posts desde la API y transforma los datos para que sean más realistas
    suspend fun getPosts(): List<Post> {
        val rawPosts = RetrofitInstance.api.getPosts()

        // Transformamos los posts para que tengan títulos y contenido en español relacionado con huerto y hogar
        return rawPosts.mapIndexed { index, post ->
            // Usamos el índice para ciclar entre algunos temas predefinidos
            when (index % 5) {
                0 -> post.copy(
                    title = "Beneficios de tener un huerto en casa",
                    body = "Cultivar tus propias verduras no solo te ahorra dinero, sino que mejora tu salud mental y física. ¡Empieza con lechugas y tomates!"
                )
                1 -> post.copy(
                    title = "Cómo cuidar tus plantas de interior",
                    body = "Asegúrate de no regarlas en exceso. La luz indirecta es clave para especies como el Ficus y la Monstera. Revisa la humedad de la tierra semanalmente."
                )
                2 -> post.copy(
                    title = "Receta: Ensalada fresca de verano",
                    body = "Ingredientes: Tomates cherry, albahaca fresca de tu huerto, queso mozzarella y un toque de aceite de oliva virgen extra. ¡Deliciosa y saludable!"
                )
                3 -> post.copy(
                    title = "Herramientas esenciales para jardinería",
                    body = "No necesitas mucho para empezar: una pala de mano, guantes resistentes y unas tijeras de podar son el kit básico perfecto para principiantes."
                )
                4 -> post.copy(
                    title = "Temporada de siembra: ¿Qué plantar ahora?",
                    body = "En esta época del año, es ideal comenzar con zanahorias, espinacas y rábanos. Crecen rápido y resisten bien las temperaturas actuales."
                )
                else -> post // Por si acaso, aunque el módulo 5 cubre todo
            }
        }
    }
}