package com.example.ledger;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

public class LedgerDialogFragment extends DialogFragment {

    public LedgerDialogFragment() {
        // Required empty constructor
    }

    public static LedgerDialogFragment newInstance() {
        return new LedgerDialogFragment();
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_ledger_dialog, container, false);

        // Close button
        ImageButton btnClose = view.findViewById(R.id.btnClose);
        btnClose.setOnClickListener(v -> dismiss());

        // Save button
        Button saveButton = view.findViewById(R.id.saveButton);
        saveButton.setOnClickListener(v -> {
            Toast.makeText(requireContext(), "Saved", Toast.LENGTH_SHORT).show();
            dismiss(); // Close the dialog
        });

        return view;
    }

    @Override
    public void onStart() {
        super.onStart();
        // Make dialog fullscreen
        if (getDialog() != null && getDialog().getWindow() != null) {
            getDialog().getWindow().setLayout(
                    WindowManager.LayoutParams.MATCH_PARENT,
                    WindowManager.LayoutParams.MATCH_PARENT
            );
        }
    }

    @Override
    public int getTheme() {
        // Fullscreen theme without action bar
        return android.R.style.Theme_Material_Light_NoActionBar_Fullscreen;
    }
}
