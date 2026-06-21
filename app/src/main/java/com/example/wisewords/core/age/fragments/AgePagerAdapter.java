package com.example.wisewords.core.age.fragments;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.wisewords.entity.Age;

public class AgePagerAdapter extends FragmentStateAdapter {
    private Age age;

    public AgePagerAdapter(@NonNull FragmentActivity fragmentActivity, Age age) {
        super(fragmentActivity);
        this.age = age;

    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        Fragment fragment = null;
        switch(position){
            case 0:
                fragment = AgeDescFragment.newInstance(age);
                break;
            case 1:
                fragment = AgeAuthorsFragment.newInstance(age);
                break;
            case 2:
                fragment = AgeQuotesFragment.newInstance(age);
                break;
        }
        return fragment;
    }

    @Override
    public int getItemCount() {
        return 3;
    }
}
