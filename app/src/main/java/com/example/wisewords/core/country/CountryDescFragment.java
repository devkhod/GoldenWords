package com.example.wisewords.core.country;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import com.example.wisewords.R;
import com.example.wisewords.entity.Country;

public class CountryDescFragment extends Fragment {
    static Country mCountry;
    public CountryDescFragment() {
        // Required empty public constructor
    }

    // TODO: Rename and change types and number of parameters
    public static CountryDescFragment newInstance(Country country) {
        CountryDescFragment fragment = new CountryDescFragment();
        mCountry = country;
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_country_desc, container, false);
        TextView desc = view.findViewById(R.id.country_desc);
        desc.setText(mCountry.getDescription());
        return view;
    }
}