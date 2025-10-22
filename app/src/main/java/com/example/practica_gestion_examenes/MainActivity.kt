package com.example.practica_gestion_examenes

import android.R
import android.content.Context
import android.os.Bundle
import android.text.Layout
import android.view.Menu
import android.view.RoundedCorner
import android.widget.Button
import android.widget.GridLayout
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.rememberScrollableState
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavHost
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.practica_gestion_examenes.ui.theme.Practica_gestion_examenesTheme
import java.math.BigInteger
import java.nio.file.WatchEvent
import kotlin.math.exp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Practica_gestion_examenesTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Navegation(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

var Control = "git"
@Composable
fun Barra_opciones(modifier: Modifier , controller: NavController , context: Context){
    //Barra de opciones
    Row{
        Button(onClick = { Menu_navegacion(tabla = "Menu", context = context, navController = controller) }, colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent, contentColor = Color.Blue)) {
            Text("Menu")
        }
        Button(onClick = { Menu_navegacion(tabla = "Formulario", context = context, navController = controller) }, colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent, contentColor = Color.Blue)) {
            Text("Formulario")
        }

    }

}

//Funciones secundarias
fun Verificar_Contraseña(Password : String , Usuario : String , navController: NavController , context: Context){
    var Usuario_correcto = "admin"
    var Contraseña_correcta = "123"

    if (Password == Contraseña_correcta && Usuario_correcto == Usuario){
        navController.navigate("Menu")
        Toast.makeText(context,"Has Iniciado sesion correctamente",Toast.LENGTH_LONG).show()
        return

    }
    Toast.makeText(context,"Credenciales incorrectas.",Toast.LENGTH_LONG).show()

}

fun Menu_navegacion(tabla : String , navController: NavController , context: Context){

    Toast.makeText(context,"Has entrado a : ${tabla}", Toast.LENGTH_SHORT).show()
    navController.navigate(tabla)

}

//Funciones primarias
@Composable
fun Navegation(modifier: Modifier = Modifier) {
    var Controller = rememberNavController()
    var Context = LocalContext.current

    NavHost(navController = Controller, startDestination = "Inicio de sesion") {

        //Interfaces principales
        composable("Inicio de sesion"){ Login_usuario(modifier = Modifier, controller = Controller , context = Context) }
        composable("Menu"){ Menu_interfaz(modifier = Modifier, controller = Controller , context = Context) }

        //Tablas
        composable("Usuarios"){ Usuarios_interfaz(modifier = Modifier, controller = Controller , context = Context) }
        composable("Preguntas"){ Preguntas_interfaz(modifier = Modifier, controller = Controller , context = Context) }
        composable("llenados"){ llenados_interfaz(modifier = Modifier, controller = Controller , context = Context) }
        composable("Examenes"){ Examenes_interfaz(modifier = Modifier, controller = Controller , context = Context) }
        composable("Respuestas"){ Respuestas_interfaz(modifier = Modifier, controller = Controller , context = Context) }

        //Formularios
        composable("Usuarios_formulario"){ Usuarios_formulario(modifier = Modifier, controller = Controller , context = Context) }
        composable("Preguntas_formulario"){ Preguntas_formulario(modifier = Modifier, controller = Controller , context = Context) }
        composable("llenados_formulario"){ llenados_formulario(modifier = Modifier, controller = Controller , context = Context) }
        composable("Examenes_formulario"){ Examenes_formulario(modifier = Modifier, controller = Controller , context = Context) }
        composable("Respuestas_formulario"){ Respuestas_formulario(modifier = Modifier, controller = Controller , context = Context) }
    }
}


//Interfaz menu
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Menu_interfaz(modifier: Modifier , controller: NavController, context : Context){

    var menu_desplegado by remember { mutableStateOf(false) }

    var tablas_Examenes = listOf(
        "Usuarios",
        "Preguntas",
        "Llenados",
        "Examenes",
        "Respuestas"
    )

    var tabla by remember { mutableStateOf(tablas_Examenes[0]) }

    Column(modifier = Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally){

        Text(text = "Menu de tablas ", fontSize = 24.sp, fontWeight = FontWeight.ExtraBold)
        ExposedDropdownMenuBox(expanded = menu_desplegado, onExpandedChange = {menu_desplegado=it}

        ) {
            TextField(
                value = tabla,
                onValueChange = {},
                readOnly = true,
                trailingIcon ={ExposedDropdownMenuDefaults.TrailingIcon(expanded = menu_desplegado)},
                modifier=Modifier.fillMaxWidth().menuAnchor()

            )

            DropdownMenu(expanded = menu_desplegado, onDismissRequest = { menu_desplegado = false}) {
                tablas_Examenes.forEach { tabla_seleccionada ->
                    DropdownMenuItem(
                        text ={ Text(tabla_seleccionada) },
                        onClick = {
                            Menu_navegacion(tabla_seleccionada, navController = controller, context = context)
                            tabla = tabla_seleccionada
                            menu_desplegado = false
                        }
                    )
                }

            }
        }




    }
}


