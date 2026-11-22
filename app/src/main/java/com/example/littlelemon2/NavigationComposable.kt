package com.example.littlelemon2

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

@Composable
fun Navigation(navController: NavHostController) {

    // Check sharedPreferences once to determine the start destination
    val context= LocalContext.current

    val startDestination= remember {


        val sharedPreferences= context.getSharedPreferences("Little Lemon", Context.MODE_PRIVATE)
        val isUserDataStored= !sharedPreferences.getString("first name", "").isNullOrEmpty()

        if(isUserDataStored) {
            Home.route
        } else {
            Onboarding.route
        }
    }

    // Check if users data is store, like firstName, lasName, email

    NavHost(
        navController= navController,
        startDestination = startDestination
    ) {
        composable(Onboarding.route) {
            Onboarding()
        }

        composable(Home.route) {
            Home(navController= navController)
        }

        composable(Profile.route) {
            Profile(navController= navController)
        }

    }
    }



