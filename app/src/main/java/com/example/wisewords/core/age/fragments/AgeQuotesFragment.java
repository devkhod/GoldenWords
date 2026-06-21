package com.example.wisewords.core.age.fragments;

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
import com.example.wisewords.core.quote.QuoteRVAdapter;
import com.example.wisewords.entity.Age;
import com.example.wisewords.model.QuoteViewModel;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link AgeQuotesFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class AgeQuotesFragment extends Fragment {
    private QuoteViewModel qModel;
    Context context;
    static Age mAge;


    public AgeQuotesFragment() {
        // Required empty public constructor
    }


    // TODO: Rename and change types and number of parameters
    public static AgeQuotesFragment newInstance(Age age) {
        AgeQuotesFragment fragment = new AgeQuotesFragment();
        mAge = age;
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        context = requireContext();
        qModel = new ViewModelProvider(this).get(QuoteViewModel.class);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_age_quotes, container, false);
        RecyclerView rv = view.findViewById(R.id.age_rv_quotes);
        QuoteRVAdapter qAdapter = new QuoteRVAdapter(new QuoteRVAdapter.QuoteDiff(),getContext());
        rv.setAdapter(qAdapter);
        rv.setLayoutManager(new LinearLayoutManager(getContext()));
        qModel.getAgeQuotes(mAge.getId()).observe(requireActivity(),qAdapter::submitList);
        return view;
    }
}