package com.example.wisewords.core.author;

import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;

import com.example.wisewords.entity.Author;

public class AuthorQuotesAdapter extends ListAdapter<Author,AuthorQuotesViewHolder> {
    protected AuthorQuotesAdapter(@NonNull DiffUtil.ItemCallback<Author> diffCallback) {
        super(diffCallback);
    }


    @NonNull
    @Override
    public AuthorQuotesViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return null;
    }


    @Override
    public void onBindViewHolder(@NonNull AuthorQuotesViewHolder holder, int position) {

    }
}
