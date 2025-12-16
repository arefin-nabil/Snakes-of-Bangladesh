package com.binarybardbd.snakesofbangladesh.allfragments;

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
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.airbnb.lottie.LottieAnimationView;
// ❌ REMOVE THESE - No longer needed for offline
// import com.android.volley.Request;
// import com.android.volley.RequestQueue;
// import com.android.volley.Response;
// import com.android.volley.VolleyError;
// import com.android.volley.toolbox.JsonArrayRequest;
// import com.android.volley.toolbox.Volley;
import com.binarybardbd.snakesofbangladesh.R;
import com.binarybardbd.snakesofbangladesh.listfragments.ListFragmentActivity;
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

public class PosterFragment extends Fragment {
    SwipeRefreshLayout swipeRefreshLayout;
    LinearLayout loadinglottie;
    RecyclerView recyclerView;
    LottieAnimationView lottieAnimationView;
    ArrayList<HashMap<String, String>> arrayList = new ArrayList<>();
    MyAdapter adapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_poster, container, false);

        recyclerView = view.findViewById(R.id.recyclerView);
        loadinglottie = view.findViewById(R.id.loadinglottie);
        lottieAnimationView = view.findViewById(R.id.lottieAnimationView);
        swipeRefreshLayout = view.findViewById(R.id.swipeRefreshLayout);

        swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                arrayList.clear();
                loadImages(); // Fetch new data
            }
        });

        // Set up RecyclerView with StaggeredGridLayoutManager
        StaggeredGridLayoutManager layoutManager = new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL);
        recyclerView.setLayoutManager(layoutManager);

        // Initialize the adapter and set it to RecyclerView
        adapter = new MyAdapter(getContext(), arrayList);
        recyclerView.setAdapter(adapter);

        // Load data
        loadImages();

        return view;
    }

    // ❌ REMOVE OLD loadImages() METHOD
    // ✅ ADD THIS NEW METHOD - Load from assets
    private void loadImages() {
        loadinglottie.setVisibility(View.VISIBLE);

        try {
            // Read JSON file from assets/json/poster.json
            String jsonString = loadJSONFromAsset("json/poster.json");

            if (jsonString != null) {
                JSONArray jsonArray = new JSONArray(jsonString);

                for (int x = 0; x < jsonArray.length(); x++) {
                    JSONObject jsnarray = jsonArray.getJSONObject(x);
                    String image = jsnarray.getString("image");

                    HashMap<String, String> hashMap = new HashMap<>();
                    hashMap.put("image", image);
                    arrayList.add(hashMap);
                }

                // Update UI on main thread
                if (getActivity() != null) {
                    getActivity().runOnUiThread(() -> {
                        adapter.notifyDataSetChanged();
                        loadinglottie.setVisibility(View.GONE);
                        swipeRefreshLayout.setRefreshing(false);
                    });
                }
            }

        } catch (JSONException e) {
            Log.e("PosterFragment", "JSON Parsing Error", e);
            handleError("Data parsing error. We're working to resolve it.");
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
            handleError("Error loading posters");
            return null;
        }
        return json;
    }

    // ✅ ADD THIS NEW METHOD - Handle errors
    private void handleError(String message) {
        if (getActivity() != null) {
            getActivity().runOnUiThread(() -> {
                swipeRefreshLayout.setRefreshing(false);
                loadinglottie.setVisibility(View.GONE);
                lottieAnimationView.setVisibility(View.VISIBLE);
                recyclerView.setVisibility(View.GONE);
                Toast.makeText(getActivity(), message, Toast.LENGTH_SHORT).show();
            });
        }
    }

    private static class MyAdapter extends RecyclerView.Adapter<MyAdapter.MyViewHolder> {
        private final Context context;
        private final List<HashMap<String, String>> dataList;

        public MyAdapter(Context context, List<HashMap<String, String>> dataList) {
            this.context = context;
            this.dataList = dataList;
        }

        public static class MyViewHolder extends RecyclerView.ViewHolder {
            ImageView image;

            public MyViewHolder(@NonNull View itemView) {
                super(itemView);
                image = itemView.findViewById(R.id.image);
            }
        }

        @NonNull
        @Override
        public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(context).inflate(R.layout.imageitems, parent, false);
            return new MyViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
            String imageUrl = dataList.get(position).get("image");

            // Load image with Glide
            Glide.with(context)
                    .load(imageUrl)
                    .placeholder(R.drawable.loadingimg)
                    .into(holder.image);

            // OnClick to view full image
            holder.image.setOnClickListener(v -> {
                Intent intent = new Intent(context, ListFragmentActivity.class);
                intent.putExtra("load_fragment", "PhotoViewFragment");
                intent.putExtra("image", imageUrl);
                context.startActivity(intent);
                ((AppCompatActivity) context).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
            });

            // Animation
            holder.itemView.startAnimation(AnimationUtils.loadAnimation(context, android.R.anim.slide_in_left));
        }

        @Override
        public int getItemCount() {
            return dataList.size();
        }
    }
}