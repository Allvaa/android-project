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
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.slanglib.db.DatabaseHelper;
import com.google.android.material.snackbar.Snackbar;

import java.util.ArrayList;
import java.util.Collections;

public class SavedFragment extends Fragment {
    private final SavedWordAdapter.OnDeleteClickListener onDeleteClickListener = new OnDeleteListener();
    private SavedWordAdapter adapter;
    private RecyclerView rvSavedWords;
    private LinearLayout layoutEmptyState;
    private DatabaseHelper dbHelper;
    private ItemViewModel viewModel;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_saved, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        dbHelper = new DatabaseHelper(requireContext());
        rvSavedWords = view.findViewById(R.id.rv_saved_words);
        layoutEmptyState = view.findViewById(R.id.layout_empty_state);
        ImageButton btnSort = view.findViewById(R.id.btn_sort);

        rvSavedWords.setLayoutManager(new LinearLayoutManager(requireContext()));

        viewModel = new ViewModelProvider(requireActivity()).get(ItemViewModel.class);
        viewModel.getItems().observe(getViewLifecycleOwner(), items -> {
            adapter = new SavedWordAdapter(items, onDeleteClickListener);
            rvSavedWords.setAdapter(adapter);
            checkEmptyState();
        });

        btnSort.setOnClickListener(this::showSortMenu);
    }

    private void showSortMenu(View anchor) {
        PopupMenu popup = new PopupMenu(requireContext(), anchor);
        popup.getMenu().add(0, 1, 0, "Urutkan A - Z");
        popup.getMenu().add(0, 2, 1, "Urutkan Z - A");

        popup.setOnMenuItemClickListener(menuItem -> {
            if (menuItem.getItemId() == 1) {
                Collections.sort(viewModel.getItems().getValue(), (a, b) -> a.getTerm().compareToIgnoreCase(b.getTerm()));
                adapter.notifyDataSetChanged();
                return true;
            } else if (menuItem.getItemId() == 2) {
                Collections.sort(viewModel.getItems().getValue(), (a, b) -> b.getTerm().compareToIgnoreCase(a.getTerm()));
                adapter.notifyDataSetChanged();
                return true;
            }
            return false;
        });

        popup.show();
    }

    private void checkEmptyState() {
        boolean empty = viewModel.getItems().getValue().isEmpty();
        rvSavedWords.setVisibility(empty ? View.GONE : View.VISIBLE);
        layoutEmptyState.setVisibility(empty ? View.VISIBLE : View.GONE);
    }

    private class OnDeleteListener implements SavedWordAdapter.OnDeleteClickListener {
        @Override
        public void onDeleteClick(WordItem item, int position) {
            viewModel.remove(item);
            adapter.notifyItemRemoved(position);
            checkEmptyState();

            Snackbar.make(requireView(), "\"" + item.getTerm() + "\" dihapus", Snackbar.LENGTH_LONG)
                    .setAction("UNDO", v -> {
                        int restorePos = Math.min(position, viewModel.getItems().getValue().size());
                        viewModel.add(restorePos, item);
                        adapter.notifyItemInserted(restorePos);
                        checkEmptyState();
                    })
                    .addCallback(new Snackbar.Callback() {
                        @Override
                        public void onDismissed(Snackbar transientBottomBar, int event) {
                            if (event == DISMISS_EVENT_ACTION) return;
                            dbHelper.delete(item);
                        }
                    })
                    .show();
        }
    }
}