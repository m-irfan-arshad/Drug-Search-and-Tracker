package com.housecall.meditrack.data.model


import com.google.gson.annotations.SerializedName

data class DrugGroup(
    @SerializedName("conceptGroup")
    var conceptGroup: List<ConceptGroup?>?
)