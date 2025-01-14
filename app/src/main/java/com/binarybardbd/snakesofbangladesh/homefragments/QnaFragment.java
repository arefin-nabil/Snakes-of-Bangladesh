package com.binarybardbd.snakesofbangladesh.homefragments;

import android.content.Intent;
import android.os.Bundle;
import android.transition.AutoTransition;
import android.transition.TransitionManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.appcompat.widget.AppCompatButton;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import com.binarybardbd.snakesofbangladesh.R;
import com.binarybardbd.snakesofbangladesh.listfragments.SearchFragmentActivity;

public class QnaFragment extends Fragment {
    private AppCompatButton seemorebtn;
    private CardView[] cardViews;
    private ImageView[] arrowImgs;
    private LinearLayout[] motherLayouts, discLayouts;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_qna, container, false);

        // Initialize views
        seemorebtn = view.findViewById(R.id.seemorebtn);
        cardViews = new CardView[]{
                view.findViewById(R.id.cardView1),
                view.findViewById(R.id.cardView2),
                view.findViewById(R.id.cardView3),
                view.findViewById(R.id.cardView4)
        };
        arrowImgs = new ImageView[]{
                view.findViewById(R.id.arrowImg1),
                view.findViewById(R.id.arrowImg2),
                view.findViewById(R.id.arrowImg3),
                view.findViewById(R.id.arrowImg4)
        };
        motherLayouts = new LinearLayout[]{
                view.findViewById(R.id.motherLayout1),
                view.findViewById(R.id.motherLayout2),
                view.findViewById(R.id.motherLayout3),
                view.findViewById(R.id.motherLayout4)
        };
        discLayouts = new LinearLayout[]{
                view.findViewById(R.id.discLayout1),
                view.findViewById(R.id.discLayout2),
                view.findViewById(R.id.discLayout3),
                view.findViewById(R.id.discLayout4)
        };

        // See more button functionality
        seemorebtn.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), SearchFragmentActivity.class);
            intent.putExtra("load_fragment", "QnaListFragment");
            startActivity(intent);
            requireActivity().overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        });

        // Set up click listeners for each card view
        for (int i = 0; i < cardViews.length; i++) {
            int finalI = i;
            cardViews[i].setOnClickListener(v -> toggleCard(finalI));
        }

        return view;
    }

    private void toggleCard(int index) {
        for (int i = 0; i < discLayouts.length; i++) {
            if (i == index) {
                if (discLayouts[i].getVisibility() == View.GONE) {
                    TransitionManager.beginDelayedTransition(motherLayouts[i], new AutoTransition());
                    discLayouts[i].setVisibility(View.VISIBLE);
                    arrowImgs[i].setImageResource(R.drawable.uparrow);
                } else {
                    TransitionManager.beginDelayedTransition(motherLayouts[i], new AutoTransition());
                    discLayouts[i].setVisibility(View.GONE);
                    arrowImgs[i].setImageResource(R.drawable.downarrow);
                }
            } else {
                discLayouts[i].setVisibility(View.GONE);
                arrowImgs[i].setImageResource(R.drawable.downarrow);
            }
        }
    }
}