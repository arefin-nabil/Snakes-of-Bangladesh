package com.binarybardbd.snakesofbangladesh.allfragments;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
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

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

// ✅ ADD THIS - For reading files from assets
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;

public class SnakebiteFragment extends Fragment {
    LinearLayout loadinglottie;
    LottieAnimationView lottieAnimationView;
    RecyclerView recyclerView;
    ArrayList<HashMap<String, String>> arrayList = new ArrayList<>();
    HashMap<String, String> hashMap;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_snakebite, container, false);

        recyclerView = view.findViewById(R.id.recyclerView);
        loadinglottie = view.findViewById(R.id.loadinglottie);
        lottieAnimationView = view.findViewById(R.id.lottieAnimationView);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(new myAdapter(getContext(), arrayList));

        loadinglottie.setVisibility(View.VISIBLE);

        // ❌ REMOVE THIS OLD CODE - No more Volley/URL
        /*
        String url = "https://files.binarybardbd.com/Snakesbd/json/snakebite.json";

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
        loadSnakebiteFromAssets();

        return view;
    }

    // ✅ ADD THIS NEW METHOD - Loads JSON from assets folder
    private void loadSnakebiteFromAssets() {
        try {
            // Read JSON file from assets/json/snakebite.json
            String jsonString = loadJSONFromAsset("json/snakebite.json");

            if (jsonString != null) {
                JSONArray jsonArray = new JSONArray(jsonString);

                for (int x = 0; x < jsonArray.length(); x++) {
                    JSONObject jsnarray = jsonArray.getJSONObject(x);

                    Log.d("Sresponse", jsnarray.toString());

                    String question = jsnarray.getString("question");
                    String answer = jsnarray.getString("answer");
                    String author = jsnarray.getString("author");

                    hashMap = new HashMap<>();
                    hashMap.put("question", question);
                    hashMap.put("answer", answer);
                    hashMap.put("author", author);
                    arrayList.add(hashMap);
                }

                // Update UI on main thread
                if (getActivity() != null) {
                    getActivity().runOnUiThread(() -> {
                        loadinglottie.setVisibility(View.GONE);

                        myAdapter adapter = new myAdapter(getContext(), arrayList);
                        recyclerView.setAdapter(adapter);
                        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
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
                Toast.makeText(getContext(), "Error loading data", Toast.LENGTH_SHORT).show();
            });
        }
    }

    //=============== Adapter Class created for recyclerview STARTS here================================
    private class myAdapter extends RecyclerView.Adapter<myAdapter.myViewholder> {
        private Context context;
        private ArrayList<HashMap<String, String>> arrayList;
        public myAdapter(Context context, ArrayList<HashMap<String, String>> arrayList) {
            this.context = context;
            this.arrayList = arrayList;
        }
        private SparseBooleanArray expandedPositions = new SparseBooleanArray();
        private int expandedPosition = RecyclerView.NO_POSITION;
        public class myViewholder extends RecyclerView.ViewHolder {
            LinearLayout motherLayout, discLayout;
            RelativeLayout itemClicked;
            ImageView arrowImg;
            TextView question, answer, author;

            public myViewholder(@NonNull View itemView) {
                super(itemView);
                motherLayout = itemView.findViewById(R.id.motherLayout);
                itemClicked = itemView.findViewById(R.id.itemClicked);
                arrowImg = itemView.findViewById(R.id.arrowImg);
                discLayout = itemView.findViewById(R.id.discLayout);
                question = itemView.findViewById(R.id.question);
                answer = itemView.findViewById(R.id.answer);
                author = itemView.findViewById(R.id.author);
            }
        }

        @NonNull
        @Override
        public myViewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            LayoutInflater inflater = LayoutInflater.from(parent.getContext());
            View myView = inflater.inflate(R.layout.qnaitems, parent, false);
            return new myViewholder(myView);
        }

        @Override
        public void onBindViewHolder(@NonNull myViewholder holder, int position) {

            HashMap<String, String> hashMap = arrayList.get(position);
            String question = hashMap.get("question");
            String answer = hashMap.get("answer");
            String author = hashMap.get("author");

            holder.question.setText(question);
            holder.answer.setText(answer);
            holder.author.setText(author);

            // Set the visibility and arrow icon based on the expandedPositions state
            boolean isExpanded = expandedPosition == position;

            boolean isDarkMode = (getActivity().getResources().getConfiguration().uiMode
                    & Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES;

            holder.discLayout.setVisibility(isExpanded ? View.VISIBLE : View.GONE);

            if (isDarkMode) {
                holder.motherLayout.setBackgroundColor(isExpanded ? Color.parseColor("#95166A16") : Color.parseColor("#33000000"));
            }else {
                holder.motherLayout.setBackgroundColor(isExpanded ? Color.parseColor("#D8C2FFC5") : Color.parseColor("#FFFFF0"));
            }

            holder.arrowImg.setImageResource(isExpanded ? R.drawable.uparrow : R.drawable.downarrow);

            // Handle click listener to expand/collapse the item
            holder.itemClicked.setOnClickListener(v -> {
                boolean currentlyExpanded = expandedPositions.get(position, false);
                int previousExpandedPosition = expandedPosition;

                // Set the new expanded position (collapse if clicking the same item)
                expandedPosition = isExpanded ? RecyclerView.NO_POSITION : position;

                // Notify changes to collapse the previous item and expand the new one
                notifyItemChanged(previousExpandedPosition);
                notifyItemChanged(expandedPosition);
            });

            //item er animation control
            holder.itemView.setAnimation(null);
        }

        @Override
        public int getItemCount() {
            return arrayList.size(); // Return size of filtered list
        }

    }
    //=============== Adapter Class for recyclerview ENDS here ================================
}