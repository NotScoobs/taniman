package com.example.ledger;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.fragment.app.Fragment;

public class PestFragment extends Fragment {

    public PestFragment() {
        // Required empty constructor
    }

    public static PestFragment newInstance() {
        return new PestFragment();
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_pest, container, false);

        // Basic Manual Spraying Kit
        Button btnRentBasic = view.findViewById(R.id.btnRentBasic);
        btnRentBasic.setOnClickListener(v -> openRentalDialog(
                "Basic Manual Spraying Kit",
                "Use: General-purpose for small-scale farms\nIncludes: 16L sprayer, nozzles, gloves and goggles, guide sheet",
                "Recommended: Rice, vegetables, backyard",
                "Cost: ₱50–₱100/day"
        ));

        // Rice Pest Action Kit
        Button btnRentRice = view.findViewById(R.id.btnRentRice);
        btnRentRice.setOnClickListener(v -> openRentalDialog(
                "Rice Pest Action Kit",
                "Use: Targeted for rice stem borers and rice bugs\nIncludes: Specific pesticide mix, sprayer, rice pest guide",
                "Recommended: Rice fields only",
                "Cost: ₱120/day"
        ));

        // Vegetable Pest Defense Kit
        Button btnRentVeggie = view.findViewById(R.id.btnRentVeggie);
        btnRentVeggie.setOnClickListener(v -> openRentalDialog(
                "Vegetable Pest Defense Kit",
                "Use: Caterpillars, aphids, mites in veggies\nIncludes: Organic pesticide options, gloves, application guide",
                "Recommended: Tomatoes, leafy greens, eggplants",
                "Cost: ₱100/day"
        ));

        // Post-Harvest Storage Kit
        Button btnRentStorage = view.findViewById(R.id.btnRentStorage);
        btnRentStorage.setOnClickListener(v -> openRentalDialog(
                "Post-Harvest Storage Kit",
                "Use: Pest prevention during storage\nIncludes: Safe storage bins, insect strips, sealing tools",
                "Recommended: Corn, rice grains, beans",
                "Cost: ₱150/day"
        ));

        // Fall Armyworm Emergency Kit
        Button btnRentArmyworm = view.findViewById(R.id.btnRentArmyworm);
        btnRentArmyworm.setOnClickListener(v -> openRentalDialog(
                "Fall Armyworm Emergency Kit",
                "Use: Immediate response to infestations\nIncludes: Potent pesticide, protective gear, deployment guide",
                "Recommended: Corn, maize, emergency containment",
                "Cost: ₱200/day"
        ));

        // Smart Weather-Linked Kit
        Button btnRentSmart = view.findViewById(R.id.btnRentSmart);
        btnRentSmart.setOnClickListener(v -> openRentalDialog(
                "Smart Weather-Linked Kit",
                "Use: Adaptive spraying based on local weather\nIncludes: Weather monitor, sensors, automated sprayer",
                "Recommended: Farms with changing climate zones",
                "Cost: ₱300/day"
        ));

        return view;
    }

    private void openRentalDialog(String kitName, String kitUses, String kitRecommended, String kitPrice) {
        DialogRentalFragment dialog = new DialogRentalFragment();
        Bundle args = new Bundle();
        args.putString("kitName", "Kit Name: " + kitName);
        args.putString("kitUses", kitUses);
        args.putString("kitRecommended", kitRecommended);
        args.putString("kitPrice", kitPrice);
        dialog.setArguments(args);
        dialog.show(getParentFragmentManager(), "DialogRentalFragment");
    }
}
