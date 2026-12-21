package com.example.slanglib.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class DefineResponse {
    @SerializedName("term")
    public String term;

    @SerializedName("results")
    public List<DefinitionItem> results;
}