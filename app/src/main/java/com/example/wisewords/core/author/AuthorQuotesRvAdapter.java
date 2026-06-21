package com.example.wisewords.core.author;

import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;

import com.example.wisewords.entity.Quote;

public class AuthorQuotesRvAdapter extends ListAdapter<Quote, AuthorQuotesViewHolder> {
    protected AuthorQuotesRvAdapter(@NonNull DiffUtil.ItemCallback<Quote> diffCallback) {
        super(diffCallback);
    }

    @NonNull
    @Override
    public AuthorQuotesViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        AuthorQuotesViewHolder holder = AuthorQuotesViewHolder.create(parent);

        return holder;
    }


    @Override
    public void onBindViewHolder(@NonNull AuthorQuotesViewHolder holder, int position) {
        Quote q = getItem(position);
        holder.bind(q);
    }

    public static class QuoteDiff extends DiffUtil.ItemCallback<Quote> {

        @Override
        public boolean areItemsTheSame(@NonNull Quote oldItem, @NonNull Quote newItem) {
            return oldItem == newItem;
        }

        @Override
        public boolean areContentsTheSame(@NonNull Quote oldItem, @NonNull Quote newItem) {
            return oldItem.getText().equals(newItem.getText());
        }
    }
}
