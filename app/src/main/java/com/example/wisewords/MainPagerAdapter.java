package com.example.wisewords;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.wisewords.core.age.fragments.AgesFragment;
import com.example.wisewords.core.author.AuthorsFragment;
import com.example.wisewords.core.country.CountryFragment;
import com.example.wisewords.core.quote.QuotesFragment;

public class MainPagerAdapter  extends FragmentStateAdapter {
    public MainPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        Fragment fragment = null;
        switch(position){
            case 3:
                fragment = AgesFragment.newInstance();
                break;
            case 2:
                fragment = CountryFragment.newInstance();
                break;
            case 1:
                fragment = AuthorsFragment.newInstance();
                break;
            case 0:
                fragment = QuotesFragment.newInstance();
                break;
           default:  fragment = QuotesFragment.newInstance();
            break;
        }

        return fragment;
    }


    @Override
    public int getItemCount() {
        return 4;
    }
}
