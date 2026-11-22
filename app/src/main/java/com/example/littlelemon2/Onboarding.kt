package com.example.littlelemon2


import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.littlelemon2.R


@Composable
fun Onboarding(navController: NavHostController) {

    // Get the current Android Context
    val context= LocalContext.current

    //Initialise the shared Preferences
    val sharedPreferences= remember { context.getSharedPreferences("UserPref", Context.MODE_PRIVATE) }


    var firstName by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }


    Column(

        horizontalAlignment = Alignment.CenterHorizontally

    ) {
        // Logo
        Box(
            modifier = Modifier
                .size(100.dp)
                .fillMaxSize()
                .fillMaxHeight(0.3f),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = "Logo",
                modifier = Modifier.fillMaxHeight(0.6F)
            )
        }
        // Text

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .size(100.dp)
                .background(Color(0xFF495E57)),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = "Let's get to know you",
                color = Color.White
            )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text= "Personal Information",
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp, bottom = 16.dp)
            )
            TextField(
                // User's first name
                label = { Text("First Name") },
                onValueChange = { firstName = it },
                value = firstName,
                placeholder = { Text("Enter your first name") },
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Words,
                    keyboardType = KeyboardType.Text
                )
            )

            TextField(
                // User's last name
                label = { Text("Last Name") },
                onValueChange = { lastName = it },
                value = lastName,
                placeholder = { Text("Enter your first name") },
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Words,
                    keyboardType = KeyboardType.Text
                )
            )

            TextField(
                // User's email address
                label = { Text("E Mail") },
                onValueChange = { email = it },
                value = email,
                placeholder = { Text("Enter your e-mail address") },
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Words,
                    keyboardType = KeyboardType.Email
                )
            )
        }

        // Adding a Register Button

        Button(
            onClick = {

                if (firstName.isBlank() || lastName.isBlank() || email.isBlank()) {
                        Toast.makeText(context, "Registration unsuccessful. Please enter all data.",
                            Toast.LENGTH_SHORT).show()
                    } else {
                        sharedPreferences.edit()
                            .putString("FIRST NAME", firstName)
                            .putString("LAST NAME", lastName)
                            .putString("E MAIL", email)
                            .apply() {
                                Toast.makeText(context, "Registration Successful.",
                                    Toast.LENGTH_SHORT).show()
                            }
                    // Navigate to Home screen

                    navController.navigate("Home")

                    }
            },
            modifier = Modifier.fillMaxWidth().padding(top= 32.dp, bottom= 16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFF4CE14),
                contentColor = Color.Black
            ),
            shape = RoundedCornerShape(16.dp),
            border = BorderStroke(1.dp, color = Color.Black)


        ) {
            Text(
                text = "Register",
                fontWeight = FontWeight.Bold
                )

        }
    }

}




@Preview(showBackground= true)
@Composable
fun OnboardingPreview() {
        Onboarding(rememberNavController())
}