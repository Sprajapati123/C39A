package com.example.c39a.model

data class UserModel(
    var id: String = "",
    var email: String = "",
    var firstName: String = "",
    var lastName: String = "",
) {

    fun toMap(): Map<String, Any?> {
        return mapOf(
            "firstName" to firstName,
            "lastName" to lastName,
            )
    }
}
