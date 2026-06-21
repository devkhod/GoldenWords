package com.example.wisewords.core.country;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.wisewords.entity.Country;

public class CountryPagerAdapter extends FragmentStateAdapter {
    Country country;

    public CountryPagerAdapter(@NonNull FragmentActivity fragmentActivity, Country currentCountry) {
        super(fragmentActivity);
        this.country = currentCountry;

    }


    @NonNull
    @Override
    public Fragment createFragment(int position) {
        Fragment fragment = null;
        switch(position){
            case 0:
                fragment = CountryDescFragment.newInstance(country);
                break;
            case 1:
                fragment = CountryAuthorsFragment.newInstance(country);
        }
        return fragment;
    }

    /**
     * Returns the total number of items in the data set held by the adapter.
     *
     * @return The total number of items in this adapter.
     */
    @Override
    public int getItemCount() {
        return 2;
    }
}
