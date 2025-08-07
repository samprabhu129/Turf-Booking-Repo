package com.example.playconnect;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class BookingAdapter extends RecyclerView.Adapter<BookingAdapter.BookingViewHolder> {

    private Context context;
    private List<Bookings> bookingsList;

    public BookingAdapter(Context context, List<Bookings> bookingsList) {
        this.context = context;
        this.bookingsList = bookingsList;
    }

    @NonNull
    @Override
    public BookingViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context).inflate(R.layout.booking_items, parent, false);

        return new BookingViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BookingViewHolder holder, int position) {

        Bookings bookings = bookingsList.get(position);

        holder.bind(bookings);

    }

    @Override
    public int getItemCount() {
        return bookingsList.size();
    }

    public static class BookingViewHolder extends RecyclerView.ViewHolder {

        private TextView VenueName, VenuePrice, VenueTime, VenueDate;

        public BookingViewHolder(@NonNull View itemView) {
            super(itemView);

            VenueName = itemView.findViewById(R.id.venuebooking_name);
            VenuePrice = itemView.findViewById(R.id.venuebooking_price);
            VenueTime = itemView.findViewById(R.id.venuebooking_time);
            VenueDate = itemView.findViewById(R.id.venuebooking_date);
        }

        public void bind(Bookings booking) {
            VenueName.setText(booking.getVenueName());
            VenuePrice.setText(booking.getVenuePrice());
            VenueDate.setText(booking.getVenueDate());
            VenueTime.setText(booking.getVenueTime());
        }
    }
}
