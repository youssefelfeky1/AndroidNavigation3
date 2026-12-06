package com.elfeky.androidnavigation3.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun LoginScreen(
    loginViewModel: LoginViewModel= viewModel(),
    sharedAuthViewModel: SharedAuthViewModel= viewModel(),
    onLogin:()-> Unit,
    onRegister:()-> Unit,
    modifier: Modifier = Modifier
) {

    val localCounter by loginViewModel.counter.collectAsStateWithLifecycle()
    val sharedCounter by sharedAuthViewModel.counter.collectAsStateWithLifecycle()
    Column(
        modifier = modifier
        .fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(32.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(onClick = {
            sharedAuthViewModel.bump()
        }){
            Text("Shared Counter: $sharedCounter")
        }
        Button(onClick = {
            loginViewModel.bump()
        }){
            Text("Local Counter: $localCounter")
        }
        Button(onClick = {
           onLogin()
        }){
            Text("Login")
        }
        Button(onClick = {
            onRegister()
        }){
            Text("Register")
        }
        
    }

}