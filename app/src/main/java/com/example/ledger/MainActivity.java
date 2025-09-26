package com.example.ledger;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.example.ledger.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());


        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.frameLayout, new HomeFragment())
                    .commit();
        }

        // Bottom navigation listener
        binding.bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();

            if (itemId == R.id.home) {
                replaceFragment(new HomeFragment());
            } else if (itemId == R.id.track) {
                replaceFragment(new TrackFragment());
            } else if (itemId == R.id.pest) {
                replaceFragment(new PestFragment());
            }  else if (itemId == R.id.gallery) {
                replaceFragment(new GalleryFragment());
            }  else if (itemId == R.id.profile) {
                replaceFragment(new ProfileFragment());
            }

            return true;
        });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        LinearLayout rentPanel = binding.rentTimelinePanel;
        LinearLayout rentContent = findViewById(R.id.rentTimelineContent);
        ImageButton btnToggle = rentPanel.findViewById(R.id.btnTogglePanel);

        // Toggle expand/collapse
        btnToggle.setOnClickListener(v -> {
            if (rentContent.getVisibility() == View.VISIBLE) {
                rentContent.setVisibility(View.GONE);
                btnToggle.setImageResource(R.drawable.up_arrow_1_svgrepo_com);
            } else {
                rentContent.setVisibility(View.VISIBLE);
                btnToggle.setImageResource(R.drawable.arrow_down_svgrepo_com);
            }
        });


        Button btnReturn = rentPanel.findViewById(R.id.btnReturn);
        btnReturn.setOnClickListener(v -> {
            rentPanel.setVisibility(View.GONE);
        });

    }

    private void replaceFragment(Fragment fragment) {
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
        fragmentTransaction.replace(R.id.frameLayout, fragment);
        fragmentTransaction.commit();
    }
}
