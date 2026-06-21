package com.example.wisewords.core.age.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import com.example.wisewords.R;
import com.example.wisewords.entity.Age;


public class AgeDescFragment extends Fragment {
    static Age mAge;

    public AgeDescFragment() {
        // Required empty public constructor
    }


    // TODO: Rename and change types and number of parameters
    public static AgeDescFragment newInstance(Age age) {
        AgeDescFragment fragment = new AgeDescFragment();
        mAge = age;
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_age_desc, container, false);
        TextView desc = view.findViewById(R.id.age_tv_desc);
        desc.setText(mAge.getDescription());
        return view;
    }
}