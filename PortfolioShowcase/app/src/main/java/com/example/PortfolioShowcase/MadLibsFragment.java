package com.example.PortfolioShowcase;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

// Story 1 is from https://www.thewordfinder.com/wordlibs/story/28790/
// Story 2 is from https://www.thewordfinder.com/wordlibs/story/5/
// Story 3 is from https://www.thewordfinder.com/wordlibs/story/21498/
public class MadLibsFragment extends Fragment {

    // set your global objects
    private EditText firstTXT, secondTXT, thirdTXT, fourthTXT, fifthTXT, sixthTXT, seventhTXT, eighthTXT, ninthTXT, tenthTXT, eleventhTXT, twelfthTXT;
    private TextView firstView, secondView, thirdView, fourthView, fifthView, sixthView, seventhView, eighthView, ninthView, tenthView, eleventhView, twelfthView, textOUT;
    private Button Story1BTN, Story2BTN, Story3BTN, generateBTN;
    private LinearLayout BTNLayout, inputLayout, firstBox, secondBox, thirdBox, fourthBox, fifthBox, sixthBox, seventhBox, eighthBox, ninthBox, tenthBox, eleventhBox, twelfthBox;

    public static int Story;

    public MadLibsFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_mad_libs, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // link the java objects to widgets using view.findViewById
        firstBox = view.findViewById(R.id.firstBox);
        secondBox = view.findViewById(R.id.secondBox);
        thirdBox = view.findViewById(R.id.thirdBox);
        fourthBox = view.findViewById(R.id.fourthBox);
        fifthBox = view.findViewById(R.id.fifthBox);
        sixthBox = view.findViewById(R.id.sixthBox);
        seventhBox = view.findViewById(R.id.seventhBox);
        eighthBox = view.findViewById(R.id.eighthBox);
        ninthBox = view.findViewById(R.id.ninthBox);
        tenthBox = view.findViewById(R.id.tenthBox);
        eleventhBox = view.findViewById(R.id.eleventhBox);
        twelfthBox = view.findViewById(R.id.twelfthBox);

        firstTXT = view.findViewById(R.id.firstTXT);
        secondTXT = view.findViewById(R.id.secondTXT);
        thirdTXT = view.findViewById(R.id.thirdTXT);
        fourthTXT = view.findViewById(R.id.fourthTXT);
        fifthTXT = view.findViewById(R.id.fifthTXT);
        sixthTXT = view.findViewById(R.id.sixthTXT);
        seventhTXT = view.findViewById(R.id.seventhTXT);
        eighthTXT = view.findViewById(R.id.eighthTXT);
        ninthTXT = view.findViewById(R.id.ninthTXT);
        tenthTXT = view.findViewById(R.id.tenthTXT);
        eleventhTXT = view.findViewById(R.id.eleventhTXT);
        twelfthTXT = view.findViewById(R.id.twelfthTXT);

        firstView = view.findViewById(R.id.firstView);
        secondView = view.findViewById(R.id.secondView);
        thirdView = view.findViewById(R.id.thirdView);
        fourthView = view.findViewById(R.id.fourthView);
        fifthView = view.findViewById(R.id.fifthView);
        sixthView = view.findViewById(R.id.sixthView);
        seventhView = view.findViewById(R.id.seventhView);
        eighthView = view.findViewById(R.id.eighthView);
        ninthView = view.findViewById(R.id.ninthView);
        tenthView = view.findViewById(R.id.tenthView);
        eleventhView = view.findViewById(R.id.eleventhView);
        twelfthView = view.findViewById(R.id.twelfthView);

        textOUT = view.findViewById(R.id.textOUT);

        BTNLayout = view.findViewById(R.id.BTNLayout);
        Story1BTN = view.findViewById(R.id.Story1BTN);
        Story2BTN = view.findViewById(R.id.Story2BTN);
        Story3BTN = view.findViewById(R.id.Story3BTN);
        generateBTN = view.findViewById(R.id.generateBTN);

        inputLayout = view.findViewById(R.id.inputLayout);

        firstBox.setVisibility(GONE);
        secondBox.setVisibility(GONE);
        thirdBox.setVisibility(GONE);
        fourthBox.setVisibility(GONE);
        fifthBox.setVisibility(GONE);
        sixthBox.setVisibility(GONE);
        seventhBox.setVisibility(GONE);
        eighthBox.setVisibility(GONE);
        ninthBox.setVisibility(GONE);
        tenthBox.setVisibility(GONE);
        eleventhBox.setVisibility(GONE);
        twelfthBox.setVisibility(GONE);

        textOUT.setVisibility(GONE);

