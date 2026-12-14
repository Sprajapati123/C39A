package com.example.c39a.view

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.c39a.R
import com.example.c39a.repository.ProductRepoImpl
import com.example.c39a.view.ui.theme.C39ATheme
import com.example.c39a.viewmodel.ProductViewModel

class HomeScreen : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HomeBody()
        }
    }
}

@Composable
fun HomeBody() {

    val productVM = remember {
        ProductViewModel(ProductRepoImpl())
    }

    LaunchedEffect(Unit) {
        productVM.getAllProduct()
    }

    val allProducts =
        productVM.allProducts.observeAsState(initial = emptyList())

    val loading = productVM.loading.observeAsState(
        initial = false
    )

    val context = LocalContext.current

    val activity = context as Activity


    Scaffold { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {


            if (loading.value) {
                item {
                    CircularProgressIndicator()
                }
            } else {
                items(allProducts.value!!.size) { index ->
                    var data = allProducts.value!![index];
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp)
                    ) {
                        Row(modifier = Modifier.fillMaxSize()) {
                            Column(
                                modifier = Modifier
                                    .weight(2f)
                                    .padding(20.dp)
                            ) {
                                Text(data.productName)
                                Text(data.price.toString())
                                Text(data.desc)

                                //

                            }

                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center,
                                modifier = Modifier.weight(1f)
                            ) {
                                IconButton(onClick = {
                                    val intent = Intent(context, AddProductActivity::class.java);
                                    intent.putExtra("id", data.id)


                                    activity.startActivity(intent)
                                }) {
                                    Icon(
                                        Icons.Default.Edit,
                                        contentDescription = null,
                                        tint = Color.Green
                                    )
                                }
                                IconButton(onClick = {
                                    productVM.deleteProduct(data.id.toString()) { success, message ->
                                        if (success) {
                                            Toast.makeText(context, message, Toast.LENGTH_LONG)
                                                .show()
                                        } else {
                                            Toast.makeText(context, message, Toast.LENGTH_LONG)
                                                .show()
                                        }
                                    }
                                }) {
                                    Icon(
                                        Icons.Default.Delete,
                                        contentDescription = null,
                                        tint = Color.Red
                                    )
                                }

                            }
                        }
                    }

                }
            }
//            item {  }
//            items()
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomePreview() {
    HomeBody()
}