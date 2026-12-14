package com.example.c39a.view

import UserRepoImpl
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Factory
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.c39a.R
import com.example.c39a.viewmodel.UserViewModel

@Composable
fun ProfileBody2() {
    val userViewModel = remember { UserViewModel(UserRepoImpl()) }

    val userId = userViewModel.userId.observeAsState(initial = "")

    LaunchedEffect(userId) {
        if (userId.value == null) {
            userViewModel.getCurrentUser()
        }
        userViewModel.getUserById(userId.value)
    }

    val users = userViewModel.user.observeAsState(initial = null)


    LazyColumn(modifier = Modifier.fillMaxSize()) {
        item {
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Image(
                    painter = painterResource(R.drawable.apple),
                    contentDescription = null,
                    modifier = Modifier.clip(shape = CircleShape)
                )
                Spacer(modifier = Modifier.width(20.dp))

                Column(

                ) {
                    Text("Sandis Prajapati", style = TextStyle(fontWeight = FontWeight.Bold))
                    Text("sandis@gmail.com")

                    ElevatedButton(
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Blue
                        ),

                        onClick = {

                        }) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Edit, contentDescription = null)
                            Spacer(modifier = Modifier.width(10.dp))
                            Text("Edit Profile")
                        }
                    }
                }

            }

            Spacer(modifier = Modifier.height(20.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            )
            {
                Icon(Icons.Default.Factory, contentDescription = null)
                Text(
                    "Favourites", modifier = Modifier
                        .weight(5f)
                        .padding(start = 20.dp)
                )
                Icon(Icons.Default.MoreHoriz, contentDescription = null)
            }
            Spacer(modifier = Modifier.height(20.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            )
            {
                Icon(Icons.Default.Factory, contentDescription = null)
                Text(
                    "Favourites", modifier = Modifier
                        .weight(5f)
                        .padding(start = 20.dp)
                )
                Icon(Icons.Default.MoreHoriz, contentDescription = null)
            }

            Spacer(modifier = Modifier.height(20.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            )
            {
                Icon(Icons.Default.Factory, contentDescription = null)
                Text(
                    "Favourites", modifier = Modifier
                        .weight(5f)
                        .padding(start = 20.dp)
                )
                Icon(Icons.Default.MoreHoriz, contentDescription = null)
            }

            Spacer(modifier = Modifier.height(20.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                TextButton(onClick = {}) {
                    Text(
                        "Logout",
                        style = TextStyle(fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    )
                }
            }

        }
    }
}