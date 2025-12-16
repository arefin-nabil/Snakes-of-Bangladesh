package com.binarybardbd.snakesofbangladesh.listfragments;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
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
import androidx.appcompat.widget.SearchView;
import androidx.cardview.widget.CardView;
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
import com.bumptech.glide.Glide;
import com.google.android.material.bottomsheet.BottomSheetDialog;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

// ✅ ADD - File reading imports
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class RescuerListFragment extends Fragment {
    LinearLayout loadinglottie;
    RecyclerView recyclerView;
    SearchView searchview;
    ArrayList<HashMap<String, String>> arrayList = new ArrayList<>();
    HashMap<String, String> hashMap;
    LottieAnimationView lottieAnimationView;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_rescuer_list, container, false);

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
        String url = "https://files.binarybardbd.com/Snakesbd/json/rescuerlist.json";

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
        loadRescuerListFromAssets();

        return view;
    }

    // ✅ ADD - Method to load rescuer list
    private void loadRescuerListFromAssets() {
        try {
            String jsonString = loadJSONFromAsset("json/rescuerlist.json");

            if (jsonString != null) {
                JSONArray jsonArray = new JSONArray(jsonString);

                for (int x = 0; x < jsonArray.length(); x++) {
                    JSONObject jsnarray = jsonArray.getJSONObject(x);

                    Log.d("Sresponse", jsnarray.toString());

                    String name = jsnarray.getString("name");
                    String number = jsnarray.getString("number");
                    String location = jsnarray.getString("location");
                    String profileimg = jsnarray.getString("profileimg");
                    String note = jsnarray.getString("note");

                    hashMap = new HashMap<>();
                    hashMap.put("name", name);
                    hashMap.put("number", number);
                    hashMap.put("location", location);
                    hashMap.put("profileimg", profileimg);
                    hashMap.put("note", note);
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
                Toast.makeText(getContext(), "Error loading rescuer list", Toast.LENGTH_SHORT).show();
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
            ImageView rescuerprofileimg;
            TextView name, number, location;
            LinearLayout callicon;
            CardView carditem;

            public myViewholder(@NonNull View itemView) {
                super(itemView);
                rescuerprofileimg = itemView.findViewById(R.id.rescuerprofileimg);
                name = itemView.findViewById(R.id.name);
                number = itemView.findViewById(R.id.number);
                callicon = itemView.findViewById(R.id.callicon);
                location = itemView.findViewById(R.id.location);
                carditem = itemView.findViewById(R.id.carditem);
            }
        }

        @NonNull
        @Override
        public myViewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            LayoutInflater inflater = LayoutInflater.from(parent.getContext());
            View myView = inflater.inflate(R.layout.rescueritems, parent, false);
            return new myViewholder(myView);
        }

        @Override
        public void onBindViewHolder(@NonNull myViewholder holder, int position) {
            HashMap<String, String> hashMap = filteredList.get(position);

            String name = hashMap.get("name");
            String number = hashMap.get("number");
            String location = hashMap.get("location");
            String imgeurl = hashMap.get("profileimg");
            String note = hashMap.get("note");

            Glide.with(context)
                    .load(imgeurl)
                    .fitCenter()
                    .circleCrop()
                    .placeholder(R.drawable.loadingimg)
                    .into(holder.rescuerprofileimg);

            holder.name.setText(name);
            holder.number.setText(number);
            holder.location.setText(location);

            holder.callicon.setOnClickListener(v -> callnum(number));

            holder.carditem.setOnClickListener(V -> {
                BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(getContext());
                View view1 = LayoutInflater.from(getContext()).inflate(R.layout.bottomsheet, null);
                bottomSheetDialog.setContentView(view1);
                bottomSheetDialog.show();

                ImageView rescuerprofileimg = view1.findViewById(R.id.rescuerprofileimg);
                TextView bname = view1.findViewById(R.id.bname);
                TextView bnumber = view1.findViewById(R.id.bnumber);
                TextView blocation = view1.findViewById(R.id.blocation);
                TextView bnote = view1.findViewById(R.id.bnote);
                AppCompatButton callbtn = view1.findViewById(R.id.callbtn);

                Glide.with(getContext())
                        .load(imgeurl)
                        .fitCenter()
                        .placeholder(R.drawable.loadingimg)
                        .into(rescuerprofileimg);

                bname.setText(name);
                bnumber.setText(number);
                blocation.setText(location);

                if (note.isEmpty()) {
                    bnote.setVisibility(View.GONE);
                } else {
                    bnote.setText(note);
                    bnote.setVisibility(View.VISIBLE);
                }

                callbtn.setOnClickListener(v -> {
                    callnum(number);
                    bottomSheetDialog.dismiss();
                });

            });

            holder.itemView.startAnimation(AnimationUtils.loadAnimation(context, android.R.anim.slide_in_left));
        }

        private void callnum(String number) {

            String phoneNumber = "tel:" + number;
            Intent dialIntent = new Intent(Intent.ACTION_DIAL);
            dialIntent.setData(Uri.parse(phoneNumber));

            Intent chooser = Intent.createChooser(dialIntent, "Choose a dialer");

            if (dialIntent.resolveActivity(getActivity().getPackageManager()) != null) {
                startActivity(chooser);
            } else {
                ClipboardManager clipboard = (ClipboardManager) getContext().getSystemService(Context.CLIPBOARD_SERVICE);
                ClipData clip = ClipData.newPlainText("phone number", number);
                clipboard.setPrimaryClip(clip);
                Toast.makeText(getContext(), "No dialer app found. Number copied to clipboard.", Toast.LENGTH_LONG).show();
            }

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
                    String name = item.get("name");
                    String location = item.get("location");

                    if ((name != null && name.toLowerCase().contains(query.toLowerCase())) ||
                            (location != null && location.toLowerCase().contains(query.toLowerCase()))) {
                        filteredList.add(item);
                    }
                }
            }

            notifyDataSetChanged();
        }
    }
}