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
import com.example.wisewords.core.author.AuthorsRVAdapter;
import com.example.wisewords.entity.Age;
import com.example.wisewords.model.AuthorViewModel;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link AgeAuthorsFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class AgeAuthorsFragment extends Fragment {
    static Age mAge;
    AuthorViewModel aModel;
    Context context;

    public AgeAuthorsFragment() {
        // Required empty public constructor
    }


    // TODO: Rename and change types and number of parameters
    public static AgeAuthorsFragment newInstance(Age age) {
        AgeAuthorsFragment fragment = new AgeAuthorsFragment();
        mAge = age;
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        context = requireContext();
        aModel = new ViewModelProvider(requireActivity()).get(AuthorViewModel.class);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_age_authors, container, false);
        RecyclerView authorRV = view.findViewById(R.id.rv_age_authors);
        AuthorsRVAdapter a_adapter = new AuthorsRVAdapter(new AuthorsRVAdapter.AuthorDiff(), context);
        authorRV.setAdapter(a_adapter);
        authorRV.setLayoutManager(new LinearLayoutManager(context));
        // Inflate the layout for this fragment


        aModel.getAuthorsByAge(mAge.getId()).observe(requireActivity(), a_adapter::submitList);
        return view;
    }
}