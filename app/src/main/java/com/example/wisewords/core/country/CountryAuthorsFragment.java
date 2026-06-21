package com.example.wisewords.core.country;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.wisewords.R;
import com.example.wisewords.core.author.AuthorsRVAdapter;
import com.example.wisewords.entity.Country;
import com.example.wisewords.model.AuthorViewModel;


public class CountryAuthorsFragment extends Fragment {
static Country mCountry;
    private AuthorViewModel aModel;
    public CountryAuthorsFragment() {
        // Required empty public constructor
    }

    // TODO: Rename and change types and number of parameters
    public static CountryAuthorsFragment newInstance(Country country) {
        CountryAuthorsFragment fragment = new CountryAuthorsFragment();
        mCountry = country;
        Bundle args = new Bundle();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        aModel = new ViewModelProvider(requireActivity()).get(AuthorViewModel.class);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_country_authors, container, false);
        RecyclerView rv = view.findViewById(R.id.country_authors_rv);
        AuthorsRVAdapter adapter = new AuthorsRVAdapter(new AuthorsRVAdapter.AuthorDiff(), requireContext());
        rv.setAdapter(adapter);
        rv.setLayoutManager(new LinearLayoutManager(requireContext()));
        aModel.getAuthorsByCountry(mCountry.getId()).observe(requireActivity(), authors -> {
            adapter.submitList(authors);
        });
        return view;
    }
}