package com.example.slanglib;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.PopupMenu;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.snackbar.Snackbar;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class SavedFragment extends Fragment {
    private List<WordItem> dummySavedWords = new ArrayList<>();
    private SavedWordAdapter adapter;
    private RecyclerView rvSavedWords;
    private LinearLayout layoutEmptyState;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_saved, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        rvSavedWords = view.findViewById(R.id.rv_saved_words);
        layoutEmptyState = view.findViewById(R.id.layout_empty_state);
        ImageButton btnSort = view.findViewById(R.id.btn_sort);

        //pakai data dummy sementara
        loadDummySavedData();

        rvSavedWords.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new SavedWordAdapter(dummySavedWords, (item, position) -> {
            //func delete sementara. tar diganti query delete aja.
            dummySavedWords.remove(position);
            adapter.notifyItemRemoved(position);
            checkEmptyState();

            Snackbar.make(view, "\"" + item.getTerm() + "\" dihapus", Snackbar.LENGTH_LONG)
                    .setAction("UNDO", v -> {
                        dummySavedWords.add(position, item);
                        adapter.notifyItemInserted(position);
                        checkEmptyState();
                    })
                    .show();
        });
        rvSavedWords.setAdapter(adapter);

        //sorting
        btnSort.setOnClickListener(v -> showSortMenu(v));

        checkEmptyState();
    }

    private void showSortMenu(View anchor) {
        PopupMenu popup = new PopupMenu(requireContext(), anchor);
        popup.getMenu().add(0, 1, 0, "Urutkan A - Z");
        popup.getMenu().add(0, 2, 1, "Urutkan Z - A");

        popup.setOnMenuItemClickListener(menuItem -> {
            if (menuItem.getItemId() == 1) {
                Collections.sort(dummySavedWords,
                        (a, b) -> a.getTerm().compareToIgnoreCase(b.getTerm()));
                adapter.notifyDataSetChanged();
                return true;
            } else if (menuItem.getItemId() == 2) {
                Collections.sort(dummySavedWords,
                        (a, b) -> b.getTerm().compareToIgnoreCase(a.getTerm()));
                adapter.notifyDataSetChanged();
                return true;
            }
            return false;
        });

        popup.show();
    }

    private void checkEmptyState() {
        if (dummySavedWords.isEmpty()) {
            rvSavedWords.setVisibility(View.GONE);
            layoutEmptyState.setVisibility(View.VISIBLE);
        } else {
            rvSavedWords.setVisibility(View.VISIBLE);
            layoutEmptyState.setVisibility(View.GONE);
        }
    }

    private void loadDummySavedData() {
        dummySavedWords.clear();
        dummySavedWords.add(new WordItem(
                "gabut",
                "Gaji buta; belakangan diartikan tidak ada kerjaan atau merasa bosan.",
                "Lagi gabut banget nih, ngapain ya?",
                "wiktionary_id",
                "adjektiva",
                "https://id.wiktionary.org/wiki/gabut",
                false
        ));
        dummySavedWords.add(new WordItem(
                "fomo",
                "Fear of Missing Out; takut ketinggalan tren atau momen yang sedang ramai.",
                "Dia beli tiket konser itu cuma karena FOMO.",
                "urbandictionary",
                "acronym",
                "https://www.urbandictionary.com/",
                false
        ));
        dummySavedWords.add(new WordItem(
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