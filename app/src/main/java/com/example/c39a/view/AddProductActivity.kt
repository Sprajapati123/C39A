package com.example.c39a.view

import android.app.Activity
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.c39a.model.ProductModel
import com.example.c39a.repository.ProductRepoImpl
import com.example.c39a.viewmodel.ProductViewModel

class AddProductActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AddProductBody()
        }
    }
}

@Composable
fun AddProductBody() {

    val viewmodel = remember { ProductViewModel(ProductRepoImpl()) }

    val context = LocalContext.current
    val activity = context as Activity
    var name by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    val id : String? = activity.intent.getStringExtra("id")

    val products =
        viewmodel.products.observeAsState(initial = null)

    LaunchedEffect(products.value) {
        viewmodel.getProductByID(id.toString())
        if(products.value != null){
            name = products.value!!.productName
            price = products.value!!.price.toString()
            description = products.value!!.desc
        }
    }




    LazyColumn {
        item {
            Spacer(modifier = Modifier.height(20.dp))
            OutlinedTextField(
                value = name,
                onValueChange = {
                    //ram
                    name = it
                },
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth(),
                placeholder = {
                    Text("Product name")
                },
                colors = TextFieldDefaults.colors(
                    unfocusedIndicatorColor = Color.Transparent,
                    unfocusedContainerColor = Color.Gray.copy(alpha = 0.1f),
                    focusedContainerColor = Color.Gray.copy(alpha = 0.1f),
                    focusedIndicatorColor = Color.Blue,
                )
            )
            Spacer(modifier = Modifier.height(20.dp))

            OutlinedTextField(
                value = price,
                onValueChange = {
                    //ram
                    price = it
                },
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth(),
                placeholder = {
                    Text("Product price")
                },
                colors = TextFieldDefaults.colors(
                    unfocusedIndicatorColor = Color.Transparent,
                    unfocusedContainerColor = Color.Gray.copy(alpha = 0.1f),
                    focusedContainerColor = Color.Gray.copy(alpha = 0.1f),
                    focusedIndicatorColor = Color.Blue,
                )
            )
            Spacer(modifier = Modifier.height(20.dp))

            OutlinedTextField(
                value = description,
                onValueChange = {
                    //ram
                    description = it
                },
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth(),
                placeholder = {
                    Text("Product description")
                },
                colors = TextFieldDefaults.colors(
                    unfocusedIndicatorColor = Color.Transparent,
                    unfocusedContainerColor = Color.Gray.copy(alpha = 0.1f),
                    focusedContainerColor = Color.Gray.copy(alpha = 0.1f),
                    focusedIndicatorColor = Color.Blue,
                )
            )
            Spacer(modifier = Modifier.height(20.dp))

            ElevatedButton(onClick = {
                if(id == null){
                    val model = ProductModel(
                        id = "",
                        productName = name,
                        price = price.toDouble(),
                        desc = description
                    )
                    viewmodel.addProduct(model) { success, message ->
                        if (success) {
                            Toast.makeText(context, message, Toast.LENGTH_LONG).show()
                            activity.finish()
                        } else {
                            Toast.makeText(context, message, Toast.LENGTH_LONG).show()

                        }
                    }
                }else{
                    val model = ProductModel(
                        id = id,
                        productName = name,
                        price = price.toDouble(),
                        desc = description
                    )
                    viewmodel.updateProduct(id, model) { success, message ->
                        if (success) {
                            Toast.makeText(context, message, Toast.LENGTH_LONG).show()
                            activity.finish()
                        } else {
                            Toast.makeText(context, message, Toast.LENGTH_LONG).show()

                        }
                    }
                }

            }) {
                if(id == null){
                    Text("Add Products")
                }else{
                    Text("Update Products")

                }

            }
        }
    }
}

@Preview
@Composable
fun AddProductPreview() {
    AddProductBody()
}