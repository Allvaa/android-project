package com.example.slanglib.model;

import androidx.annotation.Nullable;
import com.google.gson.annotations.SerializedName;

public class DefinitionItem {
    @SerializedName("term")
    public String term;

    @SerializedName("definition")
    public String definition;

    @Nullable
    @SerializedName("example")
    public String example;

    @SerializedName("source")
    public String source;

    @Nullable
    @SerializedName("part_of_speech")
    public String partOfSpeech;

    @Nullable
    @SerializedName("source_url")
    public String sourceUrl;

    @SerializedName("flagged")
    public boolean flagged;
}