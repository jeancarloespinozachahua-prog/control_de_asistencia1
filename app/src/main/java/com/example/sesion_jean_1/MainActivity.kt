package com.example.sesion_jean_1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sesion_jean_1.ui.theme.Sesion_jean_1Theme


// ======================================================
// ACTIVIDAD PRINCIPAL
// ======================================================

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            Sesion_jean_1Theme {
                AppAsistencia()
            }
        }
    }
}


// ======================================================
// FUNCIÓN PARA VERIFICAR LA EDAD
// ======================================================

fun verificarEdad(edad: Int): String {

    return if (edad >= 18) {
        "Mayor de edad"
    } else {
        "Menor de edad"
    }
}


// ======================================================
// APLICACIÓN PRINCIPAL
// ======================================================

@Composable
fun AppAsistencia() {

    // ==================================================
    // DATOS DEL ESTUDIANTE
    // ==================================================

    var idEstudiante by remember {
        mutableStateOf("")
    }

    var nombre by remember {
        mutableStateOf("")
    }

    var edad by remember {
        mutableStateOf("")
    }

    var materias by remember {
        mutableStateOf("")
    }


    // ==================================================
    // RESULTADO DE LA EDAD
    // ==================================================

    var resultadoEdad by remember {
        mutableStateOf("")
    }


    // ==================================================
    // CONTROL DE PANTALLAS
    // ==================================================

    var pantallaRegistro by remember {
        mutableStateOf(true)
    }


    // ==================================================
    // MENSAJE DE ERROR
    // ==================================================

    var mensaje by remember {
        mutableStateOf("")
    }


    // ==================================================
    // PANTALLA DE REGISTRO
    // ==================================================

    if (pantallaRegistro) {

        PantallaRegistro(

            idEstudiante = idEstudiante,

            nombre = nombre,

            edad = edad,

            materias = materias,

            resultadoEdad = resultadoEdad,

            mensaje = mensaje,


            // ------------------------------------------
            // CAMBIO DEL ID
            // ------------------------------------------

            onIdChange = {

                idEstudiante = it

                mensaje = ""
            },


            // ------------------------------------------
            // CAMBIO DEL NOMBRE
            // ------------------------------------------

            onNombreChange = {

                nombre = it

                mensaje = ""
            },


            // ------------------------------------------
            // CAMBIO DE EDAD
            // ------------------------------------------

            onEdadChange = {

                edad = it

                mensaje = ""

                resultadoEdad = ""
            },


            // ------------------------------------------
            // CAMBIO DE MATERIAS
            // ------------------------------------------

            onMateriasChange = {

                materias = it

                mensaje = ""
            },


            // ------------------------------------------
            // VERIFICAR EDAD
            // ------------------------------------------

            onVerificar = {

                if (edad.isBlank()) {

                    mensaje = "Ingrese la edad"

                } else {

                    val edadNumero =
                        edad.toIntOrNull()

                    if (edadNumero != null) {

                        if (edadNumero < 0) {

                            mensaje =
                                "La edad no puede ser negativa"

                            resultadoEdad = ""

                        } else {

                            resultadoEdad =
                                verificarEdad(
                                    edadNumero
                                )

                            mensaje = ""
                        }

                    } else {

                        mensaje =
                            "Ingrese una edad válida"
                    }
                }
            },


            // ------------------------------------------
            // REGISTRAR
            // ------------------------------------------

            onRegistrar = {

                if (idEstudiante.isBlank()) {

                    mensaje =
                        "Ingrese el ID del estudiante"

                } else if (nombre.isBlank()) {

                    mensaje =
                        "Ingrese el nombre del estudiante"

                } else if (edad.isBlank()) {

                    mensaje =
                        "Ingrese la edad del estudiante"

                } else if (materias.isBlank()) {

                    mensaje =
                        "Ingrese las materias"

                } else {

                    val edadNumero =
                        edad.toIntOrNull()

                    if (edadNumero == null) {

                        mensaje =
                            "Ingrese una edad válida"

                    } else if (edadNumero < 0) {

                        mensaje =
                            "La edad no puede ser negativa"

                    } else {

                        // Verificar automáticamente
                        resultadoEdad =
                            verificarEdad(
                                edadNumero
                            )

                        mensaje = ""

                        // Cambiar de pantalla
                        pantallaRegistro = false
                    }
                }
            },


            // ------------------------------------------
            // LIMPIAR
            // ------------------------------------------

            onLimpiar = {

                idEstudiante = ""

                nombre = ""

                edad = ""

                materias = ""

                resultadoEdad = ""

                mensaje = ""
            }
        )

    } else {

        // ==================================================
        // SEGUNDA PANTALLA
        // ==================================================

        PantallaRegistrada(

            idEstudiante = idEstudiante,

            nombre = nombre,

            edad = edad,

            materias = materias,

            resultadoEdad = resultadoEdad,


            // ------------------------------------------
            // VOLVER
            // ------------------------------------------

            onVolver = {

                pantallaRegistro = true
            },


            // ------------------------------------------
            // NUEVO REGISTRO
            // ------------------------------------------

            onNuevoRegistro = {

                idEstudiante = ""

                nombre = ""

                edad = ""

                materias = ""

                resultadoEdad = ""

                mensaje = ""

                pantallaRegistro = true
            }
        )
    }
}


