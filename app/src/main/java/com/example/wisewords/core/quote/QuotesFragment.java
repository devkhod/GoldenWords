package com.example.wisewords.core.quote;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.wisewords.R;
import com.example.wisewords.entity.Quote;
import com.example.wisewords.model.QuoteViewModel;

import java.util.List;


public class QuotesFragment extends Fragment {
    QuoteViewModel quoteModel;
    Context context;

    public QuotesFragment() {
        // Required empty public constructor
    }


    public static QuotesFragment newInstance() {
        QuotesFragment fragment = new QuotesFragment();
        Bundle args = new Bundle();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        context = requireContext();
        quoteModel = new ViewModelProvider(requireActivity()).get(QuoteViewModel.class);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_quotes, container, false);
        QuoteRVAdapter q_adapter = new QuoteRVAdapter(new QuoteRVAdapter.QuoteDiff(), context);
        RecyclerView quotesRV = view.findViewById(R.id.main_quotes_rv);
        quotesRV.setAdapter(q_adapter);
        quotesRV.setLayoutManager(new LinearLayoutManager(context));
        List<Quote> quoteList = quoteModel.getRandQuotes();
        q_adapter.submitList(quoteList);


        return view;
    }
}