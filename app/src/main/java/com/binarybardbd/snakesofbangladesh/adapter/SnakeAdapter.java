package com.binarybardbd.snakesofbangladesh.adapter;

import static android.app.PendingIntent.getActivity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.binarybardbd.snakesofbangladesh.R;
import com.binarybardbd.snakesofbangladesh.allfragments.AllFregmentsActivity;
import com.bumptech.glide.Glide;

import java.util.ArrayList;
import java.util.HashMap;

public class SnakeAdapter extends RecyclerView.Adapter<SnakeAdapter.MyViewHolder> {
    private Context context;
    private ArrayList<HashMap<String, String>> arrayList;
    private int cardBackgroundColor; // Store the color

    public SnakeAdapter(Context context, ArrayList<HashMap<String, String>> arrayList, int cardBackgroundColor) {
        this.context = context;
        this.arrayList = arrayList;
        this.cardBackgroundColor = cardBackgroundColor;
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {
        TextView snakebangname, snakeengname, snakesciname;
        CardView snakecardbg;
        ImageView snakeimg;

        public MyViewHolder(@NonNull View itemView) {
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
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        View myView = inflater.inflate(R.layout.snakeitems, parent, false);
        return new MyViewHolder(myView);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        HashMap<String, String> hashMap = arrayList.get(position);
        String snakebangname = hashMap.get("snakebangname");
        String snakeengname = hashMap.get("snakeengname");
        String snakesciname = hashMap.get("snakesciname");
        String identity = hashMap.get("identity");
        String detail = hashMap.get("detail");
        String ending = hashMap.get("ending");
        String image1 = hashMap.get("image1");
        String image2 = hashMap.get("image2");
        String image3 = hashMap.get("image3");

        // Load image using Glide
        Glide.with(context)
                .load(image1)
                .fitCenter()
                .circleCrop()
                .placeholder(R.drawable.loadingimg)
                .into(holder.snakeimg);

        holder.snakecardbg.setCardBackgroundColor(cardBackgroundColor); // Set different colors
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

            ((Activity) context).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        });

        // item animation
        holder.itemView.startAnimation(AnimationUtils.loadAnimation(context, android.R.anim.slide_in_left));
    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }
}
