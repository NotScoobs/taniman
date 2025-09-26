package com.example.ledger;

import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.Arrays;
import java.util.List;

public class GalleryFragment extends Fragment {

    private RecyclerView recyclerView;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_gallery, container, false);

        recyclerView = view.findViewById(R.id.galleryRecyclerView);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));

        // 🔹 Sample data with correct order (imageUri, datePlanted, cropName, notes, harvestDate)
        List<CropItem> crops = Arrays.asList(
                new CropItem(null, "01/09/2025", "Carrot", "Carrot field", "10/12/2025"),
                new CropItem(null, "05/09/2025", "Sugarcane", "Healthy sugarcane", "20/12/2025")
        );



        recyclerView.setAdapter(new GalleryAdapter(requireContext(), crops));

        return view;
    }
}
