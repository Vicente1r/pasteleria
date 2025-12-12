package com.example.pasteleria.ui.registro

import android.app.Application
import android.app.DatePickerDialog
import android.widget.DatePicker
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.pasteleria.viewModel.RegistroViewModel
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistroScreen(
    navController: NavController,
    // CORRECCIÓN CLAVE: Aceptar el ViewModel inyectado con el nombre 'vm'
    vm: RegistroViewModel
) {
    // Gestión de Estado: La UI consume el estado (uiState) del ViewModel inyectado (vm).
    val uiState by vm.uiState.collectAsState()

    // Navegación basada en estado: Reacciona a un cambio en el estado para navegar.
    LaunchedEffect(uiState.registroExitoso) {
        if (uiState.registroExitoso) {
            navController.popBackStack()
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Formulario de Registro") },
                navigationIcon = { IconButton(onClick = { navController.popBackStack() }) { Icon(Icons.Filled.ArrowBack, "Volver") } },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState())
                .background(MaterialTheme.colorScheme.background),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(24.dp))

            OutlinedTextField(
                value = uiState.nombreCompleto,
                // Uso de vm:
                onValueChange = { vm.onNombreChange(it) },
                label = { Text("Nombre Completo") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                isError = uiState.errorNombre != null,
                supportingText = { if (uiState.errorNombre != null) Text(uiState.errorNombre!!) }
            )
            Spacer(modifier = Modifier.height(8.dp))

            DatePickerField(
                fechaSeleccionada = uiState.fechaNacimiento,
                onFechaSeleccionada = { vm.onFechaNacimientoChange(it) } // Uso de vm
            )
            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = uiState.correo,
                onValueChange = { vm.onCorreoChange(it) }, // Uso de vm
                label = { Text("Correo Electrónico") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                singleLine = true,
                isError = uiState.errorCorreo != null,
                supportingText = { if (uiState.errorCorreo != null) Text(uiState.errorCorreo!!) }
            )
            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = uiState.contrasena,
                onValueChange = { vm.onContrasenaChange(it) }, // Uso de vm
                label = { Text("Contraseña") },
                modifier = Modifier.fillMaxWidth(),
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                singleLine = true,
                isError = uiState.errorContrasena != null,
                supportingText = { if (uiState.errorContrasena != null) Text(uiState.errorContrasena!!) }
            )
            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = uiState.confirmarContrasena,
                onValueChange = { vm.onConfirmarContrasenaChange(it) }, // Uso de vm
                label = { Text("Confirmar Contraseña") },
                modifier = Modifier.fillMaxWidth(),
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                singleLine = true,
                isError = uiState.errorConfirmarContrasena != null,
                supportingText = { if (uiState.errorConfirmarContrasena != null) Text(uiState.errorConfirmarContrasena!!) }
            )
            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = uiState.telefono,
                onValueChange = { vm.onTelefonoChange(it) }, // Uso de vm
                label = { Text("Teléfono (Opcional)") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                singleLine = true
            )
            Spacer(modifier = Modifier.height(16.dp))

            RegionComunaDropDowns(vm = vm) // Uso de vm
            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = uiState.codigoDescuento,
                onValueChange = { vm.onCodigoDescuentoChange(it) }, // Uso de vm
                label = { Text("Código de Descuento (Opcional)") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = { vm.registrarUsuario() }, // Uso de vm
                modifier = Modifier.fillMaxWidth(),
                enabled = !uiState.isLoading,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                )
            ) {
                if (uiState.isLoading) {
                    CircularProgressIndicator(modifier = Modifier.size(24.dp), color = Color.White)
                } else {
                    Text("Registrarse")
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

// Las funciones auxiliares permanecen igual, solo ajustamos el nombre del parámetro si es necesario
@Composable
fun DatePickerField(
    fechaSeleccionada: String,
    onFechaSeleccionada: (String) -> Unit
) {
    val context = LocalContext.current
    val calendar = Calendar.getInstance()

    val datePickerDialog = DatePickerDialog(
        context,
        { _: DatePicker, year: Int, month: Int, dayOfMonth: Int ->
            onFechaSeleccionada("$dayOfMonth/${month + 1}/$year")
        },
        calendar.get(Calendar.YEAR),
        calendar.get(Calendar.MONTH),
        calendar.get(Calendar.DAY_OF_MONTH)
    )

    OutlinedTextField(
        value = fechaSeleccionada,
        onValueChange = {},
        label = { Text("Fecha de Nacimiento") },
        readOnly = true,
        modifier = Modifier.fillMaxWidth().clickable { datePickerDialog.show() },
        trailingIcon = { Icon(Icons.Default.DateRange, "Seleccionar Fecha", modifier = Modifier.clickable { datePickerDialog.show() }) }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegionComunaDropDowns(vm: RegistroViewModel) { // << CORREGIDO: Recibe 'vm'
    val uiState by vm.uiState.collectAsState()
    val comunas by vm.comunas.collectAsState()
    var regionExpanded by remember { mutableStateOf(false) }
    var comunaExpanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(expanded = regionExpanded, onExpandedChange = { regionExpanded = !regionExpanded }) {
        OutlinedTextField(
            value = uiState.region,
            onValueChange = {},
            readOnly = true,
            label = { Text("Región") },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = regionExpanded) },
            modifier = Modifier.menuAnchor().fillMaxWidth()
        )
        ExposedDropdownMenu(expanded = regionExpanded, onDismissRequest = { regionExpanded = false }) {
            vm.regiones.forEach { regionSeleccionada ->
                DropdownMenuItem(
                    text = { Text(regionSeleccionada) },
                    onClick = {
                        vm.onRegionSelected(regionSeleccionada)
                        regionExpanded = false
                    }
                )
            }
        }
    }

    Spacer(modifier = Modifier.height(8.dp))

    ExposedDropdownMenuBox(expanded = comunaExpanded, onExpandedChange = { if (comunas.isNotEmpty()) comunaExpanded = !comunaExpanded }) {
        OutlinedTextField(
            value = uiState.comuna,
            onValueChange = {},
            readOnly = true,
            label = { Text("Comuna") },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = comunaExpanded) },
            enabled = comunas.isNotEmpty(),
            modifier = Modifier.menuAnchor().fillMaxWidth()
        )
        ExposedDropdownMenu(expanded = comunaExpanded, onDismissRequest = { comunaExpanded = false }) {
            comunas.forEach { comunaSeleccionada ->
                DropdownMenuItem(
                    text = { Text(comunaSeleccionada) },
                    onClick = {
                        vm.onComunaSelected(comunaSeleccionada)
                        comunaExpanded = false
                    }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RegistroScreenPreview() {
    // Nota: La preview usará un ViewModel por defecto sin dependencias
    // Si tu RegistroViewModel requiere dependencias complejas, esta línea podría fallar
    // Si falla, simplemente pasa un valor nulo o mock: vm = null
    // Esto se mantiene por simplicidad:
    RegistroScreen(navController = rememberNavController(), vm = RegistroViewModel(Application()))
}