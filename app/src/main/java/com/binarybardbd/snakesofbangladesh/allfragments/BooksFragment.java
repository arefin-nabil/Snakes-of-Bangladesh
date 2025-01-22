package com.binarybardbd.snakesofbangladesh.allfragments;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatButton;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.airbnb.lottie.LottieAnimationView;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;
import com.binarybardbd.snakesofbangladesh.R;
import com.bumptech.glide.Glide;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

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

        BooksFragment.myAdapter adapter = new BooksFragment.myAdapter(getContext(), arrayList);
        recyclerView.setAdapter(adapter);

        loadinglottie.setVisibility(View.VISIBLE);

        String url = "https://files.binarybardbd.com/Snakesbd/json/books.json";
        JsonArrayRequest arrayRequest = new JsonArrayRequest(Request.Method.GET, url, null,
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray jsonArray) {
                        try {
                            for (int x = 0; x < jsonArray.length(); x++) {

                                loadinglottie.setVisibility(View.GONE);
                                JSONObject jsnarray = jsonArray.getJSONObject(x);

                                Log.d("Sresponse", jsnarray.toString());

                                String bookname = jsnarray.getString("bookname");
                                String bookauthor = jsnarray.getString("bookauthor");
                                String bookimg = jsnarray.getString("bookimg");
                                String bookurl = jsnarray.getString("bookurl");

                                HashMap<String, String> hashMap = new HashMap<>();
                                hashMap.put("bookname", bookname);
                                hashMap.put("bookauthor", bookauthor);
                                hashMap.put("bookimg", bookimg);
                                hashMap.put("bookurl", bookurl);

                                arrayList.add(hashMap);
                            }

                            // Notify the adapter that the data set has changed
                            adapter.notifyDataSetChanged();

                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Log.e("Volley Error", error.toString());
                loadinglottie.setVisibility(View.GONE);
                lottieAnimationView.setVisibility(View.VISIBLE);
                recyclerView.setVisibility(View.GONE);
                Toast.makeText(getContext(), "Please check your internet connection and try again.", Toast.LENGTH_SHORT).show();
            }
        });

        RequestQueue queue = Volley.newRequestQueue(getContext());
        queue.add(arrayRequest);


        return view;
    }
    // ================ adapter =================
    //=============== Adapter Class created for recyclerview STARTS here================================
    private class myAdapter extends RecyclerView.Adapter<BooksFragment.myAdapter.myViewholder>{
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

            public myViewholder(@NonNull View itemView) {
                super(itemView);

                bookname = itemView.findViewById(R.id.bookname);
                bookauthor = itemView.findViewById(R.id.bookauthor);
                bookimg = itemView.findViewById(R.id.bookimg);
                getbookbtn = itemView.findViewById(R.id.getbookbtn);

            }
        }

        @NonNull
        @Override
        public BooksFragment.myAdapter.myViewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            //item view nibo eikhane,, item view er layout inflate korbo
            LayoutInflater inflater = getLayoutInflater();
            View myView = inflater.inflate(R.layout.bookitems,parent,false);
            return new BooksFragment.myAdapter.myViewholder(myView);
        }

        @Override
        public void onBindViewHolder(@NonNull BooksFragment.myAdapter.myViewholder holder, int position) {
            //hashmap theke ene item view e data set korbo,,
            HashMap<String, String> hashMap = arrayList.get(position);
            String bookname = hashMap.get("bookname");
            String bookauthor = hashMap.get("bookauthor");
            String sbookimg = hashMap.get("bookimg");
            String bookurl = hashMap.get("bookurl");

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