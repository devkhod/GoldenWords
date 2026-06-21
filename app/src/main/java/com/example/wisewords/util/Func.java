package com.example.wisewords.util;

import static android.content.Intent.FLAG_ACTIVITY_NEW_TASK;
import static androidx.core.content.ContextCompat.startActivity;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;

import com.example.wisewords.R;
import com.example.wisewords.entity.MyCollection;
import com.example.wisewords.entity.Quote;
import com.example.wisewords.model.CollectionViewModel;
import com.example.wisewords.model.QuoteViewModel;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

public class Func {
    static List<String> list;
    static boolean hasError = false;
    static String userInput;
    static CollectionViewModel model;

    public static void shareQuote(View view){

    }

    public static void copyQuote(String text, String author){

    }

    public static void goToPage(Context context, Class c){
        Intent intent = new Intent(context, c);
        intent.addFlags(FLAG_ACTIVITY_NEW_TASK);
        startActivity(context,intent,null);

    }
    public static void openSearch(Context contex){

    }

    public static void showInputDialog(Context context, Quote quote) throws ExecutionException, InterruptedException {

        // Создание EditText для ввода данных
        if (context != null && !((Activity) context).isFinishing()) {
            model = new ViewModelProvider((ViewModelStoreOwner) context).get(CollectionViewModel.class);

            QuoteViewModel qModel = new ViewModelProvider((ViewModelStoreOwner) context).get(QuoteViewModel.class);
            List<MyCollection> listOfColls = new ArrayList<>();
            listOfColls = model.getCollectionList();
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            builder.setTitle("Добавить в коллекцию");
            List<String> options = new ArrayList<>();
            if (listOfColls != null) {
                for (MyCollection c : listOfColls) {
                    options.add(c.getName());
                }
            }
            final String[] selectedName = new String[1];

            View dialogView = inflateLayout(context, R.layout.add_to_coll_dialog);
            builder.setView(dialogView);
            EditText newName = dialogView.findViewById(R.id.txt_new_collection);
            Spinner spinner = dialogView.findViewById(R.id.ddColls);
            TextView txtErr = dialogView.findViewById(R.id.txt_error);
            newName.setOnKeyListener(new View.OnKeyListener() {
                @Override
                public boolean onKey(View view, int i, KeyEvent keyEvent) {
                    userInput = newName.getText().toString();
                    for (String op : options) {
                        if (op.equals(userInput)) {
                            txtErr.setVisibility(View.VISIBLE);
                            hasError = true;
                        }
                    }
                    return false;
                }
            });
            ArrayAdapter<String> adapter = new ArrayAdapter<>(context, android.R.layout.simple_spinner_item, options);
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
            spinner.setAdapter(adapter);

            // Настраиваем слушатель для изменений Spinner
            spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    // Обработка выбора
                    selectedName[0] = options.get(position);
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {
                }
            });


            final Quote current = quote;
            // Создание диалогового окна
            builder.setPositiveButton("OK", new DialogInterface.OnClickListener() {

                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            System.out.println("FUNC -> ИД цитаты = " + current.getId());
                            if (!newName.getText().toString().isEmpty()) {
                                userInput = newName.getText().toString();
                                // Получение введённых данных

                                if (!hasError) {
                                    try {
                                        long cId = model.addColl(userInput);
                                        model.addQuoteToColl(cId, current);
                                    } catch (ExecutionException | InterruptedException e) {
                                        throw new RuntimeException(e);
                                    }
                                }
                            } else {
                                String name = selectedName[0];

                                try {
                                    MyCollection mc = model.getCollByName(name);
                                    model.addQuoteToColl(mc.getId(), current);
                                    current.setInCollection(1);
                                } catch (ExecutionException e) {
                                    throw new RuntimeException(e);
                                } catch (InterruptedException e) {
                                    throw new RuntimeException(e);
                                }
                            }
                            dialog.dismiss();
                        }
                    })
                    .setNegativeButton("Отмена", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            dialog.cancel(); // Закрытие диалогового окна
                            dialog.dismiss();
                        }
                    })
                    .show(); // Показать диалоговое окно
        }
    }

    public static View inflateLayout(Context context, int layoutResId) {
        LayoutInflater inflater = LayoutInflater.from(context);
        return inflater.inflate(layoutResId, null);
    }

    public static void removeFromCollection(Context context, Quote quote) throws ExecutionException, InterruptedException {
        CollectionViewModel cModel = new ViewModelProvider((ViewModelStoreOwner) context).get(CollectionViewModel.class);
        cModel.deleteFromColl(quote);

    }

    public static boolean checkInColls(Context context, long quoteId){
        model = new ViewModelProvider((ViewModelStoreOwner)context).get(CollectionViewModel.class);
        try {
            return model.checkForCollection(quoteId);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
