package com.example.PortfolioShowcase;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.Random;

public class SciFiNameFragment extends Fragment {

    // set your global objects
    private EditText firstTXT, lastTXT, cityTXT, schoolTXT, petFoodTXT, sibCharTXT;
    private TextView numsOUT, textOUT;
    private Button generateBTN;

    public SciFiNameFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_sci_fi_name, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // link the java objects to widgets using view.findViewById
        firstTXT = view.findViewById(R.id.firstTXT);
        lastTXT = view.findViewById(R.id.lastTXT);
        cityTXT = view.findViewById(R.id.cityTXT);
        schoolTXT = view.findViewById(R.id.schoolTXT);
        petFoodTXT = view.findViewById(R.id.petFoodTXT);
        sibCharTXT = view.findViewById(R.id.sibCharTXT);
        numsOUT = view.findViewById(R.id.numsOut);
        textOUT = view.findViewById(R.id.textOUT);

        generateBTN = view.findViewById(R.id.generateBTN);

        // set up onClickListeners
        generateBTN.setOnClickListener(v -> {
            Random randy = new Random();
            Log.d("generateBTN fired", String.valueOf(firstTXT.getText()));
            String first = String.valueOf(firstTXT.getText());
            String last = String.valueOf(lastTXT.getText());
            String city = String.valueOf(cityTXT.getText());
            String school = String.valueOf(schoolTXT.getText());
            String petOrFood = String.valueOf(petFoodTXT.getText());
            String siblingOrChar = String.valueOf(sibCharTXT.getText());

            if (first.length() < 2 || city.length() < 2 || school.length() < 2 || petOrFood.length() < 2 || siblingOrChar.length() < 2) {
                textOUT.setText("Please enter longer inputs in all fields!");
                return;
            }

            int firstIndex = randy.nextInt(((int) (first.length() / 1.5)) + 1);
            int cityIndex = randy.nextInt(((int) (city.length() / 1.5)) + 1);
            int schoolIndex = randy.nextInt(((int) (school.length() / 1.5)) + 1);
            int petfoodIndex = randy.nextInt(((int) (petOrFood.length() / 1.5)) + 1);
            int sibcharIndex = randy.nextInt(((int) (siblingOrChar.length() / 1.5)) + 1);

            String firstsub = first.substring(0, firstIndex);
            String lastsub = last.substring(firstIndex);
            String citysub = city.substring(0, cityIndex);
            String schoolsub = school.substring(0, schoolIndex);
            String petfoodsub = petOrFood.substring(0, petfoodIndex);
            String sibcharsub = siblingOrChar.substring(sibcharIndex);

            String SciFiFirst = firstsub + lastsub;
            String SciFiLast = citysub + schoolsub;
            String SciFiOrigin = petfoodsub + sibcharsub;

            numsOUT.setText(firstIndex + " " + cityIndex + " " + schoolIndex + " " + petfoodIndex + " " + sibcharIndex);
            textOUT.setText("Howdy " + SciFiFirst + " " + SciFiLast + " from the planet " + SciFiOrigin);
        });
    }
}