        // setup onClickListeners
        generateBTN.setOnClickListener(v -> {
            Log.d("generateBTN fired", String.valueOf(firstTXT.getText()));
            String first = String.valueOf(firstTXT.getText());
            String second = String.valueOf(secondTXT.getText());
            String third = String.valueOf(thirdTXT.getText());
            String fourth = String.valueOf(fourthTXT.getText());
            String fifth = String.valueOf(fifthTXT.getText());
            String sixth = String.valueOf(sixthTXT.getText());
            String seventh = String.valueOf(seventhTXT.getText());
            String eighth = String.valueOf(eighthTXT.getText());
            String ninth = String.valueOf(ninthTXT.getText());
            String tenth = String.valueOf(tenthTXT.getText());
            String eleventh = String.valueOf(eleventhTXT.getText());
            String twelfth = String.valueOf(twelfthTXT.getText());
            if (Story == 1) {
                String fullStory = getString(R.string.story_one,
                        first, second, third, fourth, fifth,
                        sixth, seventh, eighth, ninth, tenth
                );
                textOUT.setVisibility(VISIBLE);
                textOUT.setText(fullStory);
            }
            else if (Story == 2) {
                String fullStory = getString(R.string.story_two,
                        first, second, third, fourth, fifth,
                        sixth, seventh, eighth, ninth, tenth, eleventh, twelfth
                );
                textOUT.setVisibility(VISIBLE);
                textOUT.setText(fullStory);
            }
            else if (Story == 3) {
                String fullStory = getString(R.string.story_three,
                        first, second, third, fourth, fifth,
                        sixth, seventh, eighth, ninth
                );
                textOUT.setVisibility(VISIBLE);
                textOUT.setText(fullStory);
            }
        });

        Story1BTN.setOnClickListener(v -> {
            Log.d("Story1BTN fired", "Story: " + Story);
            Story = 1;

            Story1BTN.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#A600CE")));
            Story2BTN.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#FF5722")));
            Story3BTN.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#FF5722")));

            if (inputLayout.getVisibility() == GONE) {
                inputLayout.setVisibility(VISIBLE);
            }
            textOUT.setVisibility(GONE);

            if (BTNLayout.getOrientation() == LinearLayout.VERTICAL) {
                BTNLayout.setOrientation(LinearLayout.HORIZONTAL);

                LinearLayout.LayoutParams params1 = (LinearLayout.LayoutParams) Story1BTN.getLayoutParams();
                params1.width = 0;
                params1.weight = 1.0f;
                Story1BTN.setLayoutParams(params1);

                LinearLayout.LayoutParams params2 = (LinearLayout.LayoutParams) Story2BTN.getLayoutParams();
                params2.width = 0;
                params2.weight = 1.0f;
                Story2BTN.setLayoutParams(params2);

                LinearLayout.LayoutParams params3 = (LinearLayout.LayoutParams) Story3BTN.getLayoutParams();
                params3.width = 0;
                params3.weight = 1.0f;
                Story3BTN.setLayoutParams(params3);
            }

            firstBox.setVisibility(VISIBLE);
            secondBox.setVisibility(VISIBLE);
            thirdBox.setVisibility(VISIBLE);
            fourthBox.setVisibility(VISIBLE);
            fifthBox.setVisibility(VISIBLE);
            sixthBox.setVisibility(VISIBLE);
            seventhBox.setVisibility(VISIBLE);
            eighthBox.setVisibility(VISIBLE);
            ninthBox.setVisibility(VISIBLE);
            tenthBox.setVisibility(VISIBLE);
            eleventhBox.setVisibility(GONE);
            twelfthBox.setVisibility(GONE);

            firstView.setText("Place:");
            firstTXT.setHint("Enter Place:");

            secondView.setText("Verb:");
            secondTXT.setHint("Enter Verb:");

            thirdView.setText("Adjective:");
            thirdTXT.setHint("Enter Adjective:");

            fourthView.setText("Verb:");
            fourthTXT.setHint("Enter Verb:");

            fifthView.setText("Conjunction:");
            fifthTXT.setHint("Enter Conjunction:");

            sixthView.setText("Place:");
            sixthTXT.setHint("Enter Place:");

            seventhView.setText("Conjunction:");
            seventhTXT.setHint("Enter Conjunction:");

            eighthView.setText("Adverb:");
            eighthTXT.setHint("Enter Adverb:");

            ninthView.setText("Conjunction:");
            ninthTXT.setHint("Enter Conjunction:");

            tenthView.setText("Adjective:");
            tenthTXT.setHint("Enter Adjective:");
        });

