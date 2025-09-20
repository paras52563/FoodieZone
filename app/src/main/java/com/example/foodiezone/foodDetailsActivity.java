package com.example.foodiezone;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

public class foodDetailsActivity extends AppCompatActivity {

    ImageView foodImage;
    TextView foodName, foodPrice, foodDesc;

    Button btnOrder;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_food_details);

        foodImage = findViewById(R.id.detailImage);
        foodName = findViewById(R.id.detailName);
        foodPrice = findViewById(R.id.detailPrice);
        foodDesc = findViewById(R.id.detailDesc);
        btnOrder = findViewById(R.id.btnOrder);

        String name = getIntent().getStringExtra("foodName");
        String price = getIntent().getStringExtra("foodPrice");
        int imageId = getIntent().getIntExtra("foodImage", 0);
        String desc = getIntent().getStringExtra("foodDesc");

        foodName.setText(name);
        foodPrice.setText(price);
        foodImage.setImageResource(imageId);
        foodDesc.setText(desc);

        btnOrder.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(foodDetailsActivity.this, "Order placed for " + name + " (" + price + ")", Toast.LENGTH_LONG).show();
            }
        });
    }
}