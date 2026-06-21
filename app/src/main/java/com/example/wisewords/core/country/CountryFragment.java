package com.example.wisewords.core.country;


import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.example.wisewords.R;
import com.example.wisewords.entity.Country;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public class CountryFragment extends Fragment {

    private CountryViewModel mViewModel;
    private LinearLayout listContainer;
    View view;

    public CountryFragment() {
    }

    public static CountryFragment newInstance() {
        return new CountryFragment();
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mViewModel = new ViewModelProvider(requireActivity()).get(CountryViewModel.class);

    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_country, container, false);
        LayoutInflater li = getLayoutInflater();
        listContainer = view.findViewById(R.id.list_frame);

        Observer<List<Country>> cObserver = new Observer<List<Country>>() {
            @Override
            public void onChanged(List<Country> countries) {
                for(Country c:countries){
                    View v = li.inflate(R.layout.country_item,listContainer,false);
                    TextView cName = v.findViewById(R.id.tv_country_name);
                    ImageView itemImg = v.findViewById(R.id.country_item_img);
                    try(InputStream inputStream = requireActivity().getAssets().open(c.getImg())){
                        Drawable drawable = Drawable.createFromStream(inputStream, null);
                        itemImg.setImageDrawable(drawable);

                    }
                    catch (IOException e){
                        e.printStackTrace();
                    }
//                    TextView aNum = v.findViewById(R.id.num_of_authors_val);
//                    TextView qNum = v.findViewById(R.id.num_of_quotes_val);
                    cName.setText(c.getName());
//                    aNum.setText(c.getNumOfAuthors());
//                    qNum.setText(c.getNumOfQuotes());
                    final long cID = c.getId();
                    v.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            Intent intent = new Intent(requireActivity(),CountryActivity.class);
                            intent.putExtra("id", cID);
                            startActivity(intent);
                        }
                    });
                    listContainer.addView(v);
                }
            }
        };
        mViewModel.getCountries().observe(requireActivity(),cObserver);
        return view;
    }



}