//Interfaz inicio de sesion
@Composable
fun Login_usuario(modifier: Modifier , controller: NavController , context: Context){

    var Usuario : String by remember{ mutableStateOf("") }
    var Contraseña : String by remember{ mutableStateOf("")}

    Column(
        Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text(
            text = "Iniciar sesion (Examenes)",
            fontSize = 24.sp,
            fontWeight = FontWeight.ExtraBold,
        )

        Spacer(modifier = Modifier.height(50.dp))

        Text(
            text = "Nombre de usuario :",
            modifier = modifier.align(alignment = Alignment.Start)
        )
        TextField(
            value = Usuario,
            onValueChange = {Usuario = it},
            modifier.fillMaxWidth(),
            placeholder = {Text(text = "Usuario")}
        )

        Spacer(modifier = Modifier.height(50.dp))

        Text(
            text = "Contraseña :",
            modifier = modifier.align(alignment = Alignment.Start)
        )
        TextField(
            value = Contraseña,
            onValueChange = {Contraseña = it},
            visualTransformation = PasswordVisualTransformation(),
            placeholder = {Text(text = "Contraseña")},
            modifier = modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(50.dp))

        Button(
            onClick = { Verificar_Contraseña(Password = Contraseña, Usuario = Usuario, navController = controller , context = context) },
            modifier = Modifier.align(Alignment.End)
        ) {
            Text("Iniciar sesion")
        }
    }
}

/////////////////////////Interfaces tablas


/*
* >>> Tabla : Usuarios
* >> De : Hector
*
* Campos tabla :
*
* -idUsuario -> BIGINT
* -nombre -> VARCHAR(100)
* -correo -> VARCHAR(100)
* -claveAcceso -> VARCHAR(100)
*/
@Composable
fun Usuarios_interfaz(modifier: Modifier , controller: NavController , context: Context){
    val scroll_context = rememberScrollState()

    Column(
        modifier = modifier.fillMaxSize()
            .padding(24.dp)
            .horizontalScroll(scroll_context)
            .padding(8.dp),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Top,

        ){
        //Barra de opciones
        Row{
            Button(onClick = { Menu_navegacion(tabla = "Menu", context = context, navController = controller) }, colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent, contentColor = Color.Blue)) {
                Text("Menu")
            }
            Button(onClick = { Menu_navegacion(tabla = "Usuarios_formulario", context = context, navController = controller) }, colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent, contentColor = Color.Blue)) {
                Text("Formulario")
            }
        }

        //Codigo para las tablas :

        Spacer(modifier = modifier.height(150.dp))
        Text(text = "Tabla usuario", fontSize = 24.sp, fontWeight = FontWeight.ExtraBold,modifier=modifier.align(alignment = Alignment.CenterHorizontally))

        data class Usuario(var idUsuario : Int , var nombre : String , var correo :String , var claveAcceso : String)

        val tabla_usuario = remember {
            mutableStateListOf(
                Usuario(idUsuario = 1, nombre = "Juan", correo = "juan@mail.com", claveAcceso = "1234"),
                Usuario(idUsuario = 2, nombre = "Carlos", correo = "Carlos@mail.com", claveAcceso = "3345"),
                Usuario(idUsuario = 3, nombre = "Luis", correo = "luis@mail.com", claveAcceso = "xyz")
            )
        }
        Spacer(modifier = modifier.height(100.dp))
        Row{
            Text(text = "ID usuario", fontWeight = FontWeight.ExtraBold, fontSize = 24.sp, modifier = modifier.width(150.dp))
            Text(text = "Nombre", fontWeight = FontWeight.ExtraBold, fontSize = 24.sp, modifier = modifier.width(150.dp))
            Text(text = "Correo", fontWeight = FontWeight.ExtraBold, fontSize = 24.sp, modifier = modifier.width(150.dp))
            Text(text = "Clave acceso", fontWeight = FontWeight.ExtraBold, fontSize = 24.sp, modifier = modifier.width(150.dp))
        }

        tabla_usuario.forEachIndexed {
                i,fila ->
            var color_fondo = if (i % 2 == 0) Color.White else Color.LightGray

            Row(modifier = Modifier.background(color_fondo)){
                Text(text = "${fila.idUsuario}", fontWeight = FontWeight.ExtraBold, modifier = modifier.width(150.dp))
                Text(text = "${fila.nombre}", fontWeight = FontWeight.ExtraBold, modifier = modifier.width(150.dp))
                Text(text = "${fila.correo}", fontWeight = FontWeight.ExtraBold, modifier = modifier.width(150.dp))
                Text(text = "${fila.claveAcceso}", fontWeight = FontWeight.ExtraBold, modifier = modifier.width(150.dp))
                Button(onClick = {tabla_usuario.removeAt(i)}, colors = ButtonDefaults.buttonColors(containerColor = Color.Red, contentColor = Color.Black)) {
                    Text(text = "Eliminar")
                }
            }
            Divider()
        }




    }
}

