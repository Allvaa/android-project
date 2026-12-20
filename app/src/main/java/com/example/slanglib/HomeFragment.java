package com.example.slanglib;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    private List<WordItem> allDummyWords = new ArrayList<>();
    private SearchResultAdapter searchResultAdapter;

    private TextInputEditText etSearchHome;
    private RecyclerView rvRecentWords, rvSearchResults;
    private TextView tvRecentTitle, btnShowMore;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        etSearchHome = view.findViewById(R.id.et_search_home);
        rvRecentWords = view.findViewById(R.id.rv_recent_words);
        rvSearchResults = view.findViewById(R.id.rv_search_results);
        tvRecentTitle = view.findViewById(R.id.tv_recent_Title);
        btnShowMore = view.findViewById(R.id.btn_show_more);

        loadDummyData();

        rvRecentWords.setLayoutManager(new LinearLayoutManager(getContext()));
        RecentWordAdapter recentAdapter = new RecentWordAdapter(allDummyWords);
        rvRecentWords.setAdapter(recentAdapter);

        rvSearchResults.setLayoutManager(new LinearLayoutManager(getContext()));
        searchResultAdapter = new SearchResultAdapter(new ArrayList<>(), item -> {
            Toast.makeText(getContext(), "Disimpan: " + item.getTerm(), Toast.LENGTH_SHORT).show();
        });
        rvSearchResults.setAdapter(searchResultAdapter);

        etSearchHome.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEARCH || actionId == EditorInfo.IME_ACTION_DONE) {
                String query = etSearchHome.getText() != null ? etSearchHome.getText().toString().trim() : "";
                if (!query.isEmpty()) {
                    performSearch(query);
                    InputMethodManager imm = (InputMethodManager) requireContext()
                            .getSystemService(Context.INPUT_METHOD_SERVICE);
                    if (imm != null) {
                        imm.hideSoftInputFromWindow(v.getWindowToken(), 0);
                    }
                }
                return true;
            }
            return false;
        });

        etSearchHome.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (s.toString().trim().isEmpty()) {
                    showRecentSection();
                }
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        btnShowMore.setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).openSavedTab();
            }
        });
    }

    private void performSearch(String query) {
        List<WordItem> results = new ArrayList<>();
        String lowerQuery = query.toLowerCase();

        for (WordItem item : allDummyWords) {
            if (item.getTerm().toLowerCase().contains(lowerQuery)) {
                results.add(item);
            }
        }

        tvRecentTitle.setVisibility(View.GONE);
        btnShowMore.setVisibility(View.GONE);
        rvRecentWords.setVisibility(View.GONE);

        rvSearchResults.setVisibility(View.VISIBLE);
        searchResultAdapter.updateData(results);

        if (results.isEmpty()) {
            Toast.makeText(getContext(), "Kata tidak ditemukan", Toast.LENGTH_SHORT).show();
        }
    }

    private void showRecentSection() {
        rvSearchResults.setVisibility(View.GONE);
        tvRecentTitle.setVisibility(View.VISIBLE);
        btnShowMore.setVisibility(View.VISIBLE);
        rvRecentWords.setVisibility(View.VISIBLE);
    }

    private void loadDummyData() {
        allDummyWords.clear();
        allDummyWords.add(new WordItem(
                "gabut",
                "Gaji buta; belakangan diartikan tidak ada kerjaan atau merasa bosan.",
                "Lagi gabut banget nih, ngapain ya?",
                "wiktionary_id",
                "adjektiva",
                "https://id.wiktionary.org/wiki/gabut",
                false
        ));
        allDummyWords.add(new WordItem(
                "gabut",
                "Indonesian slang for feeling bored because you have nothing to do.",
                "I'm so gabut right now.",
                "urbandictionary",
                null,
                "https://www.urbandictionary.com/",
                false
        ));
        allDummyWords.add(new WordItem(
                "fomo",
                "Fear of Missing Out; takut ketinggalan tren atau momen yang sedang ramai.",
                "Dia beli tiket konser itu cuma karena FOMO.",
                "urbandictionary",
                "acronym",
                "https://www.urbandictionary.com/",
                false
        ));
        allDummyWords.add(new WordItem(
                "gatekeep",
                "Menyembunyikan info atau akses terhadap sesuatu agar tidak diketahui banyak orang.",
                "Jangan di-gatekeep dong nama cafe-nya!",
                "urbandictionary",
                "verb",
                "https://www.urbandictionary.com/",
                false
        ));
        allDummyWords.add(new WordItem(
                "delulu",
                "Delusional; terlalu berkhayal atau berharap tinggi di luar realitas.",
                "Dia masih yakin mantannya bakal balik, beneran delulu.",
                "urbandictionary",
                "adjektiva",
                "https://www.urbandictionary.com/",
                false
        ));
    }
}
