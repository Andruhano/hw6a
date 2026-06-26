package com.example.myapplication6a;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONObject;

public class MainActivity extends AppCompatActivity {

    TextView txtResult;
    Button btnLoad;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtResult = findViewById(R.id.txtResult);
        btnLoad = findViewById(R.id.btnLoad);

        btnLoad.setOnClickListener(v -> loadRates());
    }

    private void loadRates() {

        String url = "https://open.er-api.com/v6/latest/UAH";

        RequestQueue queue = Volley.newRequestQueue(this);

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.GET,
                url,
                null,

                response -> {

                    try {

                        JSONObject rates = response.getJSONObject("rates");

                        double usd = 1 / rates.getDouble("USD");
                        double eur = 1 / rates.getDouble("EUR");
                        double gbp = 1 / rates.getDouble("GBP");

                        txtResult.setText(
                                "1 USD = " + String.format("%.2f", usd) + " UAH\n\n" +
                                        "1 EUR = " + String.format("%.2f", eur) + " UAH\n\n" +
                                        "1 GBP = " + String.format("%.2f", gbp) + " UAH"
                        );

                    } catch (Exception e) {

                        txtResult.setText(e.getMessage());

                    }

                },

                error -> txtResult.setText(error.toString())

        );

        queue.add(request);

    }
}