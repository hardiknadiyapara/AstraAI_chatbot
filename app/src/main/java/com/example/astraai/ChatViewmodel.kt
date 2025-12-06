package com.example.astraai

import android.util.Log
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.Chat // Correct import for this library version
import kotlinx.coroutines.launch

class ChatViewmodel : ViewModel() {

    val msglist = mutableStateListOf<Messagemodel>()

    // Using the model compatible with the 0.9.0 library
    private val generativeModel = GenerativeModel(
        modelName = "gemini-2.0-flash",

        apiKey = Constance.geapikey
    )

    // Create the chat object a single time
    private val chat: Chat by lazy {
        generativeModel.startChat()
    }

    fun sendMessage(question: String) {
        // 1. Add user message to the UI list immediately
        msglist.add(Messagemodel(question, "user"))

        msglist.add(Messagemodel ("Typing....." , "model"))

        viewModelScope.launch {
            try {
                // 2. Send the message to the single chat object, which maintains history
                val response = chat.sendMessage(question)

                msglist.removeLast()


                // 3. Add the model's response to the UI list
                response.text?.let { modelResponse ->
                    msglist.add(Messagemodel(modelResponse, "model"))
                   // Log.i("gemini_res", modelResponse)



                }

            } catch (e: Exception) {
                // Handle potential errors
                val errorMessage = e.message ?: "An unknown error occurred"
                msglist.add(Messagemodel(errorMessage, "model"))
               // Log.e("gemini_res", "Error fetching response", e)
            }
        }
    }
}
