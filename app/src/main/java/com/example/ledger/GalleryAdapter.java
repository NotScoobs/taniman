package com.example.ledger;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class GalleryAdapter extends RecyclerView.Adapter<GalleryAdapter.ViewHolder> {

    private final Context context;
    private final List<CropItem> cropList;

    public GalleryAdapter(Context context, List<CropItem> cropList) {
        this.context = context;
        this.cropList = cropList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_crop, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CropItem crop = cropList.get(position);

        // 🔹 Load crop image if available
        Uri imageUri = crop.getImageUri();
        if (imageUri != null) {
            holder.imageCrop.setImageURI(imageUri);
        } else {
            holder.imageCrop.setImageResource(R.drawable.sample_crop);
        }

        holder.itemView.setOnClickListener(v -> showCropDialog(crop, position));
    }

    private void showCropDialog(CropItem crop, int position) {
        View dialogView = LayoutInflater.from(context).inflate(R.layout.dialog_crop_detail, null);

        ImageView image = dialogView.findViewById(R.id.dialogImage);
        TextView name = dialogView.findViewById(R.id.dialogCropName);
        TextView datePlanted = dialogView.findViewById(R.id.dialogDatePlanted);
        TextView harvest = dialogView.findViewById(R.id.dialogHarvestDate);
        TextView notes = dialogView.findViewById(R.id.dialogNotes);

        if (crop.getImageUri() != null) {
            image.setImageURI(crop.getImageUri());
        } else {
            image.setImageResource(R.drawable.sample_crop);
        }

        name.setText(crop.getCropName());
        datePlanted.setText("Date Planted: " + crop.getDatePlanted());
        harvest.setText("Est. Harvest: " + (crop.getHarvestDate() != null ? crop.getHarvestDate() : "N/A"));
        notes.setText(crop.getNotes());

        new AlertDialog.Builder(context)
                .setView(dialogView)
                .setPositiveButton("Edit", (dialog, which) -> showEditDialog(crop, position))
                .setNegativeButton("Delete", (dialog, which) -> {
                    dialog.dismiss(); // this will close only the confirmation dialog

    })
                .setNeutralButton("Close", null)
                .show();
    }

    private void showEditDialog(CropItem crop, int position) {
        View editView = LayoutInflater.from(context).inflate(R.layout.dialog_edit_crop, null);

        EditText editName = editView.findViewById(R.id.editCropName);
        EditText editNotes = editView.findViewById(R.id.editNotes);
        EditText editHarvest = editView.findViewById(R.id.editHarvestDate);

        editName.setText(crop.getCropName());
        editNotes.setText(crop.getNotes());
        editHarvest.setText(crop.getHarvestDate());

        new AlertDialog.Builder(context)
                .setTitle("Edit Crop")
                .setView(editView)
                .setPositiveButton("Save", (dialog, which) -> {
                    crop.setCropName(editName.getText().toString());
                    crop.setNotes(editNotes.getText().toString());
                    crop.setHarvestDate(editHarvest.getText().toString());
                    notifyItemChanged(position);
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    @Override
    public int getItemCount() {
        return cropList.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imageCrop;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imageCrop = itemView.findViewById(R.id.imageCrop);
        }
    }
}