        Story2BTN.setOnClickListener(v -> {
            Log.d("Story2BTN fired", "Story: " + Story);
            Story = 2;
            if (inputLayout.getVisibility() == GONE) {
                inputLayout.setVisibility(VISIBLE);
            }
            textOUT.setVisibility(GONE);

            Story1BTN.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#FF5722")));
            Story2BTN.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#A600CE")));
            Story3BTN.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#FF5722")));

            if (BTNLayout.getOrientation() == LinearLayout.VERTICAL) {
                BTNLayout.setOrientation(LinearLayout.HORIZONTAL);

                LinearLayout.LayoutParams params1 = (LinearLayout.LayoutParams) Story1BTN.getLayoutParams();
                params1.width = 0;
                params1.weight = 1.0f;
                Story1BTN.setLayoutParams(params1);

                LinearLayout.LayoutParams params2 = (LinearLayout.LayoutParams) Story2BTN.getLayoutParams();
                params2.width = 0;
                params2.weight = 1.0f;
                Story2BTN.setLayoutParams(params2);

                LinearLayout.LayoutParams params3 = (LinearLayout.LayoutParams) Story3BTN.getLayoutParams();
                params3.width = 0;
                params3.weight = 1.0f;
                Story3BTN.setLayoutParams(params3);
            }

            firstBox.setVisibility(VISIBLE);
            secondBox.setVisibility(VISIBLE);
            thirdBox.setVisibility(VISIBLE);
            fourthBox.setVisibility(VISIBLE);
            fifthBox.setVisibility(VISIBLE);
            sixthBox.setVisibility(VISIBLE);
            seventhBox.setVisibility(VISIBLE);
            eighthBox.setVisibility(VISIBLE);
            ninthBox.setVisibility(VISIBLE);
            tenthBox.setVisibility(VISIBLE);
            eleventhBox.setVisibility(VISIBLE);
            twelfthBox.setVisibility(VISIBLE);

            firstView.setText("Noun:");
            firstTXT.setHint("Enter Noun:");

            secondView.setText("Number:");
            secondTXT.setHint("Enter Number:");

            thirdView.setText("Noun:");
            thirdTXT.setHint("Enter Noun:");

            fourthView.setText("Food:");
            fourthTXT.setHint("Enter Food:");

            fifthView.setText("Adjective:");
            fifthTXT.setHint("Enter Adjective:");

            sixthView.setText("Verb:");
            sixthTXT.setHint("Enter Verb:");

            seventhView.setText("Work:");
            seventhTXT.setHint("Enter Work:");

            eighthView.setText("Noun:");
            eighthTXT.setHint("Enter Noun:");

            ninthView.setText("Adjective:");
            ninthTXT.setHint("Enter Adjective:");

            tenthView.setText("Verb:");
            tenthTXT.setHint("Enter Verb:");

            eleventhView.setText("Verb:");
            eleventhTXT.setHint("Enter Verb:");

            twelfthView.setText("Adjective:");
            twelfthTXT.setHint("Enter Adjective:");
        });

        Story3BTN.setOnClickListener(v -> {
            Log.d("Story3BTN fired", "Story: " + Story);
            Story = 3;
            if (inputLayout.getVisibility() == GONE) {
                inputLayout.setVisibility(VISIBLE);
            }
            textOUT.setVisibility(GONE);

            Story1BTN.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#FF5722")));
            Story2BTN.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#FF5722")));
            Story3BTN.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#A600CE")));

            if (BTNLayout.getOrientation() == LinearLayout.VERTICAL) {
                BTNLayout.setOrientation(LinearLayout.HORIZONTAL);

                LinearLayout.LayoutParams params1 = (LinearLayout.LayoutParams) Story1BTN.getLayoutParams();
                params1.width = 0;
                params1.weight = 1.0f;
                Story1BTN.setLayoutParams(params1);

                LinearLayout.LayoutParams params2 = (LinearLayout.LayoutParams) Story2BTN.getLayoutParams();
                params2.width = 0;
                params2.weight = 1.0f;
                Story2BTN.setLayoutParams(params2);

                LinearLayout.LayoutParams params3 = (LinearLayout.LayoutParams) Story3BTN.getLayoutParams();
                params3.width = 0;
                params3.weight = 1.0f;
                Story3BTN.setLayoutParams(params3);
            }

            firstBox.setVisibility(VISIBLE);
            secondBox.setVisibility(VISIBLE);
            thirdBox.setVisibility(VISIBLE);
            fourthBox.setVisibility(VISIBLE);
            fifthBox.setVisibility(VISIBLE);
            sixthBox.setVisibility(VISIBLE);
            seventhBox.setVisibility(VISIBLE);
            eighthBox.setVisibility(VISIBLE);
            ninthBox.setVisibility(VISIBLE);
            tenthBox.setVisibility(GONE);
            eleventhBox.setVisibility(GONE);
            twelfthBox.setVisibility(GONE);

            firstView.setText("Adjective:");
            firstTXT.setHint("Enter Adjective:");

            secondView.setText("Name:");
            secondTXT.setHint("Enter Name:");

            thirdView.setText("Country:");
            thirdTXT.setHint("Enter Country:");

            fourthView.setText("Kingdom Name:");
            fourthTXT.setHint("Enter Kingdom Name:");

            fifthView.setText("Noun:");
            fifthTXT.setHint("Enter Noun:");

            sixthView.setText("Verb:");
            sixthTXT.setHint("Enter Verb:");

            seventhView.setText("Color:");
            seventhTXT.setHint("Enter Color:");

            eighthView.setText("Noun:");
            eighthTXT.setHint("Enter Noun:");

            ninthView.setText("Plural Verb:");
            ninthTXT.setHint("Enter Plural Verb:");
        });
    }
}
