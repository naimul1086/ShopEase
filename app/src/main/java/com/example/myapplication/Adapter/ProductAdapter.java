package com.example.myapplication.Adapter;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.View.DetailActivity;
import com.example.myapplication.Model.ProductsItem;
import com.example.myapplication.R;
import com.squareup.picasso.Picasso;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.Viewholder> {
    Context context;
    List<ProductsItem> productsItemList=new ArrayList<>();

    public ProductAdapter(Context context, List<ProductsItem> productsItemList) {
        this.context = context;
        this.productsItemList = productsItemList;
    }

    @NonNull
    @Override
    public ProductAdapter.Viewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.productui,parent,false);
        return new Viewholder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductAdapter.Viewholder holder, int position) {
        ProductsItem currentItem = productsItemList.get(position);

        holder.name.setText(currentItem.getTitle());
        holder.price.setText("$" +String.valueOf( currentItem.getPrice()));
        holder.discount.setText(currentItem.getDiscountPercentage() + "% OFF");
        holder.description.setText(currentItem.getDescription());
        holder.availability.setText(currentItem.getAvailabilityStatus());
        holder.ratingBar.setRating((float) currentItem.getRating());

        Picasso.get()
                .load(currentItem.getThumbnail())
                .into(holder.image);

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, DetailActivity.class);
            intent.putExtra("product",(Parcelable) currentItem);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return productsItemList !=null?productsItemList.size():0;
    }

    public class Viewholder extends RecyclerView.ViewHolder {
        ImageView image;
        TextView name, price, discount, description, availability;
        RatingBar ratingBar;

        public Viewholder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.image);
            name = itemView.findViewById(R.id.name);
            price = itemView.findViewById(R.id.price);
            discount = itemView.findViewById(R.id.discount);
            description = itemView.findViewById(R.id.description);
            availability = itemView.findViewById(R.id.availability);
            ratingBar = itemView.findViewById(R.id.ratingBar);
        }
    }
}
