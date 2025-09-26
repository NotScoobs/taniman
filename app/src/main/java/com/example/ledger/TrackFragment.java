package com.example.ledger;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.CalendarView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.fragment.app.Fragment;

import java.util.Calendar;

import static android.app.Activity.RESULT_OK;

public class TrackFragment extends Fragment {

    private ImageView imageView;
    private EditText editTextDatePlanted, editTextNotes;
    private AutoCompleteTextView dropdownCrops;
    private Button buttonSave, buttonCancel;
    private CalendarView calendarView;
    private FrameLayout uploadImageContainer;
    private LinearLayout addLedgerBox; // ✅ New

    private Uri selectedImageUri;

    private ActivityResultLauncher<Intent> imagePickerLauncher;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_track, container, false);

        // Bind UI
        imageView = view.findViewById(R.id.imageView);
        uploadImageContainer = view.findViewById(R.id.uploadImageContainer);
        editTextDatePlanted = view.findViewById(R.id.editTextDatePlanted);
        editTextNotes = view.findViewById(R.id.editTextNotes);
        dropdownCrops = view.findViewById(R.id.dropdownCrops);
        buttonSave = view.findViewById(R.id.buttonSave);
        buttonCancel = view.findViewById(R.id.buttonCancel);
        calendarView = view.findViewById(R.id.calendarView);
        addLedgerBox = view.findViewById(R.id.addLedgerBox); // ✅ New

        // Date picker
        editTextDatePlanted.setOnClickListener(v -> showDatePicker());

        // Dropdown crops
        String[] crops = {"Rice", "Corn", "Tomato", "Eggplant", "Cabbage", "Carrot", "Sugarcane"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_dropdown_item_1line,
                crops
        );
        dropdownCrops.setAdapter(adapter);

        // Register image picker
        imagePickerLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        selectedImageUri = result.getData().getData();
                        if (selectedImageUri != null) {
                            imageView.setImageURI(selectedImageUri); // Show chosen image
                        }
                    }
                });

        // Upload image action
        uploadImageContainer.setOnClickListener(v -> openImagePicker());

        // Save crop
        buttonSave.setOnClickListener(v -> saveCrop());

        // Cancel crop
        buttonCancel.setOnClickListener(v -> clearInputs());

        // ✅ Open Ledger Dialog
        addLedgerBox.setOnClickListener(v -> {
            LedgerDialogFragment dialog = new LedgerDialogFragment();
            dialog.show(getParentFragmentManager(), "LedgerDialog");
        });

        return view;
    }

    private void openImagePicker() {
        Intent intent = new Intent(Intent.ACTION_PICK);
        intent.setType("image/*");
        imagePickerLauncher.launch(intent);
    }

    private void showDatePicker() {
        final Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        new DatePickerDialog(requireContext(), (view, y, m, d) -> {
            String date = d + "/" + (m + 1) + "/" + y;
            editTextDatePlanted.setText(date);
        }, year, month, day).show();
    }

    private void saveCrop() {
        String cropName = dropdownCrops.getText().toString();
        String datePlanted = editTextDatePlanted.getText().toString();
        String notes = editTextNotes.getText().toString();

        if (cropName.isEmpty() || datePlanted.isEmpty()) {
            Toast.makeText(getContext(), "Please fill crop and date", Toast.LENGTH_SHORT).show();
            return;
        }

        // Create CropItem with image URI
        CropItem crop = new CropItem(
                selectedImageUri != null ? Uri.parse(selectedImageUri.toString()) : null,
                cropName,
                datePlanted,
                notes,
                null
        );

        // Save globally for Gallery
        GalleryData.addCrop(crop);

        Toast.makeText(getContext(), "Crop saved to Gallery!", Toast.LENGTH_SHORT).show();
        clearInputs();
    }

    private void clearInputs() {
        editTextDatePlanted.setText("");
        dropdownCrops.setText("");
        editTextNotes.setText("");
        imageView.setImageResource(R.drawable.ic_add_photo); // Reset to add-photo icon
        selectedImageUri = null;
    }
}
