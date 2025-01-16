package com.binarybardbd.snakesofbangladesh.snakefragments;

import static android.content.Intent.getIntent;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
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
import androidx.appcompat.widget.SearchView;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.airbnb.lottie.LottieAnimationView;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;
import com.binarybardbd.snakesofbangladesh.R;
import com.binarybardbd.snakesofbangladesh.allfragments.AllFregmentsActivity;

import com.bumptech.glide.Glide;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class NonVenomFragment extends Fragment {
    LinearLayout loadinglottie;
    RecyclerView recyclerView;
    SearchView searchview;
    ArrayList<HashMap<String, String>> arrayList = new ArrayList<>();
    HashMap<String, String> hashMap;
    LottieAnimationView lottieAnimationView;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_non_venom, container, false);

        recyclerView = view.findViewById(R.id.recyclerView);
        lottieAnimationView = view.findViewById(R.id.lottieAnimationView);
        loadinglottie = view.findViewById(R.id.loadinglottie);
        searchview = view.findViewById(R.id.searchview);
        searchview.clearFocus();

        searchview.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                // Optional: Handle the query submission
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                // Filter the RecyclerView data based on the text input in the SearchView

                NonVenomFragment.myAdapter adapter = (NonVenomFragment.myAdapter) recyclerView.getAdapter();
                adapter.filter(newText);// Call filter method of the adapter
                return false;
            }
        });


        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(new NonVenomFragment.myAdapter(getContext(), arrayList));

        loadinglottie.setVisibility(View.VISIBLE);
        searchview.setVisibility(View.GONE);


        String url = "https://files.binarybardbd.com/Snakesbd/json/nonvenom.json";
        JsonArrayRequest arrayRequest = new JsonArrayRequest(Request.Method.GET, url, null,
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray jsonArray) {
                        try {
                            for (int x = 0; x < jsonArray.length(); x++) {

                                loadinglottie.setVisibility(View.GONE);
                                searchview.setVisibility(View.VISIBLE);

                                JSONObject jsnarray = jsonArray.getJSONObject(x);

                                Log.d("Sresponse", jsnarray.toString());

                                String snakebangname = jsnarray.getString("snakebangname");
                                String snakeengname = jsnarray.getString("snakeengname");
                                String snakesciname = jsnarray.getString("snakesciname");
                                String identity = jsnarray.getString("identity");
                                String detail = jsnarray.getString("detail");
                                String ending = jsnarray.getString("ending");
                                String image1 = jsnarray.getString("image1");
                                String image2 = jsnarray.getString("image2");
                                String image3 = jsnarray.getString("image3");

                                hashMap = new HashMap<>();
                                hashMap.put("snakebangname", snakebangname);
                                hashMap.put("snakeengname", snakeengname);
                                hashMap.put("snakesciname", snakesciname);
                                hashMap.put("identity", identity);
                                hashMap.put("detail", detail);
                                hashMap.put("ending", ending);
                                hashMap.put("image1", image1);
                                hashMap.put("image2", image2);
                                hashMap.put("image3", image3);
                                arrayList.add(hashMap);

                                NonVenomFragment.myAdapter adapter = new NonVenomFragment.myAdapter(getContext(), arrayList);
                                recyclerView.setAdapter(adapter);
                                recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

                            }

                        } catch (JSONException e) {
                            throw new RuntimeException(e);
                        }
                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Log.e("Volley Error", error.toString());
                loadinglottie.setVisibility(View.GONE);
                lottieAnimationView.setVisibility(View.VISIBLE);
                recyclerView.setVisibility(View.GONE);
                searchview.setVisibility(View.GONE);
                Toast.makeText(getContext(), "Please check your internet connection and try again.", Toast.LENGTH_SHORT).show();
            }
        });

        RequestQueue queue = Volley.newRequestQueue(getContext());
        queue.add(arrayRequest);

        return view;
    }

    private class myAdapter extends RecyclerView.Adapter<myAdapter.myViewholder> {
        private Context context;
        private List<HashMap<String, String>> originalList;
        private List<HashMap<String, String>> filteredList;

        public myAdapter(Context context, List<HashMap<String, String>> arrayList) {
            this.context = context;
            this.originalList = new ArrayList<>(arrayList); // Store the original list
            this.filteredList = new ArrayList<>(arrayList); // Copy the data for filtering
        }


        private class myViewholder extends RecyclerView.ViewHolder {
            TextView snakebangname, snakeengname, snakesciname;
            CardView snakecardbg;
            ImageView snakeimg;

            public myViewholder(@NonNull View itemView) {
                super(itemView);
                snakebangname = itemView.findViewById(R.id.snakebangname);
                snakeengname = itemView.findViewById(R.id.snakeengname);
                snakesciname = itemView.findViewById(R.id.snakesciname);
                snakecardbg = itemView.findViewById(R.id.snakecardbg);
                snakeimg = itemView.findViewById(R.id.snakeimg);
            }
        }

        @NonNull
        @Override
        public myViewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            LayoutInflater inflater = LayoutInflater.from(parent.getContext());
            View myView = inflater.inflate(R.layout.snakeitems, parent, false);
            return new myViewholder(myView);
        }

        @Override
        public void onBindViewHolder(@NonNull myViewholder holder, int position) {
            HashMap<String, String> hashMap = filteredList.get(position);
            String snakebangname = hashMap.get("snakebangname");
            String snakeengname = hashMap.get("snakeengname");
            String snakesciname = hashMap.get("snakesciname");
            String identity = hashMap.get("identity");
            String detail = hashMap.get("detail");
            String ending = hashMap.get("ending");
            String image1 = hashMap.get("image1");
            String image2 = hashMap.get("image2");
            String image3 = hashMap.get("image3");

            // Load profile image using Glide
            Glide.with(context)
                    .load(image1)
                    .fitCenter()
                    .circleCrop()
                    .placeholder(R.drawable.loadingimg)
                    .into(holder.snakeimg);

            holder.snakecardbg.setCardBackgroundColor(Color.parseColor("#bafabf"));
            holder.snakebangname.setText(snakebangname);
            holder.snakeengname.setText(snakeengname);
            holder.snakesciname.setText(snakesciname);

            holder.snakecardbg.setOnClickListener(v -> {
                Intent intent = new Intent(context, AllFregmentsActivity.class);
                intent.putExtra("load_fragment", "NonVenomFragment");
                intent.putExtra("snakebangname", snakebangname);
                intent.putExtra("snakeengname", snakeengname);
                intent.putExtra("snakesciname", snakesciname);
                intent.putExtra("identity", identity);
                intent.putExtra("detail", detail);
                intent.putExtra("ending", ending);
                intent.putExtra("image1", image1);
                intent.putExtra("image2", image2);
                intent.putExtra("image3", image3);

                context.startActivity(intent);

                getActivity().overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
            });

            // item animation
            holder.itemView.startAnimation(AnimationUtils.loadAnimation(context, android.R.anim.slide_in_left));
        }

        @Override
        public int getItemCount() {
            return filteredList.size();
        }


        // Filter method for SearchView
        public void filter(String query) {
            filteredList.clear(); // Clear the filtered list before adding new results

            if (query.isEmpty()) {
                // If query is empty, show all items
                filteredList.addAll(originalList);
            } else {
                // Loop through the original list and filter based on name or location
                for (HashMap<String, String> item : originalList) {
                    String snakebangname = item.get("snakebangname");
                    String snakeengname = item.get("snakeengname");
                    String snakesciname = item.get("snakesciname");

                    // Case-insensitive check for name and location
                    if ((snakebangname != null && snakebangname.toLowerCase().contains(query.toLowerCase())) ||
                            (snakeengname != null && snakeengname.toLowerCase().contains(query.toLowerCase())) ||
                            (snakesciname != null && snakesciname.toLowerCase().contains(query.toLowerCase()))) {
                        filteredList.add(item); // Add the item to filteredList if it matches
                    }
                }
            }

            notifyDataSetChanged(); // Notify adapter to refresh the RecyclerView with filtered data
        }
    }
}