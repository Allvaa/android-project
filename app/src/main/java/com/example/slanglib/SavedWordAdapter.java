package com.example.slanglib;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class SavedWordAdapter extends RecyclerView.Adapter<SavedWordAdapter.ViewHolder> {
    public interface OnDeleteClickListener {
        void onDeleteClick(WordItem item, int position);
    }

    private List<WordItem> savedList;
    private OnDeleteClickListener listener;

    public SavedWordAdapter(List<WordItem> savedList, OnDeleteClickListener listener) {
        this.savedList = savedList;
        this.listener = listener;
    }

    public void updateData(List<WordItem> newList) {
        this.savedList = newList;
        notifyDataSetChanged();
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
        WordItem item = savedList.get(position);
        holder.tvWord.setText(item.getTerm());
        holder.tvSource.setText(item.getSource());
        holder.tvMeaning.setText(item.getDefinition());

        //display contoh kalimat
        if (item.getExample() != null && !item.getExample().isEmpty()) {
            holder.tvExample.setVisibility(View.VISIBLE);
            holder.tvExample.setText("\"" + item.getExample() + "\"");
        } else {
            holder.tvExample.setVisibility(View.GONE);
        }

        holder.btnAction.setVisibility(View.VISIBLE);
        holder.btnAction.setImageResource(R.drawable.deleteicon);
        holder.btnAction.setOnClickListener(v -> {
            if (listener != null) {
                int currentPos = holder.getAdapterPosition();
                if (currentPos != RecyclerView.NO_POSITION) {
                    listener.onDeleteClick(item, currentPos);
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return savedList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvWord, tvSource, tvMeaning, tvExample;
        ImageButton btnAction;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvWord = itemView.findViewById(R.id.tv_word);
            tvSource = itemView.findViewById(R.id.tv_source);
            tvMeaning = itemView.findViewById(R.id.tv_meaning);
            tvExample = itemView.findViewById(R.id.tv_example);
            btnAction = itemView.findViewById(R.id.btn_action);
        }
    }
}
