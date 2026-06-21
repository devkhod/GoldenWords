package com.example.wisewords.core.quote;

import android.content.Context;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;

import com.example.wisewords.entity.Quote;
import com.example.wisewords.model.QuoteViewModel;

public class QuoteRVAdapter extends ListAdapter<Quote, QuoteViewHolder> {

    private final Context context;
    QuoteViewModel qModel;

    public QuoteRVAdapter(@NonNull DiffUtil.ItemCallback<Quote> quoteDiffCallback, Context context) {
        super(quoteDiffCallback);
        this.context = context;
        qModel = new ViewModelProvider((ViewModelStoreOwner)context).get(QuoteViewModel.class);
    }

    @NonNull
    @Override
    public QuoteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        QuoteViewHolder holder = QuoteViewHolder.create(parent,context);

        return holder;
    }


    @Override
    public void onBindViewHolder(@NonNull QuoteViewHolder holder, int position) {
        Quote currQuote = getItem(position);
        holder.bind(currQuote, null);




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
