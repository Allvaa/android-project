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
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.slanglib.db.DatabaseHelper;
import com.example.slanglib.model.DefineResponse;
import com.example.slanglib.model.DefinitionItem;
import com.example.slanglib.repository.DefineRepository;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {
    private SearchResultAdapter searchResultAdapter;

    private TextInputEditText etSearchHome;
    private RecyclerView rvRecentWords, rvSearchResults;
    private TextView tvRecentTitle, btnShowMore;

    private DefineRepository repository;
    private DatabaseHelper dbHelper;

    public HomeFragment(DefineRepository repository, DatabaseHelper dbHelper) {
        super();
        this.repository = repository;
        this.dbHelper = dbHelper;
    }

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

        rvRecentWords.setLayoutManager(new LinearLayoutManager(requireContext()));

        ItemViewModel viewModel = new ViewModelProvider(requireActivity())
                .get(ItemViewModel.class);
        viewModel.getItems().observe(getViewLifecycleOwner(), items -> {
            rvRecentWords.setAdapter(new RecentWordAdapter(items));
        });

        rvSearchResults.setLayoutManager(new LinearLayoutManager(getContext()));
        searchResultAdapter = new SearchResultAdapter(new ArrayList<>(), item -> {
            dbHelper.save(item);
            viewModel.add(item);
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

        Toast.makeText(getContext(), "Mencari..", Toast.LENGTH_SHORT).show();

        repository.searchTerm(lowerQuery, new DefineRepository.DefinitionCallback() {
            @Override
            public void onSuccess(DefineResponse data) {
                if (data.results == null || data.results.isEmpty()) {
                    Toast.makeText(getContext(), "Tidak ada definisi untuk \"" + data.term + "\".", Toast.LENGTH_SHORT).show();
                    return;
                }

                for (DefinitionItem item : data.results) {
                    results.add(item.toWordItem());
                }

                tvRecentTitle.setVisibility(View.GONE);
                btnShowMore.setVisibility(View.GONE);
                rvRecentWords.setVisibility(View.GONE);

                rvSearchResults.setVisibility(View.VISIBLE);
                searchResultAdapter.updateData(results);
            }

            @Override
            public void onError(int httpStatus, String message) {
                Toast.makeText(getContext(), "Error (" + httpStatus + "): " + message, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void showRecentSection() {
        rvSearchResults.setVisibility(View.GONE);
        tvRecentTitle.setVisibility(View.VISIBLE);
        btnShowMore.setVisibility(View.VISIBLE);
        rvRecentWords.setVisibility(View.VISIBLE);
    }
}
