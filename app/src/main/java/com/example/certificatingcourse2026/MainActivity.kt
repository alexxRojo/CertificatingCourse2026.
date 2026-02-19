package com.example.certificatingcourse2026

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.certificatingcourse2026.ui.theme.CertificatingCourse2026Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CertificatingCourse2026Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CertificatingCourse(
                        name = "Alexandra Rojo Rivera",
                        course = "Kotlin for Beginners",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun CertificatingCourse(name: String, course: String,  modifier: Modifier = Modifier) {

    Column( //se aplica a todo lo de abajo

        modifier = modifier
            .fillMaxSize()
            .padding(40.dp),
        verticalArrangement= Arrangement.Center
    ) {
        //caja 1
        Box(modifier = Modifier.fillMaxWidth()){ //para que se ocupe todo el ancho//

            Image(
            painter = painterResource(
                id = R.drawable.unam
            ),
            contentDescription = null,
            modifier = Modifier
                .align(Alignment.CenterStart)
                .padding(10.dp)
                .size(50.dp)

        )
            Text(
                text = "Universidad Nacional Autónoma de México",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .align(Alignment.Center)
                    .padding(horizontal=75.dp)
                    )


            Image(
                painter = painterResource(
                    id = R.drawable.unamfi
                ),
                contentDescription = null,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(10.dp)
                    .size(50.dp)
            )


        }
        Box( //caja 2
            
            contentAlignment = Alignment.Center,

        ) {
            Image(
                painter = painterResource(
                    id = R.drawable.android
                ),
                contentDescription = null,
                alpha = 0.2F,
                modifier = Modifier
                    .fillMaxWidth()
            )
            Text(
                text = "This certificate is presented to:",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .padding(bottom = 250.dp),
                textAlign = TextAlign.Center

            )
            Text(
                text = name,
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .padding(bottom = 80.dp),
                textAlign = TextAlign.Center

            )

            Text(
                text = course,
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .padding(top = 200.dp),
                textAlign = TextAlign.Center

            )
            Text(
                    text = "Has completed a 10 hours course on",
            fontSize = 15.sp,
            modifier = Modifier
                .padding(top = 100.dp),
            textAlign = TextAlign.Center)

        }




    }

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CertificatingCourse2026Theme {
        CertificatingCourse("Alexandra Rojo Rivera", course = "Kotlin for Beginners")
    }
}