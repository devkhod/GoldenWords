package com.example.wisewords.core.author;

import com.example.wisewords.R;

public enum AuthorLayouts {

   BIO_LAYOUT("bio", 0, R.layout.layout_bio),
   QUOTES_LAYOUT("quotes", 1, R.layout.layout_quotes);

    private final int id;
    private final String name;
    private final int layoutId;


    AuthorLayouts(String name,int id,int layoutId) {
        this.id = id;
        this.name = name;
        this.layoutId = layoutId;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getLayoutId() {
        return layoutId;
    }
    public static AuthorLayouts getById(int id){
        AuthorLayouts layout = null;
        switch (id){
            case 0:
                layout = BIO_LAYOUT;
                break;
            case 1:
                layout = QUOTES_LAYOUT;
                break;
            default:
            break;
        }
        return layout;
    }
}
