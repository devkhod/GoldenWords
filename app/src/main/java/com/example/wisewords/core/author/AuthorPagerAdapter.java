package com.example.wisewords.core.author;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.wisewords.core.quote.QuotesFragment;
import com.example.wisewords.entity.Author;

public class AuthorPagerAdapter extends FragmentStateAdapter {
    Author author;

    public AuthorPagerAdapter(@NonNull FragmentActivity fragmentActivity, Author currentAuthor) {
        super(fragmentActivity);
        this.author = currentAuthor;

    }


    @NonNull
    @Override
    public Fragment createFragment(int position) {
        Fragment fragment;
        switch(position){
            case 1:
                fragment = AuthorQuotesFragment.newInstance(author.getId());
                break;
            case 0:
                fragment = BioFragment.newInstance(author.getBio());
                break;
            default:  fragment = QuotesFragment.newInstance();
                break;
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
