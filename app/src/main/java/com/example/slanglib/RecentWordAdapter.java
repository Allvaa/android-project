package com.example.slanglib;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class RecentWordAdapter extends RecyclerView.Adapter<RecentWordAdapter.ViewHolder> {
    private List<WordItem> wordList;

    public RecentWordAdapter(List<WordItem> wordList) {
        this.wordList = wordList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_slangword_card, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        WordItem item = wordList.get(position);
        holder.tvWord.setText(item.getTerm());
        holder.tvCategory.setText(item.getSource());
        holder.tvMeaning.setText(item.getDefinition());
        holder.btnAction.setVisibility(View.GONE);
    }

    @Override
    public int getItemCount() {

        return Math.min(wordList.size(), 3);
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvWord, tvCategory, tvMeaning;
        ImageButton btnAction;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvWord = itemView.findViewById(R.id.tv_word);
            tvCategory = itemView.findViewById(R.id.tv_source);
            tvMeaning = itemView.findViewById(R.id.tv_meaning);
            btnAction = itemView.findViewById(R.id.btn_action);
        }
    }
}