// ======================================================
// PANTALLA DE REGISTRO
// ======================================================

@Composable
fun PantallaRegistro(

    idEstudiante: String,

    nombre: String,

    edad: String,

    materias: String,

    resultadoEdad: String,

    mensaje: String,

    onIdChange: (String) -> Unit,

    onNombreChange: (String) -> Unit,

    onEdadChange: (String) -> Unit,

    onMateriasChange: (String) -> Unit,

    onVerificar: () -> Unit,

    onRegistrar: () -> Unit,

    onLimpiar: () -> Unit

) {

    Box(

        modifier = Modifier
            .fillMaxSize()
            .background(

                Brush.verticalGradient(

                    colors = listOf(

                        Color(0xFF081C2C),

                        Color(0xFF163A59),

                        Color(0xFF315B7D)
                    )
                )
            )
            .padding(20.dp)
    ) {

        Column(

            modifier =
                Modifier.fillMaxSize(),

            horizontalAlignment =
                Alignment.CenterHorizontally,

            verticalArrangement =
                Arrangement.Center
        ) {


            // ==================================================
            // TÍTULO
            // ==================================================

            Text(

                text =
                    "CONTROL DE ASISTENCIA",

                color =
                    Color.White,

                fontSize =
                    27.sp,

                fontWeight =
                    FontWeight.Bold
            )


            Spacer(
                modifier =
                    Modifier.height(6.dp)
            )


            Text(

                text =
                    "Instituto Técnico",

                color =
                    Color(0xFFB9CCDE),

                fontSize =
                    17.sp
            )


            Spacer(
                modifier =
                    Modifier.height(25.dp)
            )


            // ==================================================
            // TARJETA
            // ==================================================

            Card(

                modifier =
                    Modifier.fillMaxWidth(),

                shape =
                    RoundedCornerShape(25.dp),

                colors =
                    CardDefaults.cardColors(

                        containerColor =
                            Color(0xFFF7F9FC)
                    ),

                elevation =
                    CardDefaults.cardElevation(

                        defaultElevation =
                            10.dp
                    )
            ) {

                Column(

                    modifier =
                        Modifier
                            .fillMaxWidth()
                            .padding(24.dp)
                ) {


                    // ==================================================
                    // ENCABEZADO
                    // ==================================================

                    Text(

                        text =
                            "👨‍💻 Registro del estudiante",

                        fontSize =
                            21.sp,

                        fontWeight =
                            FontWeight.Bold,

                        color =
                            Color(0xFF172B3D)
                    )


                    Spacer(
                        modifier =
                            Modifier.height(20.dp)
                    )


                    // ==================================================
                    // ID DEL ESTUDIANTE
                    // ==================================================

                    OutlinedTextField(

                        value =
                            idEstudiante,

                        onValueChange =
                            onIdChange,

                        label = {

                            Text(
                                "ID del estudiante"
                            )
                        },

                        placeholder = {

                            Text(
                                "Ejemplo: EST001"
                            )
                        },

                        modifier =
                            Modifier.fillMaxWidth(),

                        singleLine =
                            true,

                        shape =
                            RoundedCornerShape(15.dp),

                        colors =
                            OutlinedTextFieldDefaults.colors(

                                focusedBorderColor =
                                    Color(0xFF315B7D),

                                unfocusedBorderColor =
                                    Color(0xFF9AA9B8),

                                focusedLabelColor =
                                    Color(0xFF315B7D)
                            )
                    )


                    Spacer(
                        modifier =
                            Modifier.height(15.dp)
                    )


                    // ==================================================
                    // NOMBRE
                    // ==================================================

                    OutlinedTextField(

                        value =
                            nombre,

                        onValueChange =
                            onNombreChange,

                        label = {

                            Text(
                                "Nombre del estudiante"
                            )
                        },

                        placeholder = {

                            Text(
                                "Ejemplo: Jean"
                            )
                        },

                        modifier =
                            Modifier.fillMaxWidth(),

                        singleLine =
                            true,

                        shape =
                            RoundedCornerShape(15.dp),

                        colors =
                            OutlinedTextFieldDefaults.colors(

                                focusedBorderColor =
                                    Color(0xFF315B7D),

                                unfocusedBorderColor =
                                    Color(0xFF9AA9B8),

                                focusedLabelColor =
                                    Color(0xFF315B7D)
                            )
                    )


                    Spacer(
                        modifier =
                            Modifier.height(15.dp)
                    )


                    // ==================================================
                    // EDAD
                    // ==================================================

                    OutlinedTextField(

                        value =
                            edad,

                        onValueChange =
                            onEdadChange,

                        label = {

                            Text(
                                "Edad"
                            )
                        },

                        placeholder = {

                            Text(
                                "Ingrese su edad"
                            )
                        },

                        modifier =
                            Modifier.fillMaxWidth(),

                        singleLine =
                            true,

                        keyboardOptions =
                            KeyboardOptions(

                                keyboardType =
                                    KeyboardType.Number
                            ),

                        shape =
                            RoundedCornerShape(15.dp),

                        colors =
                            OutlinedTextFieldDefaults.colors(

                                focusedBorderColor =
                                    Color(0xFF315B7D),

                                unfocusedBorderColor =
                                    Color(0xFF9AA9B8),

                                focusedLabelColor =
                                    Color(0xFF315B7D)
                            )
                    )


                    Spacer(
                        modifier =
                            Modifier.height(15.dp)
                    )


                    // ==================================================
                    // MATERIAS
                    // ==================================================

                    OutlinedTextField(

                        value =
                            materias,

                        onValueChange =
                            onMateriasChange,

                        label = {

                            Text(
                                "Materias"
                            )
                        },

                        placeholder = {

                            Text(
                                "Ejemplo: Matemática, Programación, Inglés"
                            )
                        },

                        modifier =
                            Modifier.fillMaxWidth(),

                        minLines =
                            2,

                        maxLines =
                            3,

                        shape =
                            RoundedCornerShape(15.dp),

                        colors =
                            OutlinedTextFieldDefaults.colors(

                                focusedBorderColor =
                                    Color(0xFF315B7D),

                                unfocusedBorderColor =
                                    Color(0xFF9AA9B8),

                                focusedLabelColor =
                                    Color(0xFF315B7D)
                            )
                    )


                    Spacer(
                        modifier =
                            Modifier.height(18.dp)
                    )


                    // ==================================================
                    // BOTÓN VERIFICAR
                    // ==================================================

                    Button(

                        onClick =
                            onVerificar,

                        modifier =
                            Modifier
                                .fillMaxWidth()
                                .height(50.dp),

                        shape =
                            RoundedCornerShape(15.dp),

                        colors =
                            ButtonDefaults.buttonColors(

                                containerColor =
                                    Color(0xFF315B7D)
                            )
                    ) {

                        Text(

                            text =
                                "VERIFICAR EDAD",

                            fontWeight =
                                FontWeight.Bold
                        )
                    }


                    // ==================================================
                    // RESULTADO DE EDAD
                    // ==================================================

                    if (
                        resultadoEdad.isNotEmpty()
                    ) {

                        Spacer(
                            modifier =
                                Modifier.height(15.dp)
                        )


                        Card(

                            modifier =
                                Modifier.fillMaxWidth(),

                            shape =
                                RoundedCornerShape(12.dp),

                            colors =
                                CardDefaults.cardColors(

                                    containerColor =

                                        if (
                                            resultadoEdad ==
                                            "Mayor de edad"
                                        ) {

                                            Color(0xFFDFF5E5)

                                        } else {

                                            Color(0xFFFFE5E5)
                                        }
                                )
                        ) {

                            Text(

                                text =
                                    "✓ $resultadoEdad",

                                modifier =
                                    Modifier
                                        .fillMaxWidth()
                                        .padding(14.dp),

                                fontSize =
                                    17.sp,

                                fontWeight =
                                    FontWeight.Bold,

                                color =

                                    if (
                                        resultadoEdad ==
                                        "Mayor de edad"
                                    ) {

                                        Color(0xFF16803C)

                                    } else {

                                        Color(0xFFC62828)
                                    }
                            )
                        }
                    }


                    Spacer(
                        modifier =
                            Modifier.height(18.dp)
                    )


                    // ==================================================
                    // BOTONES
                    // ==================================================

                    Row(

                        modifier =
                            Modifier.fillMaxWidth(),

                        horizontalArrangement =
                            Arrangement.Center
                    ) {


                        // REGISTRAR

                        Button(

                            onClick =
                                onRegistrar,

                            modifier =
                                Modifier.weight(1f),

                            shape =
                                RoundedCornerShape(15.dp),

                            colors =
                                ButtonDefaults.buttonColors(

                                    containerColor =
                                        Color(0xFF16803C)
                                )
                        ) {

                            Text(

                                text =
                                    "REGISTRAR",

                                fontWeight =
                                    FontWeight.Bold
                            )
                        }


                        Spacer(
                            modifier =
                                Modifier.width(10.dp)
                        )


                        // LIMPIAR

                        OutlinedButton(

                            onClick =
                                onLimpiar,

                            modifier =
                                Modifier.weight(1f),

                            shape =
                                RoundedCornerShape(15.dp)
                        ) {

                            Text(
                                text =
                                    "LIMPIAR"
                            )
                        }
                    }


                    // ==================================================
                    // MENSAJE DE ERROR
                    // ==================================================

                    if (
                        mensaje.isNotEmpty()
                    ) {

                        Spacer(
                            modifier =
                                Modifier.height(12.dp)
                        )


                        Text(

                            text =
                                mensaje,

                            color =
                                Color(0xFFD32F2F),

                            fontSize =
                                15.sp,

                            fontWeight =
                                FontWeight.Bold
                        )
                    }
                }
            }


            Spacer(
                modifier =
                    Modifier.height(20.dp)
            )


            // ==================================================
            // PIE DE PÁGINA
            // ==================================================

            Text(

                text =
                    "Sistema de asistencia • Android",

                color =
                    Color(0xFFB9CCDE),

                fontSize =
                    13.sp
            )
        }
    }
}


