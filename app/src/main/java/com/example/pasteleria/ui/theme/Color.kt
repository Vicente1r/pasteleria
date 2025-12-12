package com.example.pasteleria.ui.theme

import androidx.compose.ui.graphics.Color

// --- Nueva Paleta: Rosado Pastel --- 

// 1. Primario: Un rosado pastel como color principal.
val RosadoPastel = Color(0xFFF48FB1)
val RosadoPastelContenedor = Color(0xFFFCE4EC)

// 2. Secundario: Un tono crema suave para complementar.
val CremaSuave = Color(0xFFFFF59D)

// 3. Acento/Terciario: Un café muy claro para detalles.
val CafeClaroAcento = Color(0xFFD7CCC8)

// 4. Fondos: Un fondo casi blanco con un toque de crema.
val FondoHueso = Color(0xFFFFFDE7)
val SuperficieBlanca = Color(0xFFFFFFFF)

// 5. Texto: Un color café oscuro para que sea legible y combine bien.
val TextoCafe = Color(0xFF6D4C41)
val TextoCafeClaro = Color(0xFF8D6E63)

// 6. Error
val RojoErrorSuave = Color(0xFFE57373)


// --- REASIGNACIÓN A LOS NOMBRES USADOS EN THEME.KT ---
// Cambiamos el valor de los colores existentes para que se apliquen en toda la app.

val CafeClaro = RosadoPastel
val CafeClaroContainer = RosadoPastelContenedor

val VerdeBosque = CremaSuave // El secundario ahora es crema
val VerdeMusgo = CremaSuave  // (usado en DarkTheme)

val CafeTierra = TextoCafe
val CafeMadera = TextoCafeClaro

val AmarilloCosecha = CafeClaroAcento // El terciario es el acento café claro

val BlancoHueso = FondoHueso
val BlancoPuro = SuperficieBlanca
val BlancoNieve = Color.Black // Texto sobre fondos de color principal/secundario

val GrisCarbon = TextoCafe
val GrisPiedra = TextoCafeClaro

val RojoAlerta = RojoErrorSuave

// --- COMPATIBILIDAD (nombres antiguos) ---
val GrisClaro = Color(0xFFF5F5F5)
val RojoError = RojoAlerta

val VerdeEsmeraldaOscuro = Color(0xFFC2185B) // Un rosado más oscuro para el dark mode
val VerdeEsmeraldaClaro = RosadoPastelContenedor

val BlancoSuave = FondoHueso
val VerdeEsmeralda = RosadoPastel // El antiguo "VerdeEsmeralda" ahora es rosado
val AmarilloMostaza = CafeClaroAcento
val MarronClaro = CremaSuave
val GrisOscuro = TextoCafe
val GrisMedio = TextoCafeClaro
