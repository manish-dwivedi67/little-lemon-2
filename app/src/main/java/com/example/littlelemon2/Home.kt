package com.example.littlelemon2

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun Home(navController: NavController) {

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Image(
            painter = painterResource(R.drawable.logo),
            contentDescription = "Logo",
            modifier= Modifier
                .align(Alignment.Center)
                .height(40.dp),
            contentScale = ContentScale.Fit

        )

        Image(
            painter = painterResource(R.drawable.profile),
            contentDescription = "Profile Picture",
            modifier= Modifier
                .align(Alignment.CenterEnd)
                .height(40.dp)
                .clip(CircleShape)
                .clickable{
                    navController.navigate("Profile")
                },
            contentScale = ContentScale.Crop,


            )

        Button(
            onClick = {}
        ) {

        }

    }





}