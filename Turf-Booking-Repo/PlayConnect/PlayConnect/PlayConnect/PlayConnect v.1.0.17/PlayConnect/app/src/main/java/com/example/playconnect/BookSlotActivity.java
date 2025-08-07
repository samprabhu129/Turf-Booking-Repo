package com.example.playconnect;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.razorpay.Checkout;
import com.razorpay.PaymentResultListener;
import org.json.JSONObject;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class BookSlotActivity extends AppCompatActivity implements PaymentResultListener
{
    private EditText etName, etPhone, etDate;
    private RadioGroup rgTimeslots;

    Button btnBook;

    TextView VenueName, VenuePrice;

    private FirebaseFirestore db;

    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_slot);

        Checkout.preload(getApplicationContext());

        etName = findViewById(R.id.et_name);
        etPhone = findViewById(R.id.et_phone);
        etDate = findViewById(R.id.et_date);
        rgTimeslots = findViewById(R.id.rg_timeslots);
        btnBook = findViewById(R.id.btn_book);

        String venueName = getIntent().getStringExtra("VenueName");
        String venuePrice = getIntent().getStringExtra("VenuePrice");

        VenueName = findViewById(R.id.venue_name);
        VenuePrice = findViewById(R.id.venue_price);
        VenueName.setText(venueName);
        VenuePrice.setText(venuePrice);

        db = FirebaseFirestore.getInstance();

        btnBook = findViewById(R.id.btn_book);

        updateUI();

        db.collection("Bookings")
                .whereEqualTo("date", etDate.getText().toString())
                .addSnapshotListener(this, ((value, error) ->
                {
                    if (error != null)
                    {
                        Log.w("BookSlotActivity", "Listen Failed", error);
                        return;
                    }
                    if (value != null)
                    {
                        for (QueryDocumentSnapshot doc : value)
                        {
                            String timeslot = doc.getString("timeslot");
                            int timeslotId = rgTimeslots.getChildAt(0).getId();
                            for (int i = 0; i < rgTimeslots.getChildCount(); i++) {
                                RadioButton rb = (RadioButton) rgTimeslots.getChildAt(i);
                                if (rb.getText().toString().equals(timeslot)) {
                                    timeslotId = rb.getId();
                                    break;
                                }
                            }
                            findViewById(timeslotId).setEnabled(false);
                        }
                    }
                    else
                    {
                        Log.d("BookSlotActivity", "Current data: null");
                    }
                }));
        btnBook.setOnClickListener(v ->
        {
            String name = etName.getText().toString();
            String phone = etPhone.getText().toString();
            String date = etDate.getText().toString();
            int selectedId = rgTimeslots.getCheckedRadioButtonId();
            RadioButton rb = findViewById(selectedId);

            if (rb != null)
            {
                makepayment();
            }
        });
    }

    private void makepayment() {
        Checkout checkout = new Checkout();

        checkout.setKeyID("rzp_test_i76oIkl0nkMVnU");

        checkout.setImage(R.drawable.splash_logo);

        final Activity activity = this;

        try {
            JSONObject options = new JSONObject();

            options.put("name", "PlayConnect");
            options.put("description", "Book Slot");
            options.put("image", "https://s3.amazonaws.com/rzp-mobile/images/rzp.jpg");
            options.put("theme.color", "#3399cc");
            options.put("currency", "INR");
            options.put("amount", Integer.parseInt(VenuePrice.getText().toString())*100);
            checkout.open(activity, options);

        } catch (Exception e) {
            Log.e("TAG", "Error in starting Razorpay Checkout", e);
        }

        FirebaseFirestore bookings = FirebaseFirestore.getInstance();
        Map<String, Object> PaymentDetails = new HashMap<>();
        PaymentDetails.put("venue Name", VenueName.getText().toString());
        PaymentDetails.put("venue Price", VenuePrice.getText().toString());
        PaymentDetails.put("Customer Name", etName.getText().toString());
        PaymentDetails.put("Customer Phone", etPhone.getText().toString());
        PaymentDetails.put("Booking Date", etDate.getText().toString());

        int selectedId = rgTimeslots.getCheckedRadioButtonId();
        RadioButton selectedRadioButton = findViewById(selectedId);
        String VenueTime = selectedRadioButton.getText().toString();

        PaymentDetails.put("Time Slot", VenueTime);
        db.collection("Booking Details").add(PaymentDetails);
    }


    @Override
    public void onPaymentSuccess(String s) {
        Intent intent = new Intent(BookSlotActivity.this, HomeActivity.class);
        Toast.makeText(this, "Payment Successful", Toast.LENGTH_SHORT).show();
        startActivity(intent);

    }

    @Override
    public void onPaymentError(int i, String s) {
        Log.e("Error", "Booking Failed");
    }

    private void updateUI ()
    {
        String currentDate = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
        etDate.setText(currentDate);

        // Disable all the RadioButtons initially
        final RadioButton[] rb = new RadioButton[1];
        for (int i = 0; i < rgTimeslots.getChildCount(); i++)
        {
            rb[0] = (RadioButton) rgTimeslots.getChildAt(i);
            rb[0].setEnabled(true);
        }

        // Check if there are any existing bookings for the current date
        db.collection("Bookings")
                .whereEqualTo("date", currentDate)
                .get()
                .addOnCompleteListener(task ->
                {
                    if (task.isSuccessful())
                    {
                        if (!task.getResult().isEmpty())
                        {
                            // If there are existing bookings, disable the corresponding RadioButtons
                            for (QueryDocumentSnapshot document : task.getResult())
                            {
                                String timeslot = document.getString("timeslot");
                                int timeslotId = rgTimeslots.getChildAt(0).getId();
                                for (int i = 0; i < rgTimeslots.getChildCount(); i++)
                                {
                                    rb[0] = (RadioButton) rgTimeslots.getChildAt(i);
                                    if (rb[0].getText().toString().equals(timeslot))
                                    {
                                        timeslotId = rb[0].getId();
                                        break;
                                    }
                                }
                                findViewById(timeslotId).setEnabled(true);
                            }
                        }
                        else
                        {
                            // If there are no existing bookings, enable all the RadioButtons
                            for (int i = 0; i < rgTimeslots.getChildCount(); i++)
                            {
                                rb[0] = (RadioButton) rgTimeslots.getChildAt(i);
                                rb[0].setEnabled(true);
                            }
                        }
                    }
                    else
                    {
                        Log.w("BookSlotActivity", "Error getting documents.", (FirebaseFirestoreException) task.getException());
                    }
                });
    }
}