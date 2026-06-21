package com.example.wisewords.core.author;

import static android.content.Intent.FLAG_ACTIVITY_NEW_TASK;
import static androidx.core.content.ContextCompat.startActivity;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;

import com.example.wisewords.entity.Author;

public class AuthorsRVAdapter  extends ListAdapter<Author,AuthorViewHolder> {
    //private final List<Author> authors;
    private final Context context;

    public AuthorsRVAdapter(@NonNull DiffUtil.ItemCallback<Author> diffCallback, Context context){
        super(diffCallback);
        this.context = context;
    }

    @NonNull
    @Override
    public AuthorViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return AuthorViewHolder.create(parent);
    }

    /**
     * @param holder   The ViewHolder which should be updated to represent the contents of the
     *                 item at the given position in the data set.
     * @param position The position of the item within the adapter's data set.
     */
    @Override
    public void onBindViewHolder(@NonNull AuthorViewHolder holder, int position) {
        Author currAuthor = getItem(position);
        Log.d("LOGY", "----- AuthorsRVAdapter ----->> Name = " +  currAuthor.getNameShort());
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(context, AuthorActivity.class);
                intent.putExtra("name", currAuthor.getNameShort());
                intent.addFlags(FLAG_ACTIVITY_NEW_TASK);
                startActivity(context, intent, null);
            }
        });
        holder.bind(currAuthor,null);


    }



    public static class AuthorDiff extends DiffUtil.ItemCallback<Author> {

        @Override
        public boolean areItemsTheSame(@NonNull Author oldItem, @NonNull Author newItem) {
            return oldItem == newItem;
        }

        @Override
        public boolean areContentsTheSame(@NonNull Author oldItem, @NonNull Author newItem) {
            return oldItem.getNameShort().equals(newItem.getNameShort());
        }
    }


}
