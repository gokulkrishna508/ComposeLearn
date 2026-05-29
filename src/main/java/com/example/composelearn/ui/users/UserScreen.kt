package com.example.composelearn.ui.users

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.composelearn.viewmodel.UserListViewModel

@Composable
fun UserScreen(viewModel: UserListViewModel = hiltViewModel()) {
    val users by viewModel.getUsers.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.getUserData()
    }

    if (isLoading) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            CircularProgressIndicator()
        }
    } else {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            items(users) {userData->
                userData.id?.let {
                    CardUserInfo(name = userData.userName.toString(),
                        email = userData.email.toString(),
                        id = it,
                        userName = userData.userName.toString())
                }
            }
        }
    }
}

@Composable
fun CardUserInfo(name: String, userName: String, email: String, id: Int) {
    Card(
        modifier = Modifier
            .wrapContentSize()
            .padding(5.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.padding(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = id.toString(), style = MaterialTheme.typography.titleMedium)
                Text(text = name, style = MaterialTheme.typography.titleMedium)
                Text(text = userName, style = MaterialTheme.typography.titleMedium)
            }
            Text(text = email, style = MaterialTheme.typography.titleMedium)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CardUserInfoPreview() {
    CardUserInfo(
        name = "Harish",
        userName = "harish123",
        email = "harish@gmail.com",
        id = 1
    )
}
