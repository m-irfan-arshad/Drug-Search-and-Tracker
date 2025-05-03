package com.housecall.meditrack.data.model


import com.google.gson.annotations.SerializedName

data class DrugResponse(
    @SerializedName("drugGroup")
    var drugGroup: DrugGroup?
)