package com.example.c39a.view

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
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
        productVM.allProducts.
        observeAsState(initial = emptyList())

    val loading = productVM.loading.observeAsState(
        initial = false
    )


    Scaffold { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            if(loading.value){
                item {
                    CircularProgressIndicator()
                }
            }else{
                items(allProducts.value!!.size){index->
                    var data = allProducts.value!![index];
                    Column() {
                        Text(data.productName)
                        Text(data.price.toString())
                        Text(data.desc)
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