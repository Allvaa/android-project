package com.example.slanglib;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.ArrayList;
import java.util.List;

public class ItemViewModel extends ViewModel {
    private final MutableLiveData<ArrayList<WordItem>> savedWords = new MutableLiveData<>(new ArrayList<>());
    public void remove(WordItem item) {
        ArrayList<WordItem> current = savedWords.getValue();
        current.remove(item);
        savedWords.setValue(current);
    }

    public void set(ArrayList<WordItem> newItems) {
        savedWords.setValue(newItems != null ? new ArrayList<>(newItems) : new ArrayList<>());
    }

    public void add(WordItem item) {
        ArrayList<WordItem> current = savedWords.getValue();
        current.add(item);
        savedWords.setValue(current);
    }

    public void add(int index, WordItem item) {
        ArrayList<WordItem> current = savedWords.getValue();
        current.add(index, item);
        savedWords.setValue(current);
    }
    public LiveData<ArrayList<WordItem>> getItems() {
        return savedWords;
    }
}
