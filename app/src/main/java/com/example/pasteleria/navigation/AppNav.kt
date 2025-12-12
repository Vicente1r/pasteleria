package com.example.pasteleria.navigation

import android.Manifest
import android.app.Application
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
// Importaciones requeridas
import com.example.pasteleria.data.database.BaseDeDatos
import com.example.pasteleria.data.repository.ProductoRepository
import com.example.pasteleria.data.repository.AuthRepository
import com.example.pasteleria.ui.Carrito.BoletaScreen
import com.example.pasteleria.ui.Carrito.CarritoScreen
import com.example.pasteleria.ui.login.LoginScreen
import com.example.pasteleria.ui.registro.RegistroScreen
import com.example.pasteleria.utils.CameraPermissionHelper
import com.example.pasteleria.view.MainScreen
import com.example.pasteleria.view.ProductoFormScreen
import com.example.pasteleria.view.QrScannerScreen
import com.example.pasteleria.viewModel.CartViewModel
import com.example.pasteleria.viewModel.QrViewModel
import com.example.pasteleria.ui.screens.PostScreen
import com.example.pasteleria.viewModel.PostViewModel
import com.example.pasteleria.ui.theme.ApiRestTheme
import com.example.pasteleria.viewModel.RegistroViewModel
import com.example.pasteleria.viewModel.RegistroViewModelFactory

object AppRoutes {
    const val LOGIN = "login"
    const val PANTALLA_PRINCIPAL = "pantalla_principal"
    const val PRODUCTO_FORM = "producto_form"
    const val QR_SCANNER = "qr_scanner"
    const val REGISTRO = "registro"
    const val POSTS = "posts"
    const val CARRITO = "carrito"
    const val BOLETA = "boleta"
}

@Composable
fun AppNav(
    navController: NavHostController = rememberNavController()
) {
    val context = LocalContext.current
    val application = context.applicationContext as Application

    // INYECCIÓN MANUAL DE DEPENDENCIAS PARA ROOM
    val productoDao = remember {
        BaseDeDatos.getDatabase(context).productoDao()
    }
    val productoRepository = remember {
        ProductoRepository(productoDao = productoDao)
    }

    val authRepository = remember {
        AuthRepository()
    }

    // CREAR FACTORY PARA REGISTROVIEWMODEL (Necesita Application)
    val registroViewModelFactory = remember {
        RegistroViewModelFactory(application)
    }

    // INSTANCIACIÓN ÚNICA DEL CARTVIEWMODEL
    val cartViewModel: CartViewModel = viewModel()

    // Manejo de Permisos de Cámara
    var hasCameraPermission by rememberSaveable {
        mutableStateOf(CameraPermissionHelper.hasCameraPermission(context))
    }

    val requestPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
        onResult = { isGranted ->
            hasCameraPermission = isGranted
            val message = if (isGranted) "Permiso de cámara concedido" else "Permiso de cámara denegado"
            Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
        }
    )

    NavHost(
        navController = navController,
        startDestination = AppRoutes.LOGIN
    ) {
        composable(AppRoutes.LOGIN) {
            // Instanciar RegistroViewModel usando la Factory
            val registroViewModel: RegistroViewModel = viewModel(factory = registroViewModelFactory)

            LoginScreen(
                navController = navController,
                vm = registroViewModel // ESTANDARIZADO: Usa 'vm'
            )
        }

        composable(
            route = "${AppRoutes.PANTALLA_PRINCIPAL}/{username}",
            arguments = listOf(navArgument("username") { type = NavType.StringType })
        ) { backStackEntry ->
            val username = backStackEntry.arguments?.getString("username").orEmpty()

            MainScreen(
                mainNavController = navController,
                username = username,
                cartViewModel = cartViewModel
            )
        }

        composable(AppRoutes.PRODUCTO_FORM) {
            ProductoFormScreen(
                repository = productoRepository,
                navController = navController
            )
        }

        composable(AppRoutes.REGISTRO) {
            // Instanciar RegistroViewModel usando la Factory
            val registroViewModel: RegistroViewModel = viewModel(factory = registroViewModelFactory)

            RegistroScreen(
                navController = navController,
                vm = registroViewModel // ESTANDARIZADO: Usa 'vm'
            )
        }

        composable(AppRoutes.QR_SCANNER) {
            val qrViewModel: QrViewModel = viewModel()
            QrScannerScreen(
                viewModel = qrViewModel,
                hasCameraPermission = hasCameraPermission,
                onRequestPermission = {
                    requestPermissionLauncher.launch(Manifest.permission.CAMERA)
                }
            )
        }

        composable(AppRoutes.POSTS) {
            val postViewModel: PostViewModel = viewModel()
            ApiRestTheme {
                PostScreen(viewModel = postViewModel)
            }
        }

        composable(AppRoutes.CARRITO) {
            CarritoScreen(
                cartViewModel = cartViewModel,
                onCheckoutClick = {
                    cartViewModel.checkout()
                    navController.navigate(AppRoutes.BOLETA)
                }
            )
        }

        composable(AppRoutes.BOLETA) {
            BoletaScreen(
                cartViewModel = cartViewModel,
                onBackToHome = {
                    navController.navigate("${AppRoutes.PANTALLA_PRINCIPAL}/usuario") {
                        popUpTo(AppRoutes.PANTALLA_PRINCIPAL) { inclusive = true }
                    }
                }
            )
        }
    }
}