package com.JuanBenitez.personalcard

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PersonalCard()
        }
    }
}

@Composable
fun PersonalCard(){

    var showNum by remember { mutableStateOf(false) }
    var showSocial by remember { mutableStateOf(false) }
    var showMap by remember { mutableStateOf(false) }
    val context = LocalContext.current


    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF2196F3),
                        Color(0xFFFFFFFF)
                    )
                )
            )
    ){
        // ver pantalla completa
        Scaffold(
            containerColor = Color.Transparent, // 👈 Hace que no tape el degradado
        ) {

                innerPadding->
            Column(
                modifier = Modifier.padding(innerPadding)
                    //.background(Color.Blue)
                    .fillMaxSize()
            ) {
                Row (
                    modifier =Modifier.padding(innerPadding)
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center
                ){
                    Text(
                        text = "JP",
                        color = Color.White,
                        fontSize = 35.sp,
                        fontWeight = FontWeight.Bold,
                        fontStyle = FontStyle.Italic,
                        textAlign = TextAlign.Center
                    )
                }
                Image(
                    painter = painterResource(id = R.drawable.img4),
                    contentDescription = "Foto de perfil" ,
                )
                Row (
                    modifier = Modifier
                        .padding(innerPadding)
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally

                    ) {
                        Text(
                            "Juan Pablo Benitez",
                            color = Color.White,
                            fontSize = 35.sp,
                            fontWeight = FontWeight.Bold,
                            fontStyle = FontStyle.Italic,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            "Estudiante Ingenieria/Administración",
                            color = Color.White,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            fontStyle = FontStyle.Italic,
                            textAlign = TextAlign.Center
                        )
                    }
                }
                Spacer(modifier = Modifier.height(0.dp))
                PuntoConTexto(
                    texto = "Tel",
                    onClick = { showNum = !showNum
                    }
                )
                if (showNum){
                    Column {
                        Text("3203120165",modifier = Modifier.padding(start = 70.dp))
                    }
                }
                PuntoConTexto(
                    texto = "Social",
                    onClick = { showSocial = !showSocial },
                    content = {
                        if (showSocial) {
                            SocialLinks(context)
                        }
                    }
                )

                PuntoConTexto(
                    texto = "Ubicación",
                    onClick = { showMap = !showMap },
                    content = {
                        if (showMap) {
                            MapLinks(context)
                        }
                    }
                )

            }
        }



    }



}

//Layout
//Box
// Column
// Row

@Composable
fun PuntoConTexto(
    texto: String,
    onClick: () -> Unit,
    content: @Composable (() -> Unit)? = null
) {
    Column(Modifier.padding(8.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            // Botón circular
            Button(
                onClick = onClick,
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0D47A1)),
                shape = CircleShape,
                contentPadding = PaddingValues(0.dp),
                modifier = Modifier.size(48.dp)
            ) {}

            // Barra de texto
            Box(
                modifier = Modifier
                    .background(
                        brush = Brush.horizontalGradient(
                            colors = listOf(Color(0xFF0D47A1), Color.White)
                        ),
                        shape = RoundedCornerShape(topEnd = 24.dp, bottomEnd = 24.dp)
                    )
                    .padding(horizontal = 12.dp, vertical = 12.dp)
                    .fillMaxWidth(),
                contentAlignment = Alignment.CenterStart
            ) {
                Text(text = texto, color = Color.White, fontSize = 16.sp)
            }
        }

        // 👇 ¡Ahora sí! Renderiza el contenido debajo y corrido a la derecha
        content?.let {
            Spacer(Modifier.height(4.dp))
            Box(Modifier.padding(start = 56.dp)) { it() } // 48 dp del botón + margen
        }
    }
}


@Composable
fun SocialLinks(context: Context) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.padding(8.dp)
    ) {
        IconButton(
            onClick = {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.linkedin.com/in/tuusuario"))
                context.startActivity(intent)
            }
        ) {
            Image(
                painter = painterResource(id = R.drawable.ic_linkedin),
                contentDescription = "LinkedIn",
                modifier = Modifier.size(40.dp) // tamaño ajustable
            )
        }

        IconButton(onClick = {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.instagram.com/tuusuario"))
            context.startActivity(intent)
        }) {
            Icon(
                painter = painterResource(id = R.drawable.ic_instagram),
                contentDescription = "Instagram",
                tint = Color.Unspecified
            )
        }

        IconButton(onClick = {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://github.com/tuusuario"))
            context.startActivity(intent)
        }) {
            Icon(
                painter = painterResource(id = R.drawable.ic_github),
                contentDescription = "GitHub",
                tint = Color.Unspecified
            )
        }
    }
}

@Composable
fun MapLinks(context: Context) {
    Column(modifier = Modifier.padding(start = 70.dp)) {
        Button(
            onClick = {
                val gmmIntentUri = Uri.parse("geo:0,0?q=Universidad+de+La+Sabana,+Chía,+Colombia")
                val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri).apply {
                    setPackage("com.google.android.apps.maps")
                }
                context.startActivity(mapIntent)
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF2196F3),
                contentColor = Color.White
            )
        ) {
            Text("Abrir en Maps")
        }
    }
}

@Preview(
    showBackground =true
)


@Composable
fun PreviewPersonalCard(){
    PersonalCard()

}



