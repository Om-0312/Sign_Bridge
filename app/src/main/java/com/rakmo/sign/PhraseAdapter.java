package com.rakmo.sign;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class PhraseAdapter
        extends RecyclerView.Adapter<PhraseAdapter.PhraseViewHolder> {

    public interface OnPhraseClickListener {
        void onClick(String phrase);
    }

    private final List<String> phrases;
    private final OnPhraseClickListener listener;

    public PhraseAdapter(List<String> phrases, OnPhraseClickListener listener) {
        this.phrases = phrases;
        this.listener = listener;
    }

    @NonNull
    @Override
    public PhraseViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType
    ) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_phrase_card, parent, false);
        return new PhraseViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull PhraseViewHolder holder, int position
    ) {
        String phrase = phrases.get(position);
        holder.phraseText.setText(phrase);
        holder.itemView.setOnClickListener(v -> listener.onClick(phrase));
    }

    @Override
    public int getItemCount() {
        return phrases.size();
    }

    static class PhraseViewHolder extends RecyclerView.ViewHolder {
        TextView phraseText;

        PhraseViewHolder(@NonNull View itemView) {
            super(itemView);
            phraseText = itemView.findViewById(R.id.phraseText);
        }
    }
}