package com.example.wisewords.core.author;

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
import com.example.wisewords.model.AuthorViewModel;
import com.example.wisewords.model.CollectionViewModel;
import com.example.wisewords.model.QuoteViewModel;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link AuthorQuotesFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class AuthorQuotesFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    QuoteViewModel qModel;
    private AuthorViewModel aModel;
    private CollectionViewModel cModel;
    Context context;

    // TODO: Rename and change types of parameters
    private long aId;


    public AuthorQuotesFragment() {

    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     *
     * @return A new instance of fragment AuthorQuotesFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static AuthorQuotesFragment newInstance(long param1) {
        AuthorQuotesFragment fragment = new AuthorQuotesFragment();
        Bundle args = new Bundle();
        args.putLong(ARG_PARAM1, param1);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            aId = getArguments().getLong(ARG_PARAM1);
            context = requireContext();
            aModel = new ViewModelProvider(requireActivity()).get(AuthorViewModel.class);
            cModel = new ViewModelProvider(requireActivity()).get(CollectionViewModel.class);
            qModel = new ViewModelProvider(requireActivity()).get(QuoteViewModel.class);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View result = inflater.inflate(R.layout.fragment_author_quotes, container, false);
        AuthorQuotesRvAdapter q_adapter = new AuthorQuotesRvAdapter(new AuthorQuotesRvAdapter.QuoteDiff());
        RecyclerView quotesRV = result.findViewById(R.id.auth_quotes_rv);
        quotesRV.setAdapter(q_adapter);
        quotesRV.setLayoutManager(new LinearLayoutManager(context));
        aModel.getAuthorQuotes(aId).observe(requireActivity(), quotes ->{
            q_adapter.submitList(quotes);
        });
        return result;
    }
}