//Formulario usuarios (Hector):
@Composable
fun Usuarios_formulario(modifier: Modifier , controller: NavController , context: Context){
    val scroll_context = rememberScrollState()

    Column(
        modifier = modifier.fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Top,

        ){
        //Regresar a la tabla
        Row{
            Button(onClick = {Menu_navegacion(tabla = "Usuarios" , navController =  controller , context =  context)}, colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent, contentColor = Color.Blue)) {
                Text(text = "Tabla")
            }
        }

        var Nombre by remember { mutableStateOf("") }
        var Correo by remember { mutableStateOf("") }
        var ClaveAcceso by remember { mutableStateOf("") }

        //Codigo para el formulario :
        Spacer(modifier = Modifier.height(150.dp))
        Text(text = "Formulario usuarios", fontWeight = FontWeight.ExtraBold, fontSize = 24.sp, modifier = Modifier.align(alignment = Alignment.CenterHorizontally))

        Spacer(modifier = Modifier.height(100.dp))
        Text(text = "Nombre", fontWeight = FontWeight.ExtraBold)
        TextField(
            value = Nombre,
            onValueChange = { Nombre = it },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
            placeholder = {Text("nombre")},
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(25.dp))
        Text(text = "Correo", fontWeight = FontWeight.ExtraBold)
        TextField(
            value = Correo,
            onValueChange = {Correo = it},
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            placeholder = {Text(text = "Correo")},
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(25.dp))
        Text(text = "Clave acceso", fontWeight = FontWeight.ExtraBold)
        TextField(
            value = ClaveAcceso,
            onValueChange = {ClaveAcceso = it},
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            placeholder = {Text(text = "Clave acceso")},
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(25.dp))
        Button(onClick = { Toast.makeText(context,"Nombre : ${Nombre}", Toast.LENGTH_SHORT).show()
            Toast.makeText(context,"Correo : ${Correo}", Toast.LENGTH_SHORT).show()
            Toast.makeText(context,"Clave Acceso : ${ClaveAcceso}", Toast.LENGTH_SHORT).show()
        }, modifier = Modifier.align(alignment = Alignment.End)){
            Text(text = "Enviar")
        }


    }


}


/*
* >>> Tabla : Preguntas
* >> De : Julio
*
* Campos tabla :
*
* -idPregunta-> BIGINT
* -idExamen -> BIGINT
* -pregunta -> VARCHAR(100)
* -valor -> DOUBLE
*/
@Composable
fun Preguntas_interfaz(modifier: Modifier , controller: NavController , context: Context){
    var scroll = rememberScrollState()

    Column(modifier = modifier.fillMaxSize().padding(24.dp).horizontalScroll(scroll), verticalArrangement = Arrangement.Top, horizontalAlignment = Alignment.Start){
        //Barra de opciones
        Row{
            Button(onClick = { Menu_navegacion(tabla = "Menu", context = context, navController = controller) }, colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent, contentColor = Color.Blue)) {
                Text("Menu")
            }
            Button(onClick = { Menu_navegacion(tabla = "Preguntas_formulario", context = context, navController = controller) }, colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent, contentColor = Color.Blue)) {
                Text("Formulario")
            }

        }

        data class Tabla_preguntas(val idPregunta : Int , val Examen : String , val pregunta : String , val valor : Double )

        Spacer(modifier = Modifier.height(100.dp))

        //Codigo para las tablas :
        var Datos_preguntas = remember { mutableStateListOf(
            Tabla_preguntas(idPregunta = 1 , Examen =  "Redes y Comunicaciones" , pregunta = "Pregunta 1" , valor =  2.0),
            Tabla_preguntas(idPregunta = 2 , Examen =  "Redes y comunicaciones", pregunta = "Pregunta 2" , valor =  4.0),
            Tabla_preguntas(idPregunta = 3 , Examen =  "Redes y Comunicaciones" , pregunta = "Pregunta 3" , valor =  3.0)
        ) }


        Text(text = "Tabla preguntas", fontWeight = FontWeight.ExtraBold , fontSize = 24.sp, modifier = modifier.align(alignment = Alignment.CenterHorizontally))

        Spacer(modifier = Modifier.height(50.dp))
        Row{
            Text(text = "idPregunta", modifier = modifier.width(150.dp), fontWeight = FontWeight.ExtraBold)
            Text(text = "Examen", modifier = modifier.width(150.dp), fontWeight = FontWeight.ExtraBold)
            Text(text = "pregunta", modifier = modifier.width(150.dp), fontWeight = FontWeight.ExtraBold)
            Text(text = "valor", modifier = modifier.width(150.dp), fontWeight = FontWeight.ExtraBold)
            Text(text = "eliminar", modifier = modifier.width(150.dp), fontWeight = FontWeight.ExtraBold)
        }

        Datos_preguntas.forEachIndexed { i,elemento ->
            var bgcolor = if (i%2 == 0) Color.White else Color.LightGray

            Spacer(modifier = modifier.height(10.dp))
            Row(modifier = Modifier.background(color = bgcolor )){
                Text(text = "${elemento.idPregunta}", modifier = modifier.width(150.dp), fontWeight = FontWeight.ExtraBold)
                Text(text = "${elemento.Examen}", modifier = modifier.width(150.dp), fontWeight = FontWeight.ExtraBold)
                Text(text = "${elemento.pregunta}", modifier = modifier.width(150.dp), fontWeight = FontWeight.ExtraBold)
                Text(text = "${elemento.valor}", modifier = modifier.width(150.dp), fontWeight = FontWeight.ExtraBold)
                Button(onClick = {Datos_preguntas.removeAt(i)}, colors = ButtonDefaults.buttonColors(contentColor = Color.Black, containerColor = Color.Red)) {
                    Text(text = "Eliminar")
                }
                Divider()
            }
        }



    }
}

