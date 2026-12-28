package com.example.c39a

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Preview
import com.example.c39a.ui.theme.C39ATheme

class CalculatorActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CalcBody()
        }
    }
}

@Composable
fun CalcBody() {

    val age: Int = 20

    var num1 by remember { mutableStateOf("") }
    var num2 by remember { mutableStateOf("") }

    var result by remember { mutableStateOf("") }

    Scaffold { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            item {

                OutlinedTextField(
                    value = num1,
                    onValueChange = {
                        num1 = it
                    },
                    modifier = Modifier.testTag("num1")
                )

                OutlinedTextField(
                    value = num2,
                    onValueChange = {
                        num2 = it
                    },
                    modifier = Modifier.testTag("num2")
                )

                ElevatedButton(
                    onClick = {
                        val sum: Int = num1.toInt() + num2.toInt();
                        result = "sum is $sum"
                    }, modifier = Modifier.testTag("btnAdd")
                ) {
                    Text("Add")
                }

                if (result.isNotEmpty()) {
                    Text(result, modifier = Modifier.testTag("result"))
                }

            }

        }
    }
}

@Preview(showBackground = true)
@Composable
fun CalcPreview() {
    CalcBody()
}