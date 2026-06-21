package com.example.wisewords.core.author;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.example.wisewords.R;
import com.example.wisewords.entity.Author;
import com.example.wisewords.entity.Quote;
import com.example.wisewords.model.AuthorViewModel;
import com.example.wisewords.model.CollectionViewModel;
import com.example.wisewords.util.Func;
import com.example.wisewords.util.ShareActivity;

import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class AuthorPageFragment extends Fragment {
    private int pageNumber;
    private AuthorViewModel aModel;
    private CollectionViewModel cModel;
    final String LT = "myLog";
    Observer<List<Quote>> quotesObserver;
    static Author nAuthor;

    String fileName;

    ImageButton btnShare,btnCopy,btnColl;
    Context context;
    String aBio;
    Activity activity;
    ExecutorService executorService;


    public AuthorPageFragment() {
        // aModel = new AuthorViewModel(requireActivity().getApplication());
    }

    public static AuthorPageFragment newInstance(int page, Author author) {
        nAuthor = author;

        AuthorPageFragment fragment = new AuthorPageFragment();
        Bundle args = new Bundle();
        args.putInt("layout", page);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        pageNumber = getArguments() != null ? getArguments().getInt("layout") : 0;
        aModel = new ViewModelProvider(requireActivity()).get(AuthorViewModel.class);
        cModel = new ViewModelProvider(requireActivity()).get(CollectionViewModel.class);
        context = requireContext();
        aBio = nAuthor.getBio();
        executorService = Executors.newSingleThreadExecutor();
        activity = getActivity();

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        int layout = AuthorLayouts.getById(pageNumber).getLayoutId();
        View result = inflater.inflate(layout, container, false);

        TextView textBio;


        switch (pageNumber) {
            case 0:
                textBio = result.findViewById(R.id.txt_bio);
                assert textBio != null;
                textBio.setText(aBio);
                break;
            case 1:
                LinearLayout listContainer = result.findViewById(R.id.box);
                LayoutInflater li = getLayoutInflater();
                quotesObserver = quotes -> {
                    // nQuotes = quotes;

                    for (int i = 0; i < quotes.size(); i++) {
                        Quote current = quotes.get(i);

                        View view = li.inflate(R.layout.author_quote, listContainer, false);
                        TextView qText = view.findViewById(R.id.a_quote_text);
                        qText.setText(current.getText());
                        btnCopy = view.findViewById(R.id.btn_copy);
                        btnColl = view.findViewById(R.id.btn_to_collection);

                        if(current.getInCollection() > 0){
                            btnColl.setImageResource(R.drawable.bookmark_grey_filled);
                        }

                        btnColl.setOnClickListener(view1 -> {

                            try {
                                boolean check = cModel.checkForCollection(current.getId());
                                if(!check) {

                                    System.out.println("QuoteViewHolder -> checkForCollection : " + check);
                                    Func.showInputDialog(context, current);
                                }else{
                                    Func.removeFromCollection(context,current);

                                }
                            } catch (ExecutionException | InterruptedException e) {
                                throw new RuntimeException(e);
                            }
                        });

                        fileName = "quote_" + current.getId();
                        btnShare = view.findViewById(R.id.btn_share);
                        // sq = new SharebleQuote(requireActivity(),context,current);
                        final Quote quoteToShare = current;
                        btnShare.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                Log.d(LT,"=AuthorPageFragment --- Button share clicked -> v : " + v.getTransitionName());
                                Log.d(LT,"=AuthorPageFragment --- Button share clicked -> start = Activity: " + activity.getLocalClassName());
                                Intent intent = new Intent(activity, ShareActivity.class);
                                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                                intent.putExtra("author_name", nAuthor.getNameShort());
                                intent.putExtra("image", nAuthor.getImage());
                                intent.putExtra("details", nAuthor.getYears());
                                intent.putExtra("quote", quoteToShare.getText());
                                Log.d(LT,"=AuthorPageFragment --- Button share clicked -> end = Intent: " + intent);
                                startActivity(intent);
                            }
                        } );

                        listContainer.addView(view);
                    }
                };
                aModel.getAuthorQuotes(nAuthor.getId()).observe(requireActivity(), quotesObserver);

                break;

        }


        return result;
    }


}
