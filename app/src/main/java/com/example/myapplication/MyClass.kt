package com.example.myapplication

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.Button
import androidx.compose.material3.Divider
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme


fun isValidEmail(email: String): Boolean {
    return email.contains("@") && email.contains(".")
}

class MyClass : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
           Box(
               modifier = Modifier.fillMaxSize(),
               contentAlignment = Alignment.Center
           ) {
             MyButton()
           }
        }
    }
}


@Composable
fun MyButton() {
    var text by remember { mutableStateOf("Нажми меня") }
    Column {
        Text(text)
        Button(
            modifier = Modifier.testTag("btn"),
            onClick = { text = "Нажато!" }
        ) {
            Text("Кнопка")
        }
    }
}




@Composable
fun Greeting(str: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $str!",
        modifier = modifier
    )
}

@SuppressLint("UnrememberedMutableState")
@Preview(showSystemUi = true)
@Composable
fun PrevMy() {
    val colors = listOf(Color.Red, Color.Green, Color.Blue)
    val selectedOption = remember { mutableStateOf(colors[0]) }
    Column(modifier =Modifier.padding(top = 50.dp)) {

        LinearProgressIndicator()
        Divider()
        //HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)
        Box( Modifier.padding(10.dp).size(100.dp).background(color = selectedOption.value))
        colors.forEach { color ->
            val selected = selectedOption.value == color
            Box(
                Modifier.padding(8.dp)
                    .size(60.dp)
                    .background(color = color)
                    .selectable(
                        selected = selected,
                        onClick = { selectedOption.value = color }
                    )
                    .border(
                        width= if(selected) 3.dp else 0.dp,
                        color = Color.Black
                    )
            ) } }
}



data class Student(val name: String, val age: Int)

@Composable
fun GreetingPreview() {
    MyApplicationTheme {
        val students = listOf(Student("Ivan",20), Student("Olga",19),
            Student("Maria",18),
            Student("Peter", 21))
        Column(modifier = Modifier.padding(vertical = 50.dp)){
            for(s in students){
                Row(modifier = Modifier.padding(10.dp).fillMaxWidth()){
                    Box(modifier=Modifier.size(50.dp).background(Color.Cyan))
                    Text(text = s.name, fontSize = 28.sp, modifier = Modifier.padding(10.dp))
                }
            }
        }
    }
}




@Composable
fun GreetingPreview2() {
    MyApplicationTheme {
       Box(
           modifier = Modifier.fillMaxSize().border(10.dp,Color.Green),
           contentAlignment = Alignment.Center
       ) {
            Box(
                modifier = Modifier.size(200.dp).background(Color.Red)
            ) {

            }
       }
    }
}