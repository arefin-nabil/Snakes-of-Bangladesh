package com.binarybardbd.snakesofbangladesh.listfragments;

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
import androidx.appcompat.widget.SearchView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.airbnb.lottie.LottieAnimationView;
// ❌ REMOVE - Volley imports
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

// ✅ ADD - File reading imports
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class QnaListFragment extends Fragment {
    LinearLayout loadinglottie;
    LottieAnimationView lottieAnimationView;
    RecyclerView recyclerView;
    SearchView searchview;
    ArrayList<HashMap<String, String>> arrayList = new ArrayList<>();
    HashMap<String, String> hashMap;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_qna_list, container, false);

        recyclerView = view.findViewById(R.id.recyclerView);
        loadinglottie = view.findViewById(R.id.loadinglottie);
        lottieAnimationView = view.findViewById(R.id.lottieAnimationView);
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
                adapter.filter(newText);
                return false;
            }
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(new myAdapter(getContext(), arrayList));

        loadinglottie.setVisibility(View.VISIBLE);
        searchview.setVisibility(View.GONE);

        // ❌ REMOVE - Old URL loading code
        /*
        String url = "https://files.binarybardbd.com/Snakesbd/json/faq.json";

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

        // ✅ ADD - Load from assets
        loadQnaFromAssets();

        return view;
    }

    // ✅ ADD - Method to load FAQ data
    private void loadQnaFromAssets() {
        try {
            String jsonString = loadJSONFromAsset("json/faq.json");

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

    // ✅ ADD - Helper to read JSON from assets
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

    // ✅ ADD - Error handler
    private void handleError() {
        if (getActivity() != null) {
            getActivity().runOnUiThread(() -> {
                loadinglottie.setVisibility(View.GONE);
                lottieAnimationView.setVisibility(View.VISIBLE);
                recyclerView.setVisibility(View.GONE);
                searchview.setVisibility(View.GONE);
                Toast.makeText(getContext(), "Error loading FAQ data", Toast.LENGTH_SHORT).show();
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
            HashMap<String, String> hashMap = filteredList.get(position);

            String question = hashMap.get("question");
            String answer = hashMap.get("answer");
            String author = hashMap.get("author");

            holder.question.setText(question);
            holder.answer.setText(answer);
            holder.author.setText(author);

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

            holder.itemClicked.setOnClickListener(v -> {
                boolean currentlyExpanded = expandedPositions.get(position, false);
                int previousExpandedPosition = expandedPosition;

                expandedPosition = isExpanded ? RecyclerView.NO_POSITION : position;

                notifyItemChanged(previousExpandedPosition);
                notifyItemChanged(expandedPosition);
            });

            holder.itemView.setAnimation(null);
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
                    String question = item.get("question");

                    if ((question != null && question.toLowerCase().contains(query.toLowerCase()))) {
                        filteredList.add(item);
                    }
                }
            }

            notifyDataSetChanged();
        }
    }
}