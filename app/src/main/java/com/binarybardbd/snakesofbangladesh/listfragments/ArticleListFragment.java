package com.binarybardbd.snakesofbangladesh.listfragments;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.SearchView;
import androidx.cardview.widget.CardView;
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
import com.bdtopcoder.smartadmob.AdmobAd;
import com.bdtopcoder.smartadmob.AdmobAdCallBack;
import com.binarybardbd.snakesofbangladesh.MyAdmob;
import com.binarybardbd.snakesofbangladesh.R;
import com.binarybardbd.snakesofbangladesh.allfragments.AllFregmentsActivity;
import com.bumptech.glide.Glide;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ArticleListFragment extends Fragment {
    LinearLayout loadinglottie;
    LottieAnimationView lottieAnimationView;
    RecyclerView recyclerView;
    SearchView searchview;
    ArrayList<HashMap<String, String>> arrayList = new ArrayList<>();
    HashMap<String, String> hashMap;
    private long lastAdShownTime = 0; // Initialize to 0 (no ad shown yet)
    private static final long AD_INTERVAL = 180000; // 3 minute in milliseconds

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_article_list, container, false);

        MyAdmob.checkAdStatus(getContext());

        AdmobAd admobAd = new AdmobAd(getActivity());
        admobAd.loadAdmobInterstitialAd();

        loadinglottie = view.findViewById(R.id.loadinglottie);
        lottieAnimationView = view.findViewById(R.id.lottieAnimationView);
        recyclerView = view.findViewById(R.id.recyclerView);
        searchview = view.findViewById(R.id.searchview);
        searchview.clearFocus();

        // Initialize RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // Initialize the adapter with the populated data
        recyclerView.setAdapter(new myAdapter(getContext(), arrayList));


        // Set listener for the SearchView
        searchview.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                // Optional: Handle the query submission
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                // Filter the RecyclerView data based on the text input in the SearchView

                myAdapter adapter = (myAdapter) recyclerView.getAdapter();
                adapter.filter(newText);// Call filter method of the adapter
                return false;
            }
        });

        loadinglottie.setVisibility(View.VISIBLE);
        searchview.setVisibility(View.GONE);

        String url = "https://files.binarybardbd.com/Snakesbd/json/articlelist.json";

        JsonArrayRequest arrayRequest = new JsonArrayRequest(Request.Method.GET, url, null,
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray jsonArray) {

                        try {

                            for (int x=0; x<jsonArray.length(); x++){

                                loadinglottie.setVisibility(View.GONE);
                                searchview.setVisibility(View.VISIBLE);

                                JSONObject jsnarray = jsonArray.getJSONObject(x);

                                Log.d("Sresponse", jsnarray.toString());



                                String coverimg = jsnarray.getString("coverimg");
                                String title = jsnarray.getString("title");
                                String author = jsnarray.getString("author");
                                String authorimg = jsnarray.getString("authorimg");
                                String authordesc = jsnarray.getString("authordesc");
                                String text1 = jsnarray.getString("text1");
                                String text2 = jsnarray.getString("text2");
                                String facebook = jsnarray.getString("facebook");




                                hashMap=new HashMap<>();
                                hashMap.put("coverimg",coverimg);
                                hashMap.put("title",title);
                                hashMap.put("author",author);
                                hashMap.put("authorimg",authorimg);
                                hashMap.put("authordesc",authordesc);
                                hashMap.put("text1",text1);
                                hashMap.put("text2",text2);
                                hashMap.put("facebook",facebook);
                                arrayList.add(hashMap);

                                myAdapter adapter = new myAdapter(getContext(), arrayList);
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
                loadinglottie.setVisibility(View.GONE);
                lottieAnimationView.setVisibility(View.VISIBLE);
                recyclerView.setVisibility(View.GONE);
                searchview.setVisibility(View.GONE);
                Toast.makeText(getActivity(), "Please check your internet connection and try again.", Toast.LENGTH_SHORT).show();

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

        // Constructor
        public myAdapter(Context context, List<HashMap<String, String>> arrayList) {
            this.context = context;
            this.originalList = new ArrayList<>(arrayList); // Store the original list
            this.filteredList = new ArrayList<>(arrayList); // Copy the data for filtering
        }

        public class myViewholder extends RecyclerView.ViewHolder {
            CardView cardView;
            ImageView coverimg;
            TextView title, author;

            public myViewholder(@NonNull View itemView) {
                super(itemView);

                coverimg = itemView.findViewById(R.id.coverimg);
                title = itemView.findViewById(R.id.title);
                cardView = itemView.findViewById(R.id.cardView);
                author = itemView.findViewById(R.id.author);

            }
        }

        @NonNull
        @Override
        public myAdapter.myViewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            LayoutInflater inflater = LayoutInflater.from(parent.getContext());
            View myView = inflater.inflate(R.layout.articleitems, parent, false);
            return new myAdapter.myViewholder(myView);
        }

        @Override
        public void onBindViewHolder(@NonNull myAdapter.myViewholder holder, int position) {
            HashMap<String, String> hashMap = filteredList.get(position);

            String coverimg = hashMap.get("coverimg");
            String title = hashMap.get("title");
            String author = hashMap.get("author");
            String authorimg = hashMap.get("authorimg");
            String authordesc = hashMap.get("authordesc");
            String text1 = hashMap.get("text1");
            String text2 = hashMap.get("text2");
            String facebook = hashMap.get("facebook");


            holder.title.setText(title);
            holder.author.setText(author);

            // Load profile image using Glide
            Glide.with(context)
                    .load(coverimg)
                    .fitCenter()
                    .placeholder(R.drawable.loadingimg)
                    .into(holder.coverimg);


            holder.cardView.setOnClickListener(v -> {

                long currentTime = System.currentTimeMillis();

                // Check if 1 minute has passed since the last ad was shown
                if (currentTime - lastAdShownTime >= AD_INTERVAL) {
                    // Show the ad
                    new AdmobAd(getActivity(), new AdmobAdCallBack() {
                        @Override
                        public void onAdDismissed() {
                            // Update the last ad shown time
                            lastAdShownTime = System.currentTimeMillis();

                            Intent intent = new Intent(context, AllFregmentsActivity.class);
                            intent.putExtra("load_fragment", "ArticleListFragment");
                            intent.putExtra("coverimg", coverimg);
                            intent.putExtra("title", title);
                            intent.putExtra("author", author);
                            intent.putExtra("authorimg", authorimg);
                            intent.putExtra("authordesc", authordesc);
                            intent.putExtra("text1", text1);
                            intent.putExtra("text2", text2);
                            intent.putExtra("facebook", facebook);
                            context.startActivity(intent);
                            requireActivity().overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);

                        }

                    }).showAdmobInterstitial(true);

                }else {
                    Intent intent = new Intent(context, AllFregmentsActivity.class);
                    intent.putExtra("load_fragment", "ArticleListFragment");
                    intent.putExtra("coverimg", coverimg);
                    intent.putExtra("title", title);
                    intent.putExtra("author", author);
                    intent.putExtra("authorimg", authorimg);
                    intent.putExtra("authordesc", authordesc);
                    intent.putExtra("text1", text1);
                    intent.putExtra("text2", text2);
                    intent.putExtra("facebook", facebook);
                    context.startActivity(intent);
                    requireActivity().overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                }
            });
            //item er animation control
            holder.itemView.startAnimation(AnimationUtils.loadAnimation(getContext(), android.R.anim.slide_in_left));
        }

        @Override
        public int getItemCount() {
            return filteredList.size(); // Return size of filtered list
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
                    String title = item.get("title");
                    String author = item.get("author");

                    // Case-insensitive check for name and location
                    if ((title != null && title.toLowerCase().contains(query.toLowerCase())) ||
                            (author != null && author.toLowerCase().contains(query.toLowerCase()))) {
                        filteredList.add(item); // Add the item to filteredList if it matches
                    }
                }
            }

            notifyDataSetChanged(); // Notify adapter to refresh the RecyclerView with filtered data
        }
    }

}