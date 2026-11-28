package com.example.areacalculator;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private static final String[] SHAPES = {
            "Коло", "Квадрат", "Прямокутник", "Трикутник"
    };

    private Spinner spinnerShape;
    private EditText editFirst;

    private EditText editSecond;

    private Button buttonCalculate;
    private TextView textResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spinnerShape = findViewById(R.id.spinnerShape);
        editFirst = findViewById(R.id.editFirst);
        editSecond = findViewById(R.id.editSecond);
        buttonCalculate = findViewById(R.id.buttonCalculate);
        textResult = findViewById(R.id.textResult);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_dropdown_item, SHAPES);
        spinnerShape.setAdapter(adapter);

        spinnerShape.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                updateInputs(position);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        buttonCalculate.setOnClickListener(v -> calculate());
    }

    /** Налаштовує поле вводу залежно від обраної фігури. */
    private void updateInputs(int shape) {
        textResult.setText("");
        editFirst.setText("");
        editSecond.setText("");

        switch (shape) {
            case 0: // коло
                editFirst.setHint("Радіус");
                editSecond.setVisibility(View.GONE);
                break;
            case 1: // квадрат
                editFirst.setHint("Сторона");
                editSecond.setVisibility(View.GONE);
                break;
            case 2: // прямокутник
                editFirst.setHint("Ширина");
                editSecond.setHint("Висота");
                editSecond.setVisibility(View.VISIBLE);
                break;
            case 3: //трикутник
                editFirst.setHint("Основа");
                editSecond.setHint("Висота");
                editSecond.setVisibility(View.VISIBLE);
        }
    }

    private void calculate() {
        int shape = spinnerShape.getSelectedItemPosition();
        boolean needSecond = shape >= 2;

        Double first = parse(editFirst);
        Double second;
        if (needSecond) second = parse(editSecond);
        else second = Double.valueOf(0);

        if (first == null || second == null) {
            textResult.setText("Введіть коректне число");
            return;
        }
        if (first <= 0 || needSecond && second <= 0) {
            textResult.setText("Значення має бути більшим за нуль");
            return;
        }

        double area;
        switch (shape) {
            case 3:
                area = AreaCalculator.triangle(first, second);
                break;
            case 2:
                area = AreaCalculator.rectangle(first, second);
                break;
            case 1:
                area = AreaCalculator.square(first);
                break;
            default:
                area = AreaCalculator.circle(first);
                break;
        }

        textResult.setText(String.format(Locale.getDefault(), "Площа: %.2f", area));
    }

    /** Повертає число з поля або null, якщо введено не число. */
    private Double parse(EditText field) {
        String text = field.getText().toString().trim().replace(',', '.');
        if (text.isEmpty()) {
            return null;
        }
        try {
            return Double.parseDouble(text);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}