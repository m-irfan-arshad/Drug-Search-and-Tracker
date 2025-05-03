package com.housecall.meditrack.data.model


import com.google.gson.annotations.SerializedName

data class ConceptProperty(
    @SerializedName("language")
    var language: String?,
    @SerializedName("name")
    var name: String?,
    @SerializedName("psn")
    var psn: String?,
    @SerializedName("rxcui")
    var rxcui: String?,
    @SerializedName("suppress")
    var suppress: String?,
    @SerializedName("synonym")
    var synonym: String?,
    @SerializedName("tty")
    var tty: String?,
    @SerializedName("umlscui")
    var umlscui: String?
)