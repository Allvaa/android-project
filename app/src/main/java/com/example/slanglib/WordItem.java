package com.example.slanglib;

public class WordItem {
    public WordItem(String term, String definition, String example, String source, String part_of_speech, String source_url, boolean flagged) {
        this.term = term;
        this.definition = definition;
        this.example = example;
        this.source = source;
        this.part_of_speech = part_of_speech;
        this.source_url = source_url;
        this.flagged = flagged;
    }

    private String term;
    private String definition;
    private String example;
    private String source;
    private String part_of_speech;
    private String source_url;
    private boolean flagged;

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

    public String getPart_of_speech() {
        return part_of_speech;
    }

    public void setPart_of_speech(String part_of_speech) {
        this.part_of_speech = part_of_speech;
    }

    public String getSource_url() {
        return source_url;
    }

    public void setSource_url(String source_url) {
        this.source_url = source_url;
    }

    public boolean isFlagged() {
        return flagged;
    }

    public void setFlagged(boolean flagged) {
        this.flagged = flagged;
    }

}