//Formulario preguntas (Julio):
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Preguntas_formulario(modifier: Modifier , controller: NavController , context: Context){
    Column(modifier = modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.Top, horizontalAlignment = Alignment.Start){
        //Regresar a la tabla
        Row{
            Button(onClick = {Menu_navegacion(tabla = "Preguntas" , navController =  controller , context =  context)}, colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent, contentColor = Color.Blue)) {
                Text(text = "Tabla")
            }
        }

        /*
        * >>> Tabla : Preguntas
        * >> De : Julio
        *
        * Campos tabla :
        *
        * -idPregunta-> BIGINT
        * -idExamen -> BIGINT
        * -pregunta -> VARCHAR(100)
        * -valor -> DOUBLE
        */

        var idExamen by remember { mutableStateOf("") }
        var pregunta by remember { mutableStateOf("") }
        var valor by remember { mutableStateOf("") }

        var expandido by remember { mutableStateOf(false) }

        var opciones = listOf("Redes y comunicaciones","Seguridad informatica","Bases de datos")

        var opcion_actual by remember { mutableStateOf(opciones[0]) }


        //Codigo el formulario :
        Spacer(modifier = modifier.height(150.dp))
        Text(text = "Formulario preguntas", fontSize = 24.sp, fontWeight = FontWeight.ExtraBold ,modifier = modifier.align(alignment = Alignment.CenterHorizontally))

        Spacer(modifier = modifier.height(25.dp))
        Text(text = "Examen: ")
        ExposedDropdownMenuBox(expanded = expandido, onExpandedChange = {expandido=it}) {

            TextField(
                value = opcion_actual,
                onValueChange = {},
                readOnly = true,
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandido)},
                modifier = Modifier.menuAnchor().fillMaxWidth()
            )

            DropdownMenu(expanded = expandido, onDismissRequest = {expandido=false}) {
                opciones.forEach { Opcion ->
                    DropdownMenuItem(
                        text = {Text("${Opcion}")},
                        onClick = {
                            opcion_actual = Opcion
                            expandido=false
                        }
                    )

                }
            }

        }


        Spacer(modifier = modifier.height(25.dp))
        Text(text = "Pregunta : ")
        TextField(
            value = pregunta,
            onValueChange = {pregunta=it},
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
            placeholder = {Text(text = "Pregunta")},
            modifier = modifier.fillMaxWidth()

        )

        Spacer(modifier = modifier.height(25.dp))
        Text(text = "Valor : ")
        TextField(
            value = valor,
            onValueChange = {valor=it},
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            placeholder = {Text(text = "Valor")},
            modifier = modifier.fillMaxWidth(),
        )
        Spacer(modifier = modifier.height(25.dp))

        Button(
            onClick = {
                Toast.makeText(context,"ID examen : ${idExamen}", Toast.LENGTH_LONG).show()
                Toast.makeText(context,"pregunta : ${pregunta}", Toast.LENGTH_LONG).show()
                Toast.makeText(context,"valor : ${valor}", Toast.LENGTH_LONG).show()
            },
            modifier = Modifier.align(alignment = Alignment.End)
        ) {
            Text(text = "Enviar")
        }


    }
}



