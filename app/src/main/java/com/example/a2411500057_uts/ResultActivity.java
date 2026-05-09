package com.example.a2411500057_uts;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        TextView txtResult = findViewById(R.id.txtResult);

        String name = getIntent().getStringExtra("name");
        String email = getIntent().getStringExtra("email");
        String quantity = getIntent().getStringExtra("quantity");
        String coffee = getIntent().getStringExtra("coffee");
        String size = getIntent().getStringExtra("size");
        String additional = getIntent().getStringExtra("additional");

        String result =
                "👤 Nama : " + name +
                        "\n📧 Email : " + email +
                        "\n☕ Kopi : " + coffee +
                        "\n📏 Ukuran : " + size +
                        "\n🛒 Jumlah : " + quantity +
                        "\n✨ Additional : " + additional;
        txtResult.setText(result);

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainer, new InfoFragment())
                .commit();
    }
}