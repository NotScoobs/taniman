package com.example.ledger;

import android.net.Uri;

public class CropItem {
    private Uri imageUri;
    private String datePlanted;
    private String cropName;
    private String notes;
    private String harvestDate;

    public CropItem(Uri imageUri, String datePlanted, String cropName, String notes, String harvestDate) {
        this.imageUri = imageUri;
        this.datePlanted = datePlanted;
        this.cropName = cropName;
        this.notes = notes;
        this.harvestDate = harvestDate;
    }

    public Uri getImageUri() { return imageUri; }
    public String getDatePlanted() { return datePlanted; }
    public String getCropName() { return cropName; }
    public String getNotes() { return notes; }
    public String getHarvestDate() { return harvestDate; }

    // 🔹 New Setters for Editing
    public void setImageUri(Uri imageUri) { this.imageUri = imageUri; }
    public void setCropName(String cropName) { this.cropName = cropName; }
    public void setNotes(String notes) { this.notes = notes; }
    public void setHarvestDate(String harvestDate) { this.harvestDate = harvestDate; }
}