/*
* >>> Tabla : llenados
* >> De : Huitron
*
* Campos tabla :
*
* -idLlenados-> BIGINT
* -idUsuario -> BIGINT
* -idRespuesta -> BIGINT
*/
@Composable
fun llenados_interfaz(modifier: Modifier , controller: NavController , context: Context){
    var scroll = rememberScrollState()

    Column(modifier = modifier.fillMaxSize().horizontalScroll(scroll).padding(24.dp), verticalArrangement = Arrangement.Top, horizontalAlignment = Alignment.Start){
        //Barra de opciones
        Row{
            Button(onClick = { Menu_navegacion(tabla = "Menu", context = context, navController = controller) }, colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent, contentColor = Color.Blue)) {
                Text("Menu")
            }
            Button(onClick = { Menu_navegacion(tabla = "llenados_formulario", context = context, navController = controller) }, colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent, contentColor = Color.Blue)) {
                Text("Formulario")
            }

        }

        data class Tabla_llenados(var idLlenados : Int , var Usuario : String , var Respuesta : String)

        var Datos_llenados = remember { mutableStateListOf(
            Tabla_llenados(idLlenados = 1, Usuario = "Juan" , Respuesta =  "A"),
            Tabla_llenados(idLlenados = 2, Usuario = "Carlos" , Respuesta =  "B"),
            Tabla_llenados(idLlenados = 3, Usuario = "Luis" , Respuesta =  "C")
        ) }

        //Codigo para las tablas :
        Spacer(modifier = modifier.height(150.dp))
        Text(text = "Tabla llenados", fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, modifier = Modifier.align(alignment = Alignment.CenterHorizontally))

        Spacer(modifier = modifier.height(100.dp))
        Row {
            Text(text = "idLlenados", modifier = modifier.width(150.dp), fontWeight = FontWeight.ExtraBold)
            Text(text = "Usuario", modifier = modifier.width(150.dp), fontWeight = FontWeight.ExtraBold)
            Text(text = "Respuesta", modifier = modifier.width(150.dp), fontWeight = FontWeight.ExtraBold)
            Text(text = "eliminar", modifier = modifier.width(150.dp), fontWeight = FontWeight.ExtraBold)
        }

        Datos_llenados.forEachIndexed { i,fila ->
            var bgcolor = if (i % 2 == 0) Color.White else Color.LightGray


            Row(modifier = modifier.background(color = bgcolor)) {
                Text(text = "${fila.idLlenados}", fontWeight = FontWeight.ExtraBold, modifier = Modifier.width(150.dp))
                Text(text = "${fila.Usuario}", fontWeight = FontWeight.ExtraBold, modifier = Modifier.width(150.dp))
                Text(text = "${fila.Respuesta}", fontWeight = FontWeight.ExtraBold, modifier = Modifier.width(150.dp))
                Button(onClick = {Datos_llenados.removeAt(i)}, colors = ButtonDefaults.buttonColors(contentColor = Color.Black, containerColor = Color.Red)) {
                    Text(text = "eliminar")
                }
            }

        }

    }
}

//Formulario llenados (Huitron):
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun llenados_formulario(modifier: Modifier , controller: NavController , context: Context){
    Column(modifier = modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.Top, horizontalAlignment = Alignment.Start){
        //Regresar a la tabla
        Row{
            Button(onClick = {Menu_navegacion(tabla = "llenados" , navController =  controller , context =  context)}, colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent, contentColor = Color.Blue)) {
                Text(text = "Tabla")
            }
        }


        var idRespuesta by remember { mutableStateOf("") }

        var expandido_usuario by remember {mutableStateOf(value = false)}
        var opciones_usuario = listOf("Juan","Carlos","Luis")
        var opcion_usuario_seleccionada by remember { mutableStateOf(opciones_usuario[0]) }

        data class respuestas(var examen : String , var pregunta : String , var respuesta : String)
        var expandido_respuesta by remember {mutableStateOf(value = false)}
        var opciones_respuesta = listOf(
            respuestas(examen = "Redes y comunicaciones", pregunta = "Pregunta 1", respuesta = "A") ,
            respuestas(examen = "Redes y comunicaciones" , pregunta = "Pregunta 1", respuesta = "B") ,
            respuestas(examen = "Redes y comunicaciones" , pregunta = "Pregunta 1", respuesta = "C")
        )

        var opcion_respuesta_seleccionada by remember { mutableStateOf(" ${opciones_respuesta[0].examen}: ${opciones_respuesta[0].pregunta} : ${opciones_respuesta[0].respuesta}")}


        //Codigo para el formulario :
        Spacer(modifier = modifier.height(150.dp))
        Text(text = "Formulario llenados", modifier = Modifier.align(Alignment.CenterHorizontally), fontSize = 24.sp, fontWeight = FontWeight.ExtraBold)
        Spacer(modifier = modifier.height(100.dp))

        Text(text = "Usuario : ")
        ExposedDropdownMenuBox(expanded = expandido_usuario, onExpandedChange = {expandido_usuario = it} ) {
            TextField(
                value = opcion_usuario_seleccionada,
                onValueChange = {},
                readOnly = true,
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = false)},
                modifier = modifier.menuAnchor().fillMaxWidth()
            )

            DropdownMenu(expanded = expandido_usuario, onDismissRequest = {expandido_usuario=false}) {
                opciones_usuario.forEach { Usuario ->
                    DropdownMenuItem(
                        text = {Text("${Usuario}")},
                        onClick = {
                            expandido_usuario = false
                            opcion_usuario_seleccionada = Usuario
                        }

                    )

                }

            }


        }

        Spacer(modifier = Modifier.height(50.dp))

        ExposedDropdownMenuBox(expanded = expandido_respuesta, onExpandedChange = {expandido_respuesta = it} ) {
            TextField(
                value = opcion_respuesta_seleccionada,
                onValueChange = {},
                readOnly = true,
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = false)},
                modifier = modifier.menuAnchor().fillMaxWidth()
            )

            DropdownMenu(expanded = expandido_respuesta, onDismissRequest = {expandido_respuesta=false}) {
                opciones_respuesta.forEach { Respuesta ->
                    DropdownMenuItem(
                        text = {Text("${Respuesta.examen} : ${Respuesta.pregunta} : ${Respuesta.respuesta}")},
                        onClick = {
                            expandido_respuesta = false
                            opcion_respuesta_seleccionada = " ${Respuesta.examen} : ${Respuesta.pregunta} : ${Respuesta.respuesta} "
                        }

                    )

                }

            }


        }

        Button(onClick = {
            Toast.makeText(context,"id usuario : ${opcion_usuario_seleccionada}",Toast.LENGTH_SHORT).show()
            Toast.makeText(context,"id respuesta : ${idRespuesta}",Toast.LENGTH_SHORT).show()
        }, modifier = Modifier.align(alignment = Alignment.End)) {
            Text(text = "Enviar")
        }


    }
}


