package com.example.ecommerceapp.ui.feature.network.models.response.error

import com.google.gson.JsonElement

data class CustomResponseError(
    val statusMsg: String? = null,
    val message: String? = null,
    val errors: JsonElement? = null
) {

    fun validationMessage(): String? {
        val element: JsonElement = errors ?: return null
        val first: JsonElement = when {
            element.isJsonArray -> element.asJsonArray.firstOrNull() ?: return null
            element.isJsonObject -> element
            else -> return null
        }
        if (!first.isJsonObject) return null
        val msg = first.asJsonObject.get("msg") ?: return null
        return if (msg.isJsonPrimitive) msg.asString else null
    }

    fun userMessage(): String {
        return validationMessage()
            ?: message?.takeIf { it.isNotBlank() && !it.equals("fail", ignoreCase = true) }
            ?: "Something went wrong"
    }
}
