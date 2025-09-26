package com.example.ledger;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

import java.util.Calendar;

public class DialogRentalFragment extends DialogFragment {

    private TextView tvKitName, tvKitUses, tvRecommendedCrop, tvKitPrice;
    private Spinner spinnerPickupLGU;
    private EditText etPickupDate, etDuration;
    private Button btnConfirmRental;
    private ImageButton btnClose;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_dialog_rental, container, false);

        // Find views
        tvKitName = view.findViewById(R.id.tvKitName);
        tvKitUses = view.findViewById(R.id.tvKitUses);
        tvRecommendedCrop = view.findViewById(R.id.tvRecommendedCrop);
        tvKitPrice = view.findViewById(R.id.tvKitPrice);
        spinnerPickupLGU = view.findViewById(R.id.spinnerPickupLGU);
        etPickupDate = view.findViewById(R.id.etPickupDate);
        etDuration = view.findViewById(R.id.etDuration);
        btnConfirmRental = view.findViewById(R.id.btnConfirmRental);

        // Close button
        btnClose = view.findViewById(R.id.btnClose);
        btnClose.setOnClickListener(v -> dismiss());

        // Retrieve kit details from arguments
        if (getArguments() != null) {
            tvKitName.setText(getArguments().getString("kitName"));
            tvKitUses.setText(getArguments().getString("kitUses"));
            tvRecommendedCrop.setText(getArguments().getString("kitRecommended"));
            tvKitPrice.setText(getArguments().getString("kitPrice"));
        }

        // LGU and Suggested Pickup Areas
        String[] pickupAreas = {
                "Bacolod City – City Agriculture Office – Bacolod Government Center",
                "Talisay City – City Agriculture Office or City Hall Grounds",
                "Silay City – Silay City Agriculture Office or City Plaza",
                "Bago City – Bago City Agriculture Office near City Hall",
                "Murcia – Murcia Municipal Agriculture Office or Public Market Area",
                "La Carlota City – City Agriculture Office beside City Hall",
                "San Enrique – San Enrique Municipal Hall – Agriculture Desk",
                "Hinigaran – Municipal Agriculture Office or Barangay Multi-purpose Hall",
                "Himamaylan – Himamaylan Agriculture Office (near City Hall)",
                "Kabankalan – City Agriculture Extension Office"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(),
                android.R.layout.simple_spinner_item, pickupAreas);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerPickupLGU.setAdapter(adapter);

        // Date picker for Pickup Date
        etPickupDate.setOnClickListener(v -> {
            final Calendar c = Calendar.getInstance();
            int year = c.get(Calendar.YEAR);
            int month = c.get(Calendar.MONTH);
            int day = c.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePickerDialog = new DatePickerDialog(requireContext(),
                    (view1, selectedYear, selectedMonth, selectedDay) -> {
                        String date = selectedDay + "/" + (selectedMonth + 1) + "/" + selectedYear;
                        etPickupDate.setText(date);
                    }, year, month, day);
            datePickerDialog.show();
        });

        // Confirm button logic
        btnConfirmRental.setOnClickListener(v -> {
            String selectedLGU = spinnerPickupLGU.getSelectedItem().toString();
            String pickupDate = etPickupDate.getText().toString();
            String duration = etDuration.getText().toString();

            // Simple validation
            if (pickupDate.isEmpty() || duration.isEmpty()) {
                if (pickupDate.isEmpty()) etPickupDate.setError("Select a pickup date");
                if (duration.isEmpty()) etDuration.setError("Enter number of days");
                return;
            }

            // Mock data / calculation
            String kitName = tvKitName.getText().toString();
            double kitPrice = 0;
            try {
                kitPrice = Double.parseDouble(tvKitPrice.getText().toString().replaceAll("[^0-9.]", ""));
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
            double totalPrice = kitPrice * Integer.parseInt(duration);

            // --- Update the persistent panel in MainActivity ---
            LinearLayout rentPanel = requireActivity().findViewById(R.id.rentTimelinePanel);
            TextView txtKitName = rentPanel.findViewById(R.id.txtKitName);
            TextView txtTotalPrice = rentPanel.findViewById(R.id.txtTotalPrice);
            TextView txtLGU = rentPanel.findViewById(R.id.txtLGU);
            Button btnReturn = rentPanel.findViewById(R.id.btnReturn);

            txtKitName.setText(kitName);
            txtTotalPrice.setText("Total Price: ₱" + totalPrice);
            txtLGU.setText("LGU to Pick Up / Return: " + selectedLGU);

            // Show panel
            rentPanel.setVisibility(View.VISIBLE);

            // Close the rental dialog
            dismiss();
        });

        return view;
    }
}