/*
* >>> Tabla : Examenes
* >> De : Jamnel
*
* Campos tabla :
*
* -idExamen-> BIGINT
* -tituloExamen -> VARCHAR
* -descripcion -> VARCHAR
*/
@Composable
fun Examenes_interfaz(modifier: Modifier , controller: NavController , context: Context){
    var scroll = rememberScrollState()

    data class Examen(var idExamen: Int , val tituloExamen : String , val descripcion : String )


    var Tabla_examenes = remember { mutableStateListOf(
        Examen(idExamen = 1, tituloExamen = "Redes y Comunicaciones", descripcion = "Evaluación sobre protocolos TCP/IP, capas OSI y direccionamiento IP."),
        Examen(idExamen = 2, tituloExamen = "Seguridad Informática", descripcion = "Prueba sobre cifrado, autenticación, malware y políticas de seguridad."),
        Examen(idExamen = 3, tituloExamen = "Bases de Datos", descripcion = "Examen sobre modelado relacional, consultas SQL y normalización.")
    ) }

    Column(modifier = modifier.fillMaxSize().horizontalScroll(scroll).padding(24.dp), verticalArrangement = Arrangement.Top, horizontalAlignment = Alignment.Start){

        //Barra de opciones
        Row{
            Button(onClick = { Menu_navegacion(tabla = "Menu", context = context, navController = controller) }, colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent, contentColor = Color.Blue)) {
                Text("Menu")
            }
            Button(onClick = { Menu_navegacion(tabla = "Examenes_formulario", context = context, navController = controller) }, colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent, contentColor = Color.Blue)) {
                Text("Formulario")
            }

        }

        Spacer(modifier = Modifier.height(100.dp))
        //Codigo para las tablas :
        Text(text = "Tabla examenes", fontWeight = FontWeight.ExtraBold, fontSize = 24.sp, modifier = Modifier.align(alignment = Alignment.CenterHorizontally))
        Spacer(modifier = Modifier.height(20.dp))
        Row{
            Text(text = "idExamen", modifier = modifier.width(150.dp), fontWeight = FontWeight.ExtraBold)
            Text(text = "titulo examen", modifier = modifier.width(150.dp),fontWeight = FontWeight.ExtraBold)
            Text(text = "descripcion", modifier = modifier.width(150.dp),fontWeight = FontWeight.ExtraBold)
        }

        Tabla_examenes.forEachIndexed { i,fila ->
            var bgcolor = if (i % 2 == 0) Color.White else Color.LightGray


            Spacer(modifier = Modifier.height(20.dp))
            Row(modifier = Modifier.background(bgcolor).padding(24.dp)){
                Text(text = "${fila.idExamen}", modifier = Modifier.width(150.dp))
                Text(text = "${fila.tituloExamen}", modifier = Modifier.width(150.dp))
                Text(text = "${fila.descripcion}", modifier = Modifier.width(150.dp))
                Button(onClick = {Tabla_examenes.removeAt(i)}, colors = ButtonDefaults.buttonColors(containerColor = Color.Red, contentColor = Color.Black)) {
                    Text(text = "Eliminar")
                }


            }

        }





    }
}

