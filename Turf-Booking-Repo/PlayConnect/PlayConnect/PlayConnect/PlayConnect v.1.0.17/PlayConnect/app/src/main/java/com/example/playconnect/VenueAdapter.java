package com.example.playconnect;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.squareup.picasso.Picasso;

import java.util.ArrayList;

public class VenueAdapter extends RecyclerView.Adapter<VenueAdapter.ViewHolder>
{
    ArrayList<VenueModel> list;
    Context context;
    public VenueAdapter(ArrayList<VenueModel> list, Context context)
    {
        this.list = list;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType)
    {
        View view = LayoutInflater.from(context).inflate(R.layout.item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position)
    {
        VenueModel model = list.get(position);

        Picasso.get().load(model.getVenueImage()).placeholder(R.drawable.splash_logo).into(holder.IvImage);

        holder.TvVenueName.setText(model.getVenueName());
        holder.TvDescription.setText(model.getVenueDescription());
        holder.TvAddress.setText(model.getVenueAddress());
        holder.TvPrice.setText(model.getVenuePrice());

        holder.itemView.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                Intent intent = new Intent(context, SingleVenueActivity.class);
                intent.putExtra("singleImage", model.getVenueImage());
                intent.putExtra("singleName", model.getVenueName());
                intent.putExtra("singleAddress", model.getVenueAddress());
                intent.putExtra("singleDescription", model.getVenueDescription());
                intent.putExtra("singlePrice", model.getVenuePrice());

                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                context.startActivity(intent);
            }
        });

    }

    @Override
    public int getItemCount()
    {
        return list.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder
    {
        TextView TvVenueName, TvDescription, TvAddress, TvPrice;
        ImageView IvImage;

        public ViewHolder(@NonNull View itemView)
        {
            super(itemView);

            TvVenueName = itemView.findViewById(R.id.TvVenueName);
            TvDescription = itemView.findViewById(R.id.TvDescription);
            TvAddress = itemView.findViewById(R.id.TvAddress);
            TvPrice = itemView.findViewById(R.id.TvPrice);

            IvImage = itemView.findViewById(R.id.IvImage);
        }
    }
}
