package com.example.ordersystemnu_cantero;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class OrderActivity extends AppCompatActivity {

    private TextView tvOrderCustomer, tvSelectedFood, tvSelectedPrice;
    private Button btnBackToMenu;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_summary);

        tvOrderCustomer = findViewById(R.id.tvOrderCustomer);
        tvSelectedFood = findViewById(R.id.tvSelectedFood);
        tvSelectedPrice = findViewById(R.id.tvSelectedPrice);
        btnBackToMenu = findViewById(R.id.btnBackToMenu);

        String username = getIntent().getStringExtra("username");
        ArrayList<String> orderLines = getIntent().getStringArrayListExtra("orderLines");
        double totalPrice = getIntent().getDoubleExtra("totalPrice", 0.0);

        if (username == null || username.isEmpty()) {
            username = "Student";
        } else {
            username = username.substring(0, 1).toUpperCase() + username.substring(1);
        }

        StringBuilder itemsText = new StringBuilder();
        if (orderLines != null && !orderLines.isEmpty()) {
            for (int i = 0; i < orderLines.size(); i++) {
                itemsText.append(orderLines.get(i));
                if (i < orderLines.size() - 1) {
                    itemsText.append("\n");
                }
            }
        } else {
            itemsText.append("No item selected");
        }

        tvOrderCustomer.setText("Customer: " + username);
        tvSelectedFood.setText(itemsText.toString());
        tvSelectedPrice.setText("Total: ₱" + String.format("%.2f", totalPrice));

        btnBackToMenu.setOnClickListener(v -> finish());
    }
}