//Formulario examenes (Jamnel):
@Composable
fun Examenes_formulario(modifier: Modifier , controller: NavController , context: Context){

    var IdExamen by remember{mutableStateOf("")}
    var tituloexamen by remember{mutableStateOf("")}
    var descripcion by remember{mutableStateOf("")}


    Column(modifier = modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.Top, horizontalAlignment = Alignment.Start){

        //Regresar a la tabla
        Row{
            Button(onClick = {Menu_navegacion(tabla = "Examenes" , navController =  controller , context =  context)}, colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent, contentColor = Color.Blue)) {
                Text(text = "Tabla")
            }
        }

        //Codigo para el formulario :
        Spacer( modifier.height(100.dp))
        Text(text = "Formulario examenes", modifier = modifier.padding(24.dp).align(alignment = Alignment.CenterHorizontally), fontWeight = FontWeight.ExtraBold, fontSize = 24.sp)

        Text(text = "ID Examen :", modifier = modifier.align(alignment = Alignment.Start))
        TextField(
            value = IdExamen,
            onValueChange = {IdExamen = it},
            placeholder = {Text("ID Examen")},
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = modifier.height(40.dp))

        Text(text = "Titulo examen :", modifier = modifier.align(alignment = Alignment.Start))
        TextField(
            value = tituloexamen,
            onValueChange = {tituloexamen= it},
            placeholder = {Text("Titulo examen")},
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = modifier.height(40.dp))

        Text(text = "Descripcion :", modifier = modifier.align(alignment = Alignment.Start))
        TextField(
            value = descripcion,
            onValueChange = {descripcion= it},
            placeholder = {Text("descripcion")},
            modifier = Modifier.fillMaxWidth()
        )

        Button(onClick = {
            Toast.makeText(context,"ID Examen : ${IdExamen}",Toast.LENGTH_SHORT).show()
            Toast.makeText(context,"Titulo : ${tituloexamen}",Toast.LENGTH_SHORT).show()
            Toast.makeText(context,"Descripcion : ${descripcion}",Toast.LENGTH_SHORT).show()
        }, modifier = Modifier.align(alignment = Alignment.End)) {
            Text(text = "Enviar")
        }






    }
}


/*
* >>> Tabla : Respuestas
* >> De : Mario
*
* Campos tabla :
*
* -idRespuesta-> BIGINT
* -idPregunta -> BIGINT
* -respuesta -> VARCHAR
* -correcta -> INT
*/
@Composable
fun Respuestas_interfaz(modifier: Modifier , controller: NavController , context: Context){
    var scroll = rememberScrollState()

    Column(modifier = modifier.fillMaxSize().padding(24.dp).horizontalScroll(scroll), verticalArrangement = Arrangement.Top, horizontalAlignment = Alignment.Start){


        data class Respuestas(
            var idRespuestas: Int,
            var Pregunta: String,
            var respuesta: String,
            var correcta: Int,
            var examen: String
        )

        var Lista_datos = remember {
            mutableStateListOf(
                Respuestas(idRespuestas = 1, Pregunta = "Pregunta 1", respuesta = "A", correcta = 0, examen = "Redes y comunicación"),
                Respuestas(idRespuestas = 2, Pregunta = "Pregunta 1", respuesta = "B", correcta = 0, examen = "Redes y comunicación"),
                Respuestas(idRespuestas = 3, Pregunta = "Pregunta 1", respuesta = "C", correcta = 1, examen = "Redes y comunicación"),
                Respuestas(idRespuestas = 4, Pregunta = "Pregunta 2", respuesta = "A", correcta = 1, examen = "Seguridad informática"),
                Respuestas(idRespuestas = 5, Pregunta = "Pregunta 2", respuesta = "B", correcta = 0, examen = "Seguridad informática"),
                Respuestas(idRespuestas = 6, Pregunta = "Pregunta 2", respuesta = "C", correcta = 0, examen = "Seguridad informática"),
            )
        }

        //Barra de opciones
        Row(){
            Button(onClick = { Menu_navegacion(tabla = "Menu", context = context, navController = controller) }, colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent, contentColor = Color.Blue)) {
                Text("Menu")
            }
            Button(onClick = { Menu_navegacion(tabla = "Respuestas_formulario", context = context, navController = controller) }, colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent, contentColor = Color.Blue)) {
                Text("Formulario")
            }

        }


        //Codigo para las tablas :

        Spacer(modifier = modifier.height(150.dp))

        Text(text = "Tabla respuestas", fontWeight = FontWeight.ExtraBold , fontSize = 24.sp, modifier = modifier.align(
            Alignment.CenterHorizontally))

        Spacer(modifier = modifier.height(100.dp))
        Row{
            Text(text = "idRespuesta", modifier = modifier.width(150.dp), fontWeight = FontWeight.ExtraBold)
            Text(text = "Pregunta", modifier = modifier.width(100.dp), fontWeight = FontWeight.ExtraBold)
            Text(text = "respuesta", modifier = modifier.width(100.dp), fontWeight = FontWeight.ExtraBold)
            Text(text = "correcta", modifier = modifier.width(100.dp), fontWeight = FontWeight.ExtraBold)
            Text(text = "examen", modifier = modifier.width(100.dp), fontWeight = FontWeight.ExtraBold)

        }

        Spacer(modifier = modifier.height(20.dp))
        Lista_datos.forEachIndexed { i,elemento ->
            var bgcolor = if (i % 2 == 0) Color.White else Color.LightGray


            Row(modifier = Modifier.background(bgcolor)){
                Text(text = "${elemento.idRespuestas}", modifier = modifier.width(150.dp), fontWeight = FontWeight.ExtraBold)
                Text(text = "${elemento.Pregunta}", modifier = modifier.width(100.dp), fontWeight = FontWeight.ExtraBold)
                Text(text = "${elemento.respuesta}", modifier = modifier.width(100.dp), fontWeight = FontWeight.ExtraBold)
                Text(text = "${elemento.correcta}", modifier = modifier.width(100.dp), fontWeight = FontWeight.ExtraBold)
                Text(text = "${elemento.examen}", modifier = modifier.width(100.dp), fontWeight = FontWeight.ExtraBold)
                Button(onClick = {Lista_datos.removeAt(i)}, colors = ButtonDefaults.buttonColors(contentColor = Color.Black, containerColor = Color.Red)) {
                    Text(text = "Eliminar")
                }
            }
        }
    }
}

