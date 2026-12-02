package com.example.ordersystemnu_cantero;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class DashboardActivity extends AppCompatActivity {

    private FloatingActionButton addbtn1, addbtn2, addbtn3, addbtn4, addbtn5;
    private Button viewOrderBtn;
    private TextView tvWelcome;

    // Preserves selection order and stores how many times each food was tapped
    private final LinkedHashMap<String, Integer> orderQuantities = new LinkedHashMap<>();
    private final HashMap<String, Double> itemPrices = new HashMap<>();
    private String username = "student";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        String passedUsername = getIntent().getStringExtra("username");
        if (passedUsername != null && !passedUsername.isEmpty()) {
            username = passedUsername;
        }

        tvWelcome = findViewById(R.id.textView3);
        tvWelcome.setText("Welcome, " + capitalize(username) + "!");

        addbtn1 = findViewById(R.id.addbtn1);
        addbtn2 = findViewById(R.id.addbtn2);
        addbtn3 = findViewById(R.id.addbtn3);
        addbtn4 = findViewById(R.id.addbtn4);
        addbtn5 = findViewById(R.id.addbtn5);
        viewOrderBtn = findViewById(R.id.viewOrderBtn);

        addbtn1.setOnClickListener(v -> addItem("Strawberry", 40.00));
        addbtn2.setOnClickListener(v -> addItem("Rose Delight", 40.00));
        addbtn3.setOnClickListener(v -> addItem("Pink Velvet", 40.00));
        addbtn4.setOnClickListener(v -> addItem("Berry Cloud", 40.00));
        addbtn5.setOnClickListener(v -> addItem("Raspberry", 40.00));

        viewOrderBtn.setOnClickListener(v -> {
            if (orderQuantities.isEmpty()) {
                Toast.makeText(
                        DashboardActivity.this,
                        "Please tap '+' on a food item first!",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            ArrayList<String> summaryLines = new ArrayList<>();
            double grandTotal = 0.0;

            for (Map.Entry<String, Integer> entry : orderQuantities.entrySet()) {
                String name = entry.getKey();
                int qty = entry.getValue();
                double unitPrice = itemPrices.get(name);
                double lineTotal = qty * unitPrice;
                grandTotal += lineTotal;

                summaryLines.add(
                        qty + "x " + name + " — ₱" + String.format("%.2f", lineTotal)
                );
            }

            Intent intent = new Intent(DashboardActivity.this, OrderActivity.class);
            intent.putExtra("username", username);
            intent.putStringArrayListExtra("orderLines", summaryLines);
            intent.putExtra("totalPrice", grandTotal);
            startActivity(intent);
        });
    }

    private void addItem(String name, double price) {
        int currentQty = orderQuantities.containsKey(name) ? orderQuantities.get(name) : 0;
        int newQty = currentQty + 1;

        orderQuantities.put(name, newQty);
        itemPrices.put(name, price);

        Toast.makeText(
                this,
                newQty + "x " + name + " added (₱" + String.format("%.2f", price * newQty) + ")",
                Toast.LENGTH_SHORT
        ).show();
    }

    private String capitalize(String text) {
        if (text == null || text.isEmpty()) return text;
        return text.substring(0, 1).toUpperCase() + text.substring(1);
    }
}