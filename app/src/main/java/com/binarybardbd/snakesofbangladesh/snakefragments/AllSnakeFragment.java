package com.binarybardbd.snakesofbangladesh.snakefragments;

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
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public class AllSnakeFragment extends Fragment {
    LinearLayout loadinglottie;
    RecyclerView recyclerView;
    SearchView searchview;
    ArrayList<HashMap<String, String>> arrayList = new ArrayList<>();
    HashMap<String, String> hashMap;
    LottieAnimationView lottieAnimationView;

    // Counter to track completed requests
    private int completedRequests = 0;
    private final int totalRequests = 4;

    // JSON URLs and their corresponding colors and fragment types
    private final String[] jsonUrls = {
            "https://files.binarybardbd.com/Snakesbd/json/nonvenom.json",
            "https://files.binarybardbd.com/Snakesbd/json/midvenom.json",
            "https://files.binarybardbd.com/Snakesbd/json/venemous.json",
            "https://files.binarybardbd.com/Snakesbd/json/seasnakes.json"
    };

    private final String[] cardColors = {
            "#bafabf", // Light green for non-venomous
            "#fefda9", // Yellow for venomous
            "#fea9a9", // Red for deadly
            "#a9b2fe"  // Blue for marine
    };

    private final String[] fragmentTypes = {
            "NonVenomFragment",
            "MidVenomFragment",
            "VenomousFragment",
            "SeaSnakesFragment"
    };

    private final String[] categoryNames = {
            "Non-Venomous",
            "Venomous",
            "Deadly",
            "Marine"
    };

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_snake_all, container, false);

        recyclerView = view.findViewById(R.id.recyclerView);
        lottieAnimationView = view.findViewById(R.id.lottieAnimationView);
        loadinglottie = view.findViewById(R.id.loadinglottie);
        searchview = view.findViewById(R.id.searchview);
        searchview.clearFocus();

        searchview.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                myAdapter adapter = (myAdapter) recyclerView.getAdapter();
                if (adapter != null) {
                    adapter.filter(newText);
                }
                return false;
            }
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(new myAdapter(getContext(), arrayList));

        loadinglottie.setVisibility(View.VISIBLE);
        searchview.setVisibility(View.GONE);

        // Load data from all JSON sources
        loadAllSnakeData();

        return view;
    }

    private void loadAllSnakeData() {
        RequestQueue queue = Volley.newRequestQueue(getContext());

        for (int i = 0; i < jsonUrls.length; i++) {
            final int categoryIndex = i;

            JsonArrayRequest arrayRequest = new JsonArrayRequest(Request.Method.GET, jsonUrls[i], null,
                    new Response.Listener<JSONArray>() {
                        @Override
                        public void onResponse(JSONArray jsonArray) {
                            try {
                                for (int x = 0; x < jsonArray.length(); x++) {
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
                                    // Add category information
                                    hashMap.put("category", categoryNames[categoryIndex]);
                                    hashMap.put("cardColor", cardColors[categoryIndex]);
                                    hashMap.put("fragmentType", fragmentTypes[categoryIndex]);

                                    arrayList.add(hashMap);
                                }

                                // Increment completed requests counter
                                completedRequests++;

                                // If all requests are completed, shuffle and update adapter
                                if (completedRequests == totalRequests) {
                                    // Shuffle the list for random display (optional)
                                    Collections.shuffle(arrayList);

                                    // Update UI on main thread
                                    getActivity().runOnUiThread(() -> {
                                        loadinglottie.setVisibility(View.GONE);
                                        searchview.setVisibility(View.VISIBLE);

                                        myAdapter adapter = new myAdapter(getContext(), arrayList);
                                        recyclerView.setAdapter(adapter);
                                        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
                                    });
                                }

                            } catch (JSONException e) {
                                Log.e("JSON Error", e.toString());
                                handleError();
                            }
                        }
                    }, new Response.ErrorListener() {
                @Override
                public void onErrorResponse(VolleyError error) {
                    Log.e("Volley Error", error.toString());
                    handleError();
                }
            });

            queue.add(arrayRequest);
        }
    }

    private void handleError() {
        completedRequests++;
        if (completedRequests == totalRequests) {
            getActivity().runOnUiThread(() -> {
                loadinglottie.setVisibility(View.GONE);
                lottieAnimationView.setVisibility(View.VISIBLE);
                recyclerView.setVisibility(View.GONE);
                searchview.setVisibility(View.GONE);
                Toast.makeText(getContext(), "Please check your internet connection and try again.", Toast.LENGTH_SHORT).show();
            });
        }
    }

    private class myAdapter extends RecyclerView.Adapter<myAdapter.myViewholder> {
        private Context context;
        private List<HashMap<String, String>> originalList;
        private List<HashMap<String, String>> filteredList;

        public myAdapter(Context context, List<HashMap<String, String>> arrayList) {
            this.context = context;
            this.originalList = new ArrayList<>(arrayList);
            this.filteredList = new ArrayList<>(arrayList);
        }

        private class myViewholder extends RecyclerView.ViewHolder {
            TextView snakebangname, snakeengname, snakesciname, categoryText;
            CardView snakecardbg;
            ImageView snakeimg;

            public myViewholder(@NonNull View itemView) {
                super(itemView);
                snakebangname = itemView.findViewById(R.id.snakebangname);
                snakeengname = itemView.findViewById(R.id.snakeengname);
                snakesciname = itemView.findViewById(R.id.snakesciname);
                snakecardbg = itemView.findViewById(R.id.snakecardbg);
                snakeimg = itemView.findViewById(R.id.snakeimg);
                // Add category text view if exists in your layout
                // categoryText = itemView.findViewById(R.id.categoryText);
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
            String category = hashMap.get("category");
            String cardColor = hashMap.get("cardColor");
            String fragmentType = hashMap.get("fragmentType");

            // Load profile image using Glide
            Glide.with(context)
                    .load(image1)
                    .fitCenter()
                    .circleCrop()
                    .placeholder(R.drawable.loadingimg)
                    .into(holder.snakeimg);

            // Set card background color based on category
            holder.snakecardbg.setCardBackgroundColor(Color.parseColor(cardColor));

            holder.snakebangname.setText(snakebangname);
            holder.snakeengname.setText(snakeengname);
            holder.snakesciname.setText(snakesciname);

            // Set category text if you have a TextView for it
            // if (holder.categoryText != null) {
            //     holder.categoryText.setText(category);
            // }

            holder.snakecardbg.setOnClickListener(v -> {
                Intent intent = new Intent(context, AllFregmentsActivity.class);
                intent.putExtra("load_fragment", fragmentType);
                intent.putExtra("snakebangname", snakebangname);
                intent.putExtra("snakeengname", snakeengname);
                intent.putExtra("snakesciname", snakesciname);
                intent.putExtra("identity", identity);
                intent.putExtra("detail", detail);
                intent.putExtra("ending", ending);
                intent.putExtra("image1", image1);
                intent.putExtra("image2", image2);
                intent.putExtra("image3", image3);
                intent.putExtra("category", category);

                context.startActivity(intent);

                if (getActivity() != null) {
                    getActivity().overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                }
            });

            // Item animation
            holder.itemView.startAnimation(AnimationUtils.loadAnimation(context, android.R.anim.slide_in_left));
        }

        @Override
        public int getItemCount() {
            return filteredList.size();
        }

        // Enhanced filter method for SearchView
        public void filter(String query) {
            filteredList.clear();

            if (query.isEmpty()) {
                filteredList.addAll(originalList);
            } else {
                for (HashMap<String, String> item : originalList) {
                    String snakebangname = item.get("snakebangname");
                    String snakeengname = item.get("snakeengname");
                    String snakesciname = item.get("snakesciname");
                    String category = item.get("category");

                    // Case-insensitive search across all relevant fields including category
                    if ((snakebangname != null && snakebangname.toLowerCase().contains(query.toLowerCase())) ||
                            (snakeengname != null && snakeengname.toLowerCase().contains(query.toLowerCase())) ||
                            (snakesciname != null && snakesciname.toLowerCase().contains(query.toLowerCase())) ||
                            (category != null && category.toLowerCase().contains(query.toLowerCase()))) {
                        filteredList.add(item);
                    }
                }
            }

            notifyDataSetChanged();
        }

        // Method to update the original list when new data is loaded
        public void updateData(List<HashMap<String, String>> newData) {
            this.originalList = new ArrayList<>(newData);
            this.filteredList = new ArrayList<>(newData);
            notifyDataSetChanged();
        }
    }
}