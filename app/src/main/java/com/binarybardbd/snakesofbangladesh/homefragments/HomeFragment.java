package com.binarybardbd.snakesofbangladesh.homefragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import com.binarybardbd.snakesofbangladesh.rescuer.RescuerID;
import com.binarybardbd.snakesofbangladesh.allfragments.AllFregmentsActivity;
import com.binarybardbd.snakesofbangladesh.R;
import com.binarybardbd.snakesofbangladesh.listfragments.ListFragmentActivity;
import com.binarybardbd.snakesofbangladesh.snakefragments.SnakeListActivity;

import java.util.ArrayList;
import java.util.HashMap;

public class HomeFragment extends Fragment {
    GridView gridView;
    ArrayList<HashMap<String, Object>> arrayList = new ArrayList<>();
    HashMap<String, Object> hashMap;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        gridView = view.findViewById(R.id.gridView);


        // Load data into the ArrayList
        hashMapdata();

        gridView.setNumColumns(2);
        // Set up GridView adapter
        MyAdapter adapter = new MyAdapter();
        gridView.setAdapter(adapter);

        // Set item click listener
        gridView.setOnItemClickListener((parent, view1, position, id) -> {
            if (position >= 0 && position <= 3) {
                snakelistactivity(position);
            } else if (position == 4) {
                Intent intent = new Intent(getActivity(), AllFregmentsActivity.class);
                intent.putExtra("load_fragment", "SnakebiteFragment");
                startActivity(intent);
                requireActivity().overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
            } else if (position == 5) {
                Intent intent = new Intent(getActivity(), ListFragmentActivity.class);
                intent.putExtra("load_fragment", "HospFragment");
                startActivity(intent);
                requireActivity().overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
            } else if (position == 6) {
                Intent intent = new Intent(getActivity(), AllFregmentsActivity.class);
                intent.putExtra("load_fragment", "PosterFragment");
                startActivity(intent);
                requireActivity().overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
            } else if (position == 7) {
                Intent intent = new Intent(getActivity(), ListFragmentActivity.class);
                intent.putExtra("load_fragment", "EmergencyFragment");
                startActivity(intent);
                requireActivity().overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
            } else if (position == 8) {
                Intent intent = new Intent(getActivity(), AllFregmentsActivity.class);
                intent.putExtra("load_fragment", "BooksFragment");
                startActivity(intent);
                requireActivity().overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
            } else if (position == 9) {
                Intent intent = new Intent(getActivity(), RescuerID.class);
                intent.putExtra("load_fragment", "loginfragment");
                startActivity(intent);
                requireActivity().overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
            }
        });

        return view;
    }


    //========================= hashmap data created for recyclerview Starts Here ================================
    private void hashMapdata(){
        hashMap = new HashMap<>();
        hashMap.put("titel", "নির্বিষ সাপ");
        hashMap.put("image", R.drawable.nonvenom);
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("titel", "মৃদু বিষধর সাপ");
        hashMap.put("image", R.drawable.midvenom);
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("titel", "বিষধর সাপ");
        hashMap.put("image", R.drawable.venom);
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("titel", "সামুুদ্রিক সাপ");
        hashMap.put("image", R.drawable.seasnake);
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("titel", "সাপে কাটলে করনীয়");
        hashMap.put("image", R.drawable.snakebite);
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("titel", "হাসপাতাল");
        hashMap.put("image", R.drawable.hospital);
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("titel", "পোস্টার ও লিফলেট");
        hashMap.put("image", R.drawable.poster);
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("titel", "জাতীয় জরুরী নাম্বার সমূহ");
        hashMap.put("image", R.drawable.emergency);
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("titel", "প্রকাশনা");
        hashMap.put("image", R.drawable.books);
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("titel", "রেসিউয়ার লগইন");
        hashMap.put("image", R.drawable.books);
        arrayList.add(hashMap);
    }

    //========================= hashmap data created for recyclerview ENDS here ================================

    //=============== Adapter Class created for gridview STARTS here================================
    private class MyAdapter extends BaseAdapter {
        @Override
        public int getCount() {
            return arrayList.size();
        }

        @Override
        public Object getItem(int position) {
            return arrayList.get(position);
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            ViewHolder holder;
            if (convertView == null) {
                convertView = LayoutInflater.from(getContext()).inflate(R.layout.homeitems, parent, false);
                holder = new ViewHolder();
                holder.imageView = convertView.findViewById(R.id.imageView);
                holder.textView = convertView.findViewById(R.id.textView);
                convertView.setTag(holder);
            } else {
                holder = (ViewHolder) convertView.getTag();
            }

            HashMap<String, Object> item = arrayList.get(position);
            holder.textView.setText((String) item.get("titel"));
            holder.imageView.setImageResource((int) item.get("image"));

            return convertView;
        }
        class ViewHolder {
            TextView textView;
            ImageView imageView;
        }
    }
    private void snakelistactivity(int tabPosition) {
        Intent intent = new Intent(getActivity(), SnakeListActivity.class);
        intent.putExtra("TAB_POSITION", tabPosition);
        startActivity(intent);
        requireActivity().overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
    }
}