package com.example.agecalculator;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.text.InputType;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText dateInput;
    private Button calculateButton;
    private TextView resultText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dateInput = findViewById(R.id.dateInput);
        calculateButton = findViewById(R.id.calculateButton);
        resultText = findViewById(R.id.resultText);

        dateInput.setInputType(InputType.TYPE_NULL);
        dateInput.setOnClickListener(v -> showDatePicker());
        calculateButton.setOnClickListener(v -> calculateDetailedAge());
    }

    private void showDatePicker() {
        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        new DatePickerDialog(
                this,
                (view, selectedYear, selectedMonth, selectedDay) -> {
                    String formatted = String.format(
                            Locale.getDefault(), "%02d/%02d/%04d",
                            selectedDay, selectedMonth + 1, selectedYear
                    );
                    dateInput.setText(formatted);
                },
                year, month, day
        ).show();
    }

    private void calculateDetailedAge() {
        String dobString = dateInput.getText().toString().trim();
        if (dobString.isEmpty()) {
            resultText.setText("Please select date");
            return;
        }

        try {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
            sdf.setLenient(false);
            Date birthDate = sdf.parse(dobString);

            Calendar dob = Calendar.getInstance();
            dob.setTime(birthDate);

            Calendar today = Calendar.getInstance();

            int years = today.get(Calendar.YEAR) - dob.get(Calendar.YEAR);
            int months = today.get(Calendar.MONTH) - dob.get(Calendar.MONTH);
            int days = today.get(Calendar.DAY_OF_MONTH) - dob.get(Calendar.DAY_OF_MONTH);

            if (days < 0) {
                months--;
                Calendar temp = (Calendar) dob.clone();
                temp.add(Calendar.YEAR, years);
                temp.add(Calendar.MONTH, months);
                int maxDay = temp.getActualMaximum(Calendar.DAY_OF_MONTH);
                days += maxDay;
            }

            if (months < 0) {
                years--;
                months += 12;
            }

            String result = "Age: " + years + " years, " + months + " months, " + days + " days";
            resultText.setText(result);

        } catch (Exception e) {
            resultText.setText("Invalid Date Format");
        }
    }
}