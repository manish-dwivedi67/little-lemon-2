package com.example.littlelemon2

import android.content.Context
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.modifier.modifierLocalProvider
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable

fun Profile(navController: NavController) {

    val context= LocalContext.current

    // Retrive the data from shared preferences

    val sharedPreferences = remember {
        context.getSharedPreferences("UserPref", Context.MODE_PRIVATE)
    }

    // retrive the saved data
    val firstName= remember { sharedPreferences.getString("First Name", "") ?: "" }
    val lastName= remember { sharedPreferences.getString("Last Name", "") ?: "" }
    val email= remember { sharedPreferences.getString("E Mail", "") ?: "" }



    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top

    ) {
        Image(
            painter = painterResource(R.drawable.logo),
            contentDescription = "Logo",
            modifier= Modifier.fillMaxHeight(0.6f)

        )

        Text(
            text = "Profile Information",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Left
        )

        // Display user's First Name

        Column(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center

        ) {
            TextField(
                value = firstName,
                onValueChange = {},
                readOnly = true,
                modifier = Modifier.fillMaxWidth()
            )

            // Display user's Last Name

            TextField(
                value = lastName,
                onValueChange = {},
                readOnly = true,
                modifier = Modifier.fillMaxWidth()
            )

            // Display user's Email

            TextField(
                value = email,
                onValueChange = {},
                readOnly = true,
                modifier = Modifier.fillMaxWidth()
            )

        }

        // Logout Button

        Button(
            onClick = {
                // Clear the saved data
                sharedPreferences.edit()
                    .clear()
                    .apply()
                // Navigate to onboarding screen
                navController.navigate("Onboarding")
            },
            modifier = Modifier.fillMaxWidth().padding(top=32.dp, bottom = 16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFF4CE14),
                contentColor = Color.Black),
            shape = RoundedCornerShape(16.dp)

        ) {
            Text(
                text= "Log Out",
                fontSize = 16.sp,
                color = Color.Black
            )
        }

        }



}



@Preview(showBackground = true)
@Composable
fun ProfilePreview() {

}