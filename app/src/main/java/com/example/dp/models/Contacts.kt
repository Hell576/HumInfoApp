package com.example.dp.models

import java.io.Serializable

data class Contacts(val name : String = "",
                    val url : String = "",
                    val telephone : String = "",
                    val mail : String = "",
                    val address : String = "",
                    val schedule: String = ""
                    ) : Serializable