// ======================================================
// SEGUNDA PANTALLA
// ======================================================

@Composable
fun PantallaRegistrada(

    idEstudiante: String,

    nombre: String,

    edad: String,

    materias: String,

    resultadoEdad: String,

    onVolver: () -> Unit,

    onNuevoRegistro: () -> Unit

) {

    Box(

        modifier =
            Modifier
                .fillMaxSize()
                .background(

                    Brush.verticalGradient(

                        colors = listOf(

                            Color(0xFF081C2C),

                            Color(0xFF163A59),

                            Color(0xFF315B7D)
                        )
                    )
                )
                .padding(20.dp)
    ) {

        Column(

            modifier =
                Modifier.fillMaxSize(),

            horizontalAlignment =
                Alignment.CenterHorizontally,

            verticalArrangement =
                Arrangement.Center
        ) {


            // ==================================================
            // TÍTULO
            // ==================================================

            Text(

                text =
                    "ASISTENCIA",

                color =
                    Color.White,

                fontSize =
                    30.sp,

                fontWeight =
                    FontWeight.Bold
            )


            Spacer(
                modifier =
                    Modifier.height(8.dp)
            )


            Text(

                text =
                    "Registro completado",

                color =
                    Color(0xFFB9CCDE),

                fontSize =
                    17.sp
            )


            Spacer(
                modifier =
                    Modifier.height(30.dp)
            )


            // ==================================================
            // TARJETA PRINCIPAL
            // ==================================================

            Card(

                modifier =
                    Modifier.fillMaxWidth(),

                shape =
                    RoundedCornerShape(25.dp),

                colors =
                    CardDefaults.cardColors(

                        containerColor =
                            Color(0xFFF7F9FC)
                    ),

                elevation =
                    CardDefaults.cardElevation(

                        defaultElevation =
                            10.dp
                    )
            ) {

                Column(

                    modifier =
                        Modifier
                            .fillMaxWidth()
                            .padding(25.dp),

                    horizontalAlignment =
                        Alignment.CenterHorizontally
                ) {


                    // ==================================================
                    // CHECK
                    // ==================================================

                    Text(

                        text =
                            "✓",

                        color =
                            Color(0xFF16803C),

                        fontSize =
                            55.sp,

                        fontWeight =
                            FontWeight.Bold
                    )


                    Text(

                        text =
                            "ASISTENCIA REGISTRADA",

                        color =
                            Color(0xFF16803C),

                        fontSize =
                            21.sp,

                        fontWeight =
                            FontWeight.Bold
                    )


                    Spacer(
                        modifier =
                            Modifier.height(25.dp)
                    )


                    // ==================================================
                    // ID
                    // ==================================================

                    Card(

                        modifier =
                            Modifier.fillMaxWidth(),

                        shape =
                            RoundedCornerShape(15.dp),

                        colors =
                            CardDefaults.cardColors(

                                containerColor =
                                    Color(0xFFEAF1F7)
                            )
                    ) {

                        Column(

                            modifier =
                                Modifier
                                    .fillMaxWidth()
                                    .padding(18.dp)
                        ) {

                            Text(

                                text =
                                    "🆔 ID DEL ESTUDIANTE",

                                color =
                                    Color(0xFF607D8B),

                                fontSize =
                                    13.sp,

                                fontWeight =
                                    FontWeight.Bold
                            )


                            Spacer(
                                modifier =
                                    Modifier.height(5.dp)
                            )


                            Text(

                                text =
                                    idEstudiante,

                                color =
                                    Color(0xFF172B3D),

                                fontSize =
                                    22.sp,

                                fontWeight =
                                    FontWeight.Bold
                            )
                        }
                    }


                    Spacer(
                        modifier =
                            Modifier.height(12.dp)
                    )


                    // ==================================================
                    // NOMBRE
                    // ==================================================

                    Card(

                        modifier =
                            Modifier.fillMaxWidth(),

                        shape =
                            RoundedCornerShape(15.dp),

                        colors =
                            CardDefaults.cardColors(

                                containerColor =
                                    Color(0xFFEAF1F7)
                            )
                    ) {

                        Column(

                            modifier =
                                Modifier
                                    .fillMaxWidth()
                                    .padding(18.dp)
                        ) {

                            Text(

                                text =
                                    "👤 ESTUDIANTE",

                                color =
                                    Color(0xFF607D8B),

                                fontSize =
                                    13.sp,

                                fontWeight =
                                    FontWeight.Bold
                            )


                            Spacer(
                                modifier =
                                    Modifier.height(5.dp)
                            )


                            Text(

                                text =
                                    nombre,

                                color =
                                    Color(0xFF172B3D),

                                fontSize =
                                    22.sp,

                                fontWeight =
                                    FontWeight.Bold
                            )
                        }
                    }


                    Spacer(
                        modifier =
                            Modifier.height(12.dp)
                    )


                    // ==================================================
                    // EDAD
                    // ==================================================

                    Card(

                        modifier =
                            Modifier.fillMaxWidth(),

                        shape =
                            RoundedCornerShape(15.dp),

                        colors =
                            CardDefaults.cardColors(

                                containerColor =
                                    Color(0xFFEAF1F7)
                            )
                    ) {

                        Column(

                            modifier =
                                Modifier
                                    .fillMaxWidth()
                                    .padding(18.dp)
                        ) {

                            Text(

                                text =
                                    "🎂 EDAD",

                                color =
                                    Color(0xFF607D8B),

                                fontSize =
                                    13.sp,

                                fontWeight =
                                    FontWeight.Bold
                            )


                            Spacer(
                                modifier =
                                    Modifier.height(5.dp)
                            )


                            Text(

                                text =
                                    "$edad años",

                                color =
                                    Color(0xFF172B3D),

                                fontSize =
                                    21.sp,

                                fontWeight =
                                    FontWeight.Bold
                            )
                        }
                    }


                    Spacer(
                        modifier =
                            Modifier.height(12.dp)
                    )


                    // ==================================================
                    // MATERIAS
                    // ==================================================

                    Card(

                        modifier =
                            Modifier.fillMaxWidth(),

                        shape =
                            RoundedCornerShape(15.dp),

                        colors =
                            CardDefaults.cardColors(

                                containerColor =
                                    Color(0xFFEAF1F7)
                            )
                    ) {

                        Column(

                            modifier =
                                Modifier
                                    .fillMaxWidth()
                                    .padding(18.dp)
                        ) {

                            Text(

                                text =
                                    "📚 MATERIAS",

                                color =
                                    Color(0xFF607D8B),

                                fontSize =
                                    13.sp,

                                fontWeight =
                                    FontWeight.Bold
                            )


                            Spacer(
                                modifier =
                                    Modifier.height(5.dp)
                            )


                            Text(

                                text =
                                    materias,

                                color =
                                    Color(0xFF172B3D),

                                fontSize =
                                    18.sp,

                                fontWeight =
                                    FontWeight.Bold
                            )
                        }
                    }


                    Spacer(
                        modifier =
                            Modifier.height(12.dp)
                    )


                    // ==================================================
                    // MAYOR / MENOR DE EDAD
                    // ==================================================

                    Card(

                        modifier =
                            Modifier.fillMaxWidth(),

                        shape =
                            RoundedCornerShape(15.dp),

                        colors =
                            CardDefaults.cardColors(

                                containerColor =

                                    if (
                                        resultadoEdad ==
                                        "Mayor de edad"
                                    ) {

                                        Color(0xFFDFF5E5)

                                    } else {

                                        Color(0xFFFFE5E5)
                                    }
                            )
                    ) {

                        Text(

                            text =
                                "✓ $resultadoEdad",

                            modifier =
                                Modifier
                                    .fillMaxWidth()
                                    .padding(17.dp),

                            color =

                                if (
                                    resultadoEdad ==
                                    "Mayor de edad"
                                ) {

                                    Color(0xFF16803C)

                                } else {

                                    Color(0xFFC62828)
                                },

                            fontSize =
                                18.sp,

                            fontWeight =
                                FontWeight.Bold
                        )
                    }


                    Spacer(
                        modifier =
                            Modifier.height(25.dp)
                    )


                    // ==================================================
                    // NUEVO REGISTRO
                    // ==================================================

                    Button(

                        onClick =
                            onNuevoRegistro,

                        modifier =
                            Modifier
                                .fillMaxWidth()
                                .height(50.dp),

                        shape =
                            RoundedCornerShape(15.dp),

                        colors =
                            ButtonDefaults.buttonColors(

                                containerColor =
                                    Color(0xFF315B7D)
                            )
                    ) {

                        Text(

                            text =
                                "NUEVO REGISTRO",

                            fontWeight =
                                FontWeight.Bold
                        )
                    }


                    Spacer(
                        modifier =
                            Modifier.height(10.dp)
                    )


                    // ==================================================
                    // VOLVER
                    // ==================================================

                    OutlinedButton(

                        onClick =
                            onVolver,

                        modifier =
                            Modifier.fillMaxWidth(),

                        shape =
                            RoundedCornerShape(15.dp)
                    ) {

                        Text(
                            text =
                                "VOLVER"
                        )
                    }
                }
            }
        }
    }
}
