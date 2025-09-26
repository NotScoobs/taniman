package com.example.ledger;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import java.util.Arrays;
import java.util.Calendar;
import java.util.List;

public class HomeFragment extends Fragment {

    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    private String mParam1;
    private String mParam2;

    private Handler sliderHandler = new Handler(Looper.getMainLooper());
    private Runnable sliderRunnable;

    private TextView calendarBtn; // Calendar button reference

    public HomeFragment() {}

    public static HomeFragment newInstance(String param1, String param2) {
        HomeFragment fragment = new HomeFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View rootView = inflater.inflate(R.layout.fragment_home, container, false);

        // 🔹 Carousel setup
        ViewPager2 viewPager2 = rootView.findViewById(R.id.viewPagerCarousel);
        TabLayout tabDots = rootView.findViewById(R.id.tabDots);

        List<Integer> images = Arrays.asList(
                R.drawable.placeholder1,
                R.drawable.placeholder5,
                R.drawable.placeholder6
        );

        CarouselAdapter adapter = new CarouselAdapter(requireContext(), images);
        viewPager2.setAdapter(adapter);

        new TabLayoutMediator(tabDots, viewPager2, (tab, position) -> {}).attach();

        sliderRunnable = new Runnable() {
            @Override
            public void run() {
                int nextPos = (viewPager2.getCurrentItem() + 1) % images.size();
                viewPager2.setCurrentItem(nextPos, true);
                sliderHandler.postDelayed(this, 3000);
            }
        };
        sliderHandler.postDelayed(sliderRunnable, 3000);

        // 🔹 FAB opens TrackFragment
        FloatingActionButton fabAdd = rootView.findViewById(R.id.fab_add);
        fabAdd.setOnClickListener(v -> {
            FragmentTransaction tx = requireActivity()
                    .getSupportFragmentManager()
                    .beginTransaction();
            tx.replace(R.id.frameLayout, new TrackFragment());
            tx.addToBackStack(null);
            tx.commit();
        });

        // 🔹 Stock Ledger card opens LedgerDialogFragment
        LinearLayout stockLedgerBtn = rootView.findViewById(R.id.stockLedgerBtn);
        stockLedgerBtn.setOnClickListener(v -> {
            LedgerDialogFragment dialog = new LedgerDialogFragment();
            dialog.show(getParentFragmentManager(), "LedgerDialog");
        });

        // 🔹 Calendar TextView click (shows DatePicker, but TextView remains "Calendar")
        calendarBtn = rootView.findViewById(R.id.calendarBtn);
        calendarBtn.setOnClickListener(v -> showDatePicker());

        return rootView;
    }

    private void showDatePicker() {
        final Calendar c = Calendar.getInstance();
        int year = c.get(Calendar.YEAR);
        int month = c.get(Calendar.MONTH);
        int day = c.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(getContext(),
                new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int selectedYear, int selectedMonth, int selectedDay) {
                        // UI remains the same — TextView stays as "Calendar"
                        // Optional: handle the selected date here if needed
                    }
                }, year, month, day);

        datePickerDialog.show();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        sliderHandler.removeCallbacks(sliderRunnable);
    }
}
