package com.example.wisewords.core.search;


import android.annotation.SuppressLint;
import android.content.Context;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.BackgroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.wisewords.R;
import com.example.wisewords.core.author.AuthorViewHolder;
import com.example.wisewords.core.quote.QuoteViewHolder;
import com.example.wisewords.entity.Author;
import com.example.wisewords.entity.Quote;

import java.util.List;

public class SearchRVAdapter  extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private final List<SearchItem> items;
    Context context;
    @SuppressLint("StaticFieldLeak")
    static Context c;
    String query;


    public SearchRVAdapter(List<SearchItem> items, Context context, String string) {
        this.items = items;
        this.context = context;
        this.query = string;
        c = context;
    }

    @Override
    public int getItemViewType(int position) {
        return items.get(position).getType();
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        RecyclerView.ViewHolder holder = null;
        System.out.println("SEARCH -> item type: " + viewType);
        if (viewType == 2) {
            // Автор
            View view = inflater.inflate(R.layout.author_item, parent, false);
            holder = new AuthorViewHolder(view,context);
        }else
        if (viewType == 4) {
            // Цитата
            View view = inflater.inflate(R.layout.quote_item, parent, false);
            holder = new QuoteViewHolder(view, parent.getContext());
        }



        assert holder != null;
        return holder;
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        SearchItem item = items.get(position);
        if (holder instanceof AuthorViewHolder) {
            ((AuthorViewHolder) holder).bind((Author) item, query);
        } else if (holder instanceof QuoteViewHolder) {
            ((QuoteViewHolder) holder).bind((Quote) item, query);
        }
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public static SpannableString highlightSubstring(String text, String query) {
        SpannableString spannable = new SpannableString(text);
        if (query == null || query.isEmpty()) return spannable;

        int startIndex = text.toLowerCase().indexOf(query.toLowerCase());
        while (startIndex >= 0) {
            int endIndex = startIndex + query.length();
            spannable.setSpan(new BackgroundColorSpan(c.getResources().getColor(com.google.android.material.R.color.highlighted_text_material_dark,c.getTheme())), startIndex, endIndex, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
            startIndex = text.toLowerCase().indexOf(query.toLowerCase(), endIndex);
        }

        return spannable;
    }


//    // ViewHolder для стран
//    static class CountryViewHolder extends RecyclerView.ViewHolder {
//        private final TextView text;
//
//        public CountryViewHolder(@NonNull View itemView) {
//            super(itemView);
//            text = itemView.findViewById(android.R.id.text1);
//        }
//
//        public void bind(Country country) {
//            text.setText(String.format("Country: %s", country.getName()));
//        }
//    }


}
