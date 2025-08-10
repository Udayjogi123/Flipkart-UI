package com.example.flipkartorderui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class OrderActivity extends AppCompatActivity {

    ImageView productImage;
    TextView productName, productPrice, deliveryStatus, deliveryAddress, orderId;
    Button trackOrderBtn, invoiceBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Bind views
        productImage = findViewById(R.id.product_image);
        productName = findViewById(R.id.product_name);
        productPrice = findViewById(R.id.product_price);
        deliveryStatus = findViewById(R.id.delivery_status);
        deliveryAddress = findViewById(R.id.delivery_address);
        orderId = findViewById(R.id.order_id);
        trackOrderBtn = findViewById(R.id.track_order_button);
        invoiceBtn = findViewById(R.id.invoice_button);

        // Set values dynamically if needed
        productName.setText("Realme Narzo 60X");
        productPrice.setText("₹11,499");
        deliveryStatus.setText("Out for Delivery");
    }
}
