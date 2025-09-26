package com.example.ledger;

import java.util.ArrayList;
import java.util.List;

public class GalleryData {
    private static final List<CropItem> crops = new ArrayList<>();

    // Add new crop
    public static void addCrop(CropItem crop) {
        crops.add(crop);
    }

    // Get all crops
    public static List<CropItem> getCrops() {
        return new ArrayList<>(crops); // return copy to avoid direct modification
    }

    // Optional: Clear all crops (if needed later)
    public static void clearCrops() {
        crops.clear();
    }
}
