package com.binarybardbd.snakesofbangladesh.allfragments;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatButton;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.airbnb.lottie.LottieAnimationView;
// ❌ REMOVE THESE - No longer needed for offline
// import com.android.volley.Request;
// import com.android.volley.RequestQueue;
// import com.android.volley.Response;
// import com.android.volley.VolleyError;
// import com.android.volley.toolbox.JsonArrayRequest;
// import com.android.volley.toolbox.Volley;
import com.binarybardbd.snakesofbangladesh.R;
import com.bumptech.glide.Glide;
import com.google.android.material.bottomsheet.BottomSheetDialog;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

// ✅ ADD THIS - For reading files from assets
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;

public class BooksFragment extends Fragment {
    LinearLayout loadinglottie;
    RecyclerView recyclerView;
    LottieAnimationView lottieAnimationView;
    ArrayList<HashMap<String, String>> arrayList = new ArrayList<>();

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_books, container, false);

        recyclerView = view.findViewById(R.id.recyclerView);
        lottieAnimationView = view.findViewById(R.id.lottieAnimationView);
        loadinglottie = view.findViewById(R.id.loadinglottie);

        // Set up RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        myAdapter adapter = new myAdapter(getContext(), arrayList);
        recyclerView.setAdapter(adapter);

        loadinglottie.setVisibility(View.VISIBLE);

        // ❌ REMOVE THIS OLD CODE - No more Volley/URL
        /*
        String url = "https://files.binarybardbd.com/Snakesbd/json/books.json";
        JsonArrayRequest arrayRequest = new JsonArrayRequest(Request.Method.GET, url, null,
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray jsonArray) {
                        // ... old code
                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                // ... old code
            }
        });

        RequestQueue queue = Volley.newRequestQueue(getContext());
        queue.add(arrayRequest);
        */

        // ✅ ADD THIS NEW CODE - Load from assets
        loadBooksFromAssets();

        return view;
    }

    // ✅ ADD THIS NEW METHOD - Loads JSON from assets folder
    private void loadBooksFromAssets() {
        try {
            // Read JSON file from assets/json/books.json
            String jsonString = loadJSONFromAsset("json/books.json");

            if (jsonString != null) {
                JSONArray jsonArray = new JSONArray(jsonString);

                for (int x = 0; x < jsonArray.length(); x++) {
                    JSONObject jsnarray = jsonArray.getJSONObject(x);

                    Log.d("Sresponse", jsnarray.toString());

                    String bookname = jsnarray.getString("bookname");
                    String bookauthor = jsnarray.getString("bookauthor");
                    String bookimg = jsnarray.getString("bookimg");
                    String bookurl = jsnarray.getString("bookurl");
                    String note = jsnarray.getString("note");

                    HashMap<String, String> hashMap = new HashMap<>();
                    hashMap.put("bookname", bookname);
                    hashMap.put("bookauthor", bookauthor);
                    hashMap.put("bookimg", bookimg);
                    hashMap.put("bookurl", bookurl);
                    hashMap.put("note", note);

                    arrayList.add(hashMap);
                }

                // Update UI on main thread
                if (getActivity() != null) {
                    getActivity().runOnUiThread(() -> {
                        loadinglottie.setVisibility(View.GONE);

                        myAdapter adapter = new myAdapter(getContext(), arrayList);
                        recyclerView.setAdapter(adapter);
                    });
                }
            }

        } catch (JSONException e) {
            Log.e("JSON Error", e.toString());
            handleError();
        }
    }

    // ✅ ADD THIS NEW METHOD - Helper to read JSON from assets
    private String loadJSONFromAsset(String fileName) {
        String json = null;
        try {
            InputStream is = getContext().getAssets().open(fileName);
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();
            json = new String(buffer, "UTF-8");
        } catch (IOException ex) {
            Log.e("Asset Error", "Error reading " + fileName, ex);
            return null;
        }
        return json;
    }

    // ✅ ADD THIS NEW METHOD - Handle errors
    private void handleError() {
        if (getActivity() != null) {
            getActivity().runOnUiThread(() -> {
                loadinglottie.setVisibility(View.GONE);
                lottieAnimationView.setVisibility(View.VISIBLE);
                recyclerView.setVisibility(View.GONE);
                Toast.makeText(getContext(), "Error loading books", Toast.LENGTH_SHORT).show();
            });
        }
    }

    // ================ adapter =================
    //=============== Adapter Class created for recyclerview STARTS here================================
    private class myAdapter extends RecyclerView.Adapter<myAdapter.myViewholder>{
        private Context context;
        private ArrayList<HashMap<String, String>> arrayList;
        public myAdapter(Context context, ArrayList<HashMap<String, String>> arrayList) {
            this.context = context;
            this.arrayList = arrayList;
        }

        private class myViewholder extends RecyclerView.ViewHolder{
            //item view er variable nibo eikhane
            TextView bookname, bookauthor;
            ImageView bookimg;
            AppCompatButton getbookbtn;
            CardView snakecardbg;

            public myViewholder(@NonNull View itemView) {
                super(itemView);

                bookname = itemView.findViewById(R.id.bookname);
                bookauthor = itemView.findViewById(R.id.bookauthor);
                bookimg = itemView.findViewById(R.id.bookimg);
                getbookbtn = itemView.findViewById(R.id.getbookbtn);
                snakecardbg = itemView.findViewById(R.id.snakecardbg);

            }
        }

        @NonNull
        @Override
        public myViewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            //item view nibo eikhane,, item view er layout inflate korbo
            LayoutInflater inflater = getLayoutInflater();
            View myView = inflater.inflate(R.layout.bookitems,parent,false);
            return new myViewholder(myView);
        }

        @Override
        public void onBindViewHolder(@NonNull myViewholder holder, int position) {
            //hashmap theke ene item view e data set korbo,,
            HashMap<String, String> hashMap = arrayList.get(position);
            String bookname = hashMap.get("bookname");
            String bookauthor = hashMap.get("bookauthor");
            String sbookimg = hashMap.get("bookimg");
            String bookurl = hashMap.get("bookurl");
            String note = hashMap.get("note");

            // Load profile image using Glide
            Glide.with(context)
                    .load(sbookimg)
                    .fitCenter()
                    .placeholder(R.drawable.loadingimg)
                    .into(holder.bookimg);


            boolean isDarkMode = (getContext().getResources().getConfiguration().uiMode
                    & Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES;

            holder.bookname.setText(bookname);
            holder.bookauthor.setText(bookauthor);


            holder.getbookbtn.setOnClickListener(v -> {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(bookurl));
                startActivity(intent);
            });


            holder.snakecardbg.setOnClickListener(V -> {
                BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(getContext());
                View view1 = LayoutInflater.from(getContext()).inflate(R.layout.bookbottomsheet, null);
                bottomSheetDialog.setContentView(view1);
                bottomSheetDialog.show();

                TextView bbookname = view1.findViewById(R.id.bbookname);
                TextView bbookauthor = view1.findViewById(R.id.bbookauthor);
                ImageView bbookimg = view1.findViewById(R.id.bbookimg);
                TextView bnote = view1.findViewById(R.id.bnote);
                AppCompatButton bgetbookbtn = view1.findViewById(R.id.bgetbookbtn);

                // Load profile image using Glide
                Glide.with(context)
                        .load(sbookimg)
                        .fitCenter()
                        .placeholder(R.drawable.loadingimg)
                        .into(bbookimg);


                bbookname.setText(bookname);
                bbookauthor.setText(bookauthor);

                if (note.isEmpty()) {
                    bnote.setVisibility(View.GONE);
                } else {
                    bnote.setText(note);
                    bnote.setVisibility(View.VISIBLE);
                }

                bgetbookbtn.setOnClickListener(v -> {
                    Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(bookurl));
                    startActivity(intent);
                    bottomSheetDialog.dismiss();
                });

            });

            //item er animation control
            holder.itemView.startAnimation(AnimationUtils.loadAnimation(context, android.R.anim.slide_in_left));
        }
        @Override
        public int getItemCount() {
            return arrayList.size();
        }
    }
    //=============== Adapter Class for recyclerview ENDS here ================================
}