//Formulario respuestas (Mario):
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Respuestas_formulario(modifier: Modifier , controller: NavController , context: Context){
    Column(modifier = modifier.fillMaxSize(), verticalArrangement = Arrangement.Top, horizontalAlignment = Alignment.Start){

        //Regresar a la tabla
        Row{
            Button(onClick = {Menu_navegacion(tabla = "Respuestas" , navController =  controller , context =  context)}, colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent, contentColor = Color.Blue)) {
                Text(text = "Tabla")
            }


        }

        var idPregunta by remember { mutableStateOf("") }
        var respuesta by remember { mutableStateOf("") }

        var opcion_expandida by remember { mutableStateOf(false)}

        var opciones = listOf(
            "0","1"
        )

        var opcion by remember { mutableStateOf(opciones[0]) }

        var expandido_pregunta by remember { mutableStateOf(false) }

        data class pregunta(var Examen : String , var Pregunta : String)

        var opciones_preguntas = listOf(
            pregunta(Examen = "Redes y comunicacion", Pregunta = "Pregunta 1"),
            pregunta(Examen = "Redes y comunicacion", Pregunta = "Pregunta 2"),
            pregunta(Examen = "Redes y comunicacion", Pregunta = "Pregunta 3") ,
            pregunta(Examen = "Seguridad informatica", Pregunta = "Pregunta 1"),
            pregunta(Examen = "Seguridad informatica", Pregunta = "Pregunta 2"),
            pregunta(Examen = "Seguridad informatica", Pregunta = "Pregunta 3")

        )

        var opcion_pregunta_actual by remember { mutableStateOf("${opciones_preguntas[0].Examen} : ${opciones_preguntas[0].Pregunta}") }


        //Codigo para el formulario  :



        Column(modifier = modifier.fillMaxSize().padding(24.dp),Arrangement.Center,Alignment.CenterHorizontally){
            Text(text = "Tabla respuestas", fontWeight = FontWeight.ExtraBold, fontSize = 24.sp)


            Spacer(modifier = modifier.height(24.dp))
            Text(text = "Pregunta :", modifier = Modifier.align(alignment = Alignment.Start))
            ExposedDropdownMenuBox(expanded = expandido_pregunta, onExpandedChange = {expandido_pregunta = it} ) {
                TextField(
                    value = opcion_pregunta_actual,
                    onValueChange = {},
                    readOnly = true,
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = false)},
                    modifier = modifier.menuAnchor().fillMaxWidth()
                )

                DropdownMenu(expanded = expandido_pregunta, onDismissRequest = {expandido_pregunta=false}) {
                    opciones_preguntas.forEach { Pregunta ->
                        DropdownMenuItem(
                            text = {Text("${Pregunta.Examen} : ${Pregunta.Pregunta}")},
                            onClick = {
                                expandido_pregunta = false
                                opcion_pregunta_actual = "${Pregunta.Examen} : ${Pregunta.Pregunta}"
                            }

                        )

                    }

                }


            }

            Spacer(modifier = modifier.height(24.dp))
            Text(text = "Respuesta :",modifier = Modifier.align(alignment = Alignment.Start))
            TextField(
                value = respuesta,
                onValueChange = {respuesta = it},
                placeholder = {Text(text = "Respuesta")},
                modifier = modifier.fillMaxWidth()
            )

            Spacer(modifier = modifier.height(24.dp))
            Text(text = "Correcta :",modifier = Modifier.align(alignment = Alignment.Start))
            ExposedDropdownMenuBox(expanded = opcion_expandida, onExpandedChange = {opcion_expandida = it}) {
                TextField(
                    value = opcion,
                    onValueChange = {},
                    readOnly = true,
                    trailingIcon = {ExposedDropdownMenuDefaults.TrailingIcon(expanded = opcion_expandida)},
                    modifier = Modifier.fillMaxWidth().menuAnchor()
                )

                DropdownMenu(expanded = opcion_expandida, onDismissRequest = {opcion_expandida = false}) {
                    opciones.forEach { c_opcion ->
                        DropdownMenuItem(
                            text = {Text("${c_opcion}")},
                            onClick = {
                                opcion = c_opcion
                                opcion_expandida = false
                            }
                        )
                    }
                }
            }

            Button(onClick = {}, modifier = Modifier.align(alignment = Alignment.End)){
                Text(text = "Enviar")
            }


        }


    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Practica_gestion_examenesTheme {
        Navegation()
    }
}