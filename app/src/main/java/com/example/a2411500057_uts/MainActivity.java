package com.example.a2411500057_uts;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText edtName, edtEmail, edtQuantity;
    Spinner spinnerCoffee;
    RadioGroup radioGroupSize;
    CheckBox cbSugar, cbIce;
    Button btnOrder, btnShare;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtName = findViewById(R.id.edtName);
        edtEmail = findViewById(R.id.edtEmail);
        edtQuantity = findViewById(R.id.edtQuantity);
        spinnerCoffee = findViewById(R.id.spinnerCoffee);
        radioGroupSize = findViewById(R.id.radioGroupSize);
        cbSugar = findViewById(R.id.cbSugar);
        cbIce = findViewById(R.id.cbIce);
        btnOrder = findViewById(R.id.btnOrder);
        btnShare = findViewById(R.id.btnShare);

        String[] coffeeList = {
                "Pilih Jenis Kopi",
                "Americano",
                "Latte",
                "Cappuccino"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                coffeeList
        );

        spinnerCoffee.setAdapter(adapter);

        SharedPreferences sharedPreferences = getSharedPreferences("CoffeeData", MODE_PRIVATE);

        edtName.setText(sharedPreferences.getString("name", ""));
        edtEmail.setText(sharedPreferences.getString("email", ""));

        btnOrder.setOnClickListener(view -> {

            String name = edtName.getText().toString();
            String email = edtEmail.getText().toString();
            String quantity = edtQuantity.getText().toString();
            String coffee = spinnerCoffee.getSelectedItem().toString();

            if (name.isEmpty()) {
                edtName.setError("Nama wajib diisi");
                return;
            }

            if (email.isEmpty() || !email.contains("@")) {
                edtEmail.setError("Email tidak valid");
                return;
            }

            if (quantity.isEmpty()) {
                edtQuantity.setError("Jumlah wajib diisi");
                return;
            }

            if (spinnerCoffee.getSelectedItemPosition() == 0) {
                Toast.makeText(this,
                        "Pilih jenis kopi terlebih dahulu",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            if (radioGroupSize.getCheckedRadioButtonId() == -1) {
                Toast.makeText(this,
                        "Pilih ukuran kopi",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            int selectedId = radioGroupSize.getCheckedRadioButtonId();
            RadioButton radioButton = findViewById(selectedId);
            String size = radioButton.getText().toString();

            String additional = "";

            if (cbSugar.isChecked()) {
                additional += "Extra Sugar ";
            }

            if (cbIce.isChecked()) {
                additional += "Extra Ice";
            }

            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString("name", name);
            editor.putString("email", email);
            editor.apply();

            Intent intent = new Intent(MainActivity.this, ResultActivity.class);

            intent.putExtra("name", name);
            intent.putExtra("email", email);
            intent.putExtra("quantity", quantity);
            intent.putExtra("coffee", coffee);
            intent.putExtra("size", size);
            intent.putExtra("additional", additional);

            startActivity(intent);
        });

        btnShare.setOnClickListener(view -> {

            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT,
                    "Saya sedang memesan kopi di aplikasi Coffee Order");

            startActivity(Intent.createChooser(shareIntent, "Share via"));
        });
    }
}