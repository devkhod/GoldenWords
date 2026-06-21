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


public class AuthorsFragment extends Fragment {
    AuthorViewModel authorModel;

    Context context;
    public AuthorsFragment() {
        // Required empty public constructor
    }

    public static AuthorsFragment newInstance() {
        AuthorsFragment fragment = new AuthorsFragment();
        Bundle args = new Bundle();

        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        context = getActivity().getApplicationContext();
        authorModel = new ViewModelProvider(requireActivity()).get(AuthorViewModel.class);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_authors, container, false);
        //RecyclerView countryRV = findViewById(R.id.quote_list);
        RecyclerView authorRV = view.findViewById(R.id.main_author_rv);
        AuthorsRVAdapter a_adapter = new AuthorsRVAdapter(new AuthorsRVAdapter.AuthorDiff(), context);
        authorRV.setAdapter(a_adapter);
        authorRV.setLayoutManager(new LinearLayoutManager(context));
        // Inflate the layout for this fragment


        authorModel.getAuthors().observe(requireActivity(), authors -> {
            a_adapter.submitList(authors);
        });
        return view;
    }
}