package com.example.playconnect;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.firebase.firestore.DocumentChange;
import com.google.firebase.firestore.EventListener;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.List;

public class BookingsActivity extends AppCompatActivity
{


    private RecyclerView recyclerView;
    private BookingAdapter bookingAdapter;
    private List<Bookings> bookingsList;




    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bookings);

        recyclerView = findViewById(R.id.recyclerview);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        bookingsList = new ArrayList<Bookings>();
        bookingAdapter = new BookingAdapter(BookingsActivity.this, bookingsList);
        recyclerView.setAdapter(bookingAdapter);

        FirebaseFirestore db = FirebaseFirestore.getInstance();
        db.collection("Booking Details")
                .get().addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        if (task.isSuccessful()){
                            for (QueryDocumentSnapshot document : task.getResult()){

                                String venueName = document.getString("venue Name");
                                String venuePrice = document.getString("venue Price");
                                String venueDate = document.getString("Booking Date");
                                String venueTime = document.getString("Time Slot");

                                Bookings booking = new Bookings(venueName, venuePrice, venueTime, venueDate);
                                bookingsList.add(booking);
                            }
                            bookingAdapter.notifyDataSetChanged();
                        }else {
                            Toast.makeText(BookingsActivity.this, "Data Fetch Failed", Toast.LENGTH_SHORT).show();
                        }
                    }
                });

        BottomNavigationView bottomNavigationView = findViewById(R.id.bottomNavigationView);
        bottomNavigationView.setSelectedItemId(R.id.navigation_bookings);

        bottomNavigationView.setOnItemSelectedListener(menuItem ->
        {
            int itemId = menuItem.getItemId();
            if (itemId == R.id.navigation_home)
            {
                startActivity(new Intent(getApplicationContext(), HomeActivity.class));
                finish();
                return true;
            }
            else if (itemId == R.id.navigation_bookings)
            {

                return true;
            }
            return false;
        });
    }
}