package com.example.formativauno;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

public class MainActivity extends AppCompatActivity {

    EditText edtv1, edtv2;
    AppCompatButton btnSubmit;
    TextView txtResult;
    Spinner spinnerOperation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtv1 = findViewById(R.id.edtv1);
        edtv2 = findViewById(R.id.edtv2);
        btnSubmit = findViewById(R.id.btnSubmit);
        txtResult = findViewById(R.id.txtResult);
        spinnerOperation = findViewById(R.id.spinnerOperation);

        String[] operations = {"+", "-", "×", "÷"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                operations
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerOperation.setAdapter(adapter);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (edtv1.getText().toString().isEmpty() || edtv2.getText().toString().isEmpty()) {
                    Toast.makeText(MainActivity.this, "Al menos un campo debe estar lleno", Toast.LENGTH_LONG).show();
                } else {
                    int num1 = Integer.parseInt(edtv1.getText().toString());
                    int num2 = Integer.parseInt(edtv2.getText().toString());

                    String op = spinnerOperation.getSelectedItem().toString();
                    int result = 0;

                    switch (op) {
                        case "+":
                            result = num1 + num2;
                            break;
                        case "-":
                            result = num1 - num2;
                            break;
                        case "×":
                            result = num1 * num2;
                            break;
                        case "÷":
                            if (num2 != 0) {
                                result = num1 / num2;
                            } else {
                                Toast.makeText(MainActivity.this, "No se puede dividir por 0", Toast.LENGTH_LONG).show();
                                return;
                            }
                            break;
                    }

                    txtResult.setText(String.valueOf(result));
                }
            }
        });
    }
}
