package com.binarybardbd.snakesofbangladesh.listfragments;

import android.content.Context;
import android.content.Intent;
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
// ❌ REMOVE THESE - No longer needed for offline
// import com.android.volley.Request;
// import com.android.volley.RequestQueue;
// import com.android.volley.Response;
// import com.android.volley.VolleyError;
// import com.android.volley.toolbox.JsonArrayRequest;
// import com.android.volley.toolbox.Volley;
import com.bdtopcoder.smartadmob.AdmobAd;
import com.bdtopcoder.smartadmob.AdmobAdCallBack;
import com.binarybardbd.snakesofbangladesh.MyAdmob;
import com.binarybardbd.snakesofbangladesh.R;
import com.binarybardbd.snakesofbangladesh.allfragments.AllFregmentsActivity;
import com.bumptech.glide.Glide;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

// ✅ ADD THIS - For reading files from assets
import java.io.IOException;
import java.io.InputStream;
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
    private long lastAdShownTime = 0;
    private static final long AD_INTERVAL = 300000;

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

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(new myAdapter(getContext(), arrayList));

        searchview.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                myAdapter adapter = (myAdapter) recyclerView.getAdapter();
                adapter.filter(newText);
                return false;
            }
        });

        loadinglottie.setVisibility(View.VISIBLE);
        searchview.setVisibility(View.GONE);

        // ❌ REMOVE THIS OLD CODE - No more Volley/URL
        /*
        String url = "https://files.binarybardbd.com/Snakesbd/json/articlelist.json";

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
        loadArticlesFromAssets();

        return view;
    }

    // ✅ ADD THIS NEW METHOD - Loads JSON from assets folder
    private void loadArticlesFromAssets() {
        try {
            // Read JSON file from assets/json/articlelist.json
            String jsonString = loadJSONFromAsset("json/articlelist.json");

            if (jsonString != null) {
                JSONArray jsonArray = new JSONArray(jsonString);

                for (int x = 0; x < jsonArray.length(); x++) {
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

                    hashMap = new HashMap<>();
                    hashMap.put("coverimg", coverimg);
                    hashMap.put("title", title);
                    hashMap.put("author", author);
                    hashMap.put("authorimg", authorimg);
                    hashMap.put("authordesc", authordesc);
                    hashMap.put("text1", text1);
                    hashMap.put("text2", text2);
                    hashMap.put("facebook", facebook);
                    arrayList.add(hashMap);
                }

                // Update UI on main thread
                if (getActivity() != null) {
                    getActivity().runOnUiThread(() -> {
                        loadinglottie.setVisibility(View.GONE);
                        searchview.setVisibility(View.VISIBLE);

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
                searchview.setVisibility(View.GONE);
                Toast.makeText(getContext(), "Error loading articles", Toast.LENGTH_SHORT).show();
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
        public myViewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            LayoutInflater inflater = LayoutInflater.from(parent.getContext());
            View myView = inflater.inflate(R.layout.articleitems, parent, false);
            return new myViewholder(myView);
        }

        @Override
        public void onBindViewHolder(@NonNull myViewholder holder, int position) {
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

            Glide.with(context)
                    .load(coverimg)
                    .fitCenter()
                    .placeholder(R.drawable.loadingimg)
                    .into(holder.coverimg);

            holder.cardView.setOnClickListener(v -> {
                long currentTime = System.currentTimeMillis();

                if (currentTime - lastAdShownTime >= AD_INTERVAL) {
                    new AdmobAd(getActivity(), new AdmobAdCallBack() {
                        @Override
                        public void onAdDismissed() {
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

                } else {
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

            holder.itemView.startAnimation(AnimationUtils.loadAnimation(getContext(), android.R.anim.slide_in_left));
        }

        @Override
        public int getItemCount() {
            return filteredList.size();
        }

        public void filter(String query) {
            filteredList.clear();

            if (query.isEmpty()) {
                filteredList.addAll(originalList);
            } else {
                for (HashMap<String, String> item : originalList) {
                    String title = item.get("title");
                    String author = item.get("author");

                    if ((title != null && title.toLowerCase().contains(query.toLowerCase())) ||
                            (author != null && author.toLowerCase().contains(query.toLowerCase()))) {
                        filteredList.add(item);
                    }
                }
            }

            notifyDataSetChanged();
        }
    }
}