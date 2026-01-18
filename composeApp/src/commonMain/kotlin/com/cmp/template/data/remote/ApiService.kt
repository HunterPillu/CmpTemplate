package com.cmp.template.data.remote

import com.cmp.template.data.model.User
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

class ApiService(private val httpClient: HttpClient) {
    suspend fun getUsers(): List<User> {
        return httpClient.get("https://jsonplaceholder.typicode.com/users").body()
    }
}
