package com.example.wisewords.core.age.fragments;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.example.wisewords.R;
import com.example.wisewords.entity.Age;
import com.example.wisewords.model.AgeViewModel;

import java.util.List;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link AgesFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class AgesFragment extends Fragment {

   private AgeViewModel ageViewModel;


    public AgesFragment() {
        // Required empty public constructor
    }

    public static AgesFragment newInstance() {

        return new AgesFragment();
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ageViewModel = new
                ViewModelProvider(requireActivity()).get(AgeViewModel.class);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,Bundle savedInstanceState)
    {
        View result=inflater.inflate(R.layout.fragment_ages, container, false);
        LinearLayout listContainer = result.findViewById(R.id.ages_container);
        Observer<List<Age>> agesObserver = new Observer<List<Age>>() {
            @Override
            public void onChanged(List<Age> ages) {

                for (Age age : ages) {
                    View view = inflater.inflate(R.layout.age_list_item, listContainer, false);
                    TextView ageName = view.findViewById(R.id.tv_ages_name);
                    ImageView itemImg = view.findViewById(R.id.age_img);
                    int img = 0;
                    if (age.getName().equals("Античный период")) {
                        img = R.drawable.antic_cr;
                    }
                    if (age.getName().equals("Средневековье")) {
                        img = R.drawable.castle_2;
                    }
                    if (age.getName().equals("Новое время")) {
                        img = R.drawable.compas1;
                    }
                    if (age.getName().equals("Новейшее время")) {
                        img = R.drawable.plane;
                    }
                        try {
                            @SuppressLint("UseCompatLoadingForDrawables") Drawable drawable = requireActivity().getDrawable(img);
                            itemImg.setImageDrawable(drawable);

                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        ageName.setText(age.getName());
                        final long aid = age.getId();
                        final int image = img;
                        view.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                Intent intent = new Intent(requireActivity(), AgeActivity.class);
                                intent.putExtra("id", aid);
                                intent.putExtra("img", image);
                                startActivity(intent);
                            }
                        });
                        listContainer.addView(view);
                    }

                }
            };



        ageViewModel.getAllAges().observe(requireActivity(),agesObserver);

        return result;
    }
}