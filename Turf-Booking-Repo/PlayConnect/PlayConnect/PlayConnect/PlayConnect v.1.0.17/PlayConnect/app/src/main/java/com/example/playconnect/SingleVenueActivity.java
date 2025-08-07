package com.example.playconnect;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.squareup.picasso.Picasso;

public class SingleVenueActivity extends AppCompatActivity
{
    TextView singleName, singlePrice, singleAddress, singleDescription;
    ImageView singleImage;
    Button button;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_single_venue);

        singleName = findViewById(R.id.singleName);
        singlePrice = findViewById(R.id.singlePrice);
        singleAddress = findViewById(R.id.singleAddress);
        singleDescription = findViewById(R.id.singleDescription);
        button = findViewById(R.id.book_venue);

        singleImage = findViewById(R.id.singleImage);

        Picasso.get().load(getIntent().getStringExtra("singleImage"))
                .placeholder(R.drawable.splash_logo)
                .into(singleImage);

        singleName.setText(getIntent().getStringExtra("singleName"));
        singleAddress.setText(getIntent().getStringExtra("singleAddress"));
        singleDescription.setText(getIntent().getStringExtra("singleDescription"));
        singlePrice.setText(getIntent().getStringExtra("singlePrice"));

        button.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                Intent intent = new Intent(SingleVenueActivity.this, BookSlotActivity.class);
                intent.putExtra("VenueName", singleName.getText().toString());
                intent.putExtra("VenuePrice", singlePrice.getText().toString());
                startActivity(intent);
            }
        });
    }
}