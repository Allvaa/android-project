package com.example.slanglib;

import androidx.annotation.Nullable;

public class WordItem {
    public WordItem(String term, String definition, String example, String source, String part_of_speech, String source_url, boolean flagged) {
        this(term, definition, example, source, part_of_speech, source_url, flagged, null);
    }
    public WordItem(String term, String definition, String example, String source, String part_of_speech, String source_url, boolean flagged, @Nullable Integer id) {
        this.term = term;
        this.definition = definition;
        this.example = example;
        this.source = source;
        this.partOfSpeech = part_of_speech;
        this.sourceUrl = source_url;
        this.flagged = flagged;
        this.id = id;
    }

    private String term;
    private String definition;
    private String example;
    private String source;
    private String partOfSpeech;
    private String sourceUrl;
    private boolean flagged;

    public Integer getId() {
        return id;
    }

    private Integer id;

    public String getTerm() {
        return term;
    }

    public void setTerm(String term) {
        this.term = term;
    }

    public String getDefinition() {
        return definition;
    }

    public void setDefinition(String definition) {
        this.definition = definition;
    }

    public String getExample() {
        return example;
    }

    public void setExample(String example) {
        this.example = example;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getPartOfSpeech() {
        return partOfSpeech;
    }

    public void setPartOfSpeech(String part_of_speech) {
        this.partOfSpeech = part_of_speech;
    }

    public String getSourceUrl() {
        return sourceUrl;
    }

    public void setSourceUrl(String source_url) {
        this.sourceUrl = source_url;
    }

    public boolean isFlagged() {
        return flagged;
    }

    public void setFlagged(boolean flagged) {
        this.flagged = flagged;
    }

}
