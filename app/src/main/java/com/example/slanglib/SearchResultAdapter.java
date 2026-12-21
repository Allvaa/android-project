package com.example.slanglib;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class SearchResultAdapter extends RecyclerView.Adapter<SearchResultAdapter.ViewHolder> {

    public interface OnSaveClickListener {
        void onSaveClick(WordItem item);
    }

    private List<WordItem> resultList;
    private OnSaveClickListener listener;

    public SearchResultAdapter(List<WordItem> resultList, OnSaveClickListener listener) {
        this.resultList = resultList;
        this.listener = listener;
    }

    public void updateData(List<WordItem> newList) {
        this.resultList = newList;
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
        WordItem item = resultList.get(position);
        holder.tvWord.setText(item.getTerm());
        holder.tvSource.setText(item.getSource());
        holder.tvMeaning.setText(item.getDefinition());
        holder.tvExample.setText(item.getExample());

        //display tombol saved
        holder.btnAction.setVisibility(View.VISIBLE);
        holder.btnAction.setOnClickListener(v -> {
            if (listener != null) {
                listener.onSaveClick(item);
            }
        });
    }

    @Override
    public int getItemCount() {
        return resultList.size();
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