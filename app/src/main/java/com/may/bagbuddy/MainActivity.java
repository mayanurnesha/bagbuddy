package com.may.bagbuddy;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import java.util.Locale;

public class MainActivity extends Activity {

    // Input components
    EditText etWeight, etRate;
    RadioGroup rgClass;

    // Buttons
    Button btnCalculate, btnReset, btnShare, btnAbout;

    // Output components
    TextView tvExcess, tvCharge, tvTotal;
    LinearLayout resultCard;

    // Replace this with your actual published website URL later
    private static final String APP_URL =
            "https://github.com/mayanurnesha/bagbuddy";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Connect XML components
        etWeight = findViewById(R.id.etWeight);
        etRate = findViewById(R.id.etRate);

        rgClass = findViewById(R.id.rgClass);

        btnCalculate = findViewById(R.id.btnCalculate);
        btnReset = findViewById(R.id.btnReset);
        btnShare = findViewById(R.id.btnShare);
        btnAbout = findViewById(R.id.btnAbout);

        tvExcess = findViewById(R.id.tvExcess);
        tvCharge = findViewById(R.id.tvCharge);
        tvTotal = findViewById(R.id.tvTotal);

        resultCard = findViewById(R.id.resultCard);

        // Calculate button
        btnCalculate.setOnClickListener(v -> calculateFee());

        // Reset button
        btnReset.setOnClickListener(v -> resetCalculator());

        // About button
        btnAbout.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    AboutActivity.class
            );
            startActivity(intent);
        });

        // Share button
        btnShare.setOnClickListener(v -> shareApplication());
    }

    private void calculateFee() {

        // Get user input
        String weightInput = etWeight.getText().toString().trim();
        String rateInput = etRate.getText().toString().trim();

        // Validate empty weight
        if (weightInput.isEmpty()) {
            etWeight.setError("Please enter baggage weight");
            etWeight.requestFocus();
            resultCard.setVisibility(View.GONE);
            return;
        }

        // Validate empty rate
        if (rateInput.isEmpty()) {
            etRate.setError("Please enter excess baggage rate");
            etRate.requestFocus();
            resultCard.setVisibility(View.GONE);
            return;
        }

        double weight;
        double rate;

        try {
            weight = Double.parseDouble(weightInput);
            rate = Double.parseDouble(rateInput);

        } catch (NumberFormatException e) {

            Toast.makeText(
                    this,
                    "Please enter valid numbers.",
                    Toast.LENGTH_SHORT
            ).show();

            resultCard.setVisibility(View.GONE);
            return;
        }

        // Validate negative values and invalid numbers
        if (Double.isNaN(weight) ||
                Double.isInfinite(weight) ||
                weight < 0) {
            etWeight.setError("Weight cannot be negative");
            etWeight.requestFocus();
            resultCard.setVisibility(View.GONE);
            return;
        }

        if (!Double.isFinite(rate) || rate < 0) {
            etRate.setError("Rate cannot be negative");
            etRate.requestFocus();
            resultCard.setVisibility(View.GONE);
            return;
        }

        // Determine ticket class allowance
        double allowance;

        int selectedClass = rgClass.getCheckedRadioButtonId();

        if (selectedClass == R.id.rbBusiness) {
            allowance = 40.0;
        } else {
            allowance = 20.0;
        }

        // Calculate excess baggage weight
        double excessWeight = Math.max(
                weight - allowance,
                0.0
        );

        // Calculate excess baggage charge
        double excessCharge = excessWeight * rate;

        // Calculate 8% service tax
        double serviceTax = excessCharge * 0.08;

        // Calculate total amount payable
        double totalAmount = excessCharge + serviceTax;

        // Display three required outputs
        tvExcess.setText(
                String.format(
                        Locale.US,
                        "%.2f kg",
                        excessWeight
                )
        );

        tvCharge.setText(
                String.format(
                        Locale.US,
                        "RM %.2f",
                        excessCharge
                )
        );

        tvTotal.setText(
                String.format(
                        Locale.US,
                        "RM %.2f",
                        totalAmount
                )
        );

        // Show results
        resultCard.setVisibility(View.VISIBLE);

        Toast.makeText(
                this,
                "Calculation completed successfully!",
                Toast.LENGTH_SHORT
        ).show();
    }

    private void resetCalculator() {

        etWeight.setText("");
        etRate.setText("");

        rgClass.check(R.id.rbEconomy);

        resultCard.setVisibility(View.GONE);

        etWeight.setError(null);
        etRate.setError(null);

        Toast.makeText(
                this,
                "Calculator has been reset.",
                Toast.LENGTH_SHORT
        ).show();
    }

    private void shareApplication() {

        Intent shareIntent = new Intent(
                Intent.ACTION_SEND
        );

        shareIntent.setType("text/plain");

        shareIntent.putExtra(
                Intent.EXTRA_SUBJECT,
                "Check out BagBuddy!"
        );

        shareIntent.putExtra(
                Intent.EXTRA_TEXT,
                "Planning your next flight? Check your "
                        + "excess baggage fees with BagBuddy!\n\n"
                        + APP_URL
        );

        startActivity(
                Intent.createChooser(
                        shareIntent,
                        "Share BagBuddy"
                )
        );
    }
}
