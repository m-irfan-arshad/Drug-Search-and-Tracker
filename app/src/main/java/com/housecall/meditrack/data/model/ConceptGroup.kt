package com.housecall.meditrack.data.model


import com.google.gson.annotations.SerializedName

data class ConceptGroup(
    @SerializedName("conceptProperties")
    var conceptProperties: List<ConceptProperty?>?,
    @SerializedName("tty")
    var tty: String?
)