package com.example.myapplication;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.viewpager2.widget.ViewPager2;

import me.relex.circleindicator.CircleIndicator3;

import java.util.List;

public class DetailActivity extends AppCompatActivity {

    ViewPager2 viewPager;
    CircleIndicator3 indicator;
    TextView detailTitle, detailBrand, detailCategory, detailPrice,
            detailOriginalPrice, detailDiscount, detailRatingText,
            detailAvailability, detailStock, detailDescription,
            detailShipping, detailReturn, detailWeight,
            detailWarranty, detailSku, detailMinOrder;
    RatingBar detailRating;

    Handler autoScrollHandler = new Handler(Looper.getMainLooper());
    int currentPage = 0;
    List<String> images;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);


        Toolbar toolbar = findViewById(R.id.detailToolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }

        // Views bind
        viewPager           = findViewById(R.id.viewPager);
        indicator           = findViewById(R.id.indicator);
        detailTitle         = findViewById(R.id.detailTitle);
        detailBrand         = findViewById(R.id.detailBrand);
        detailCategory      = findViewById(R.id.detailCategory);
        detailPrice         = findViewById(R.id.detailPrice);
        detailOriginalPrice = findViewById(R.id.detailOriginalPrice);
        detailDiscount      = findViewById(R.id.detailDiscount);
        detailRating        = findViewById(R.id.detailRating);
        detailRatingText    = findViewById(R.id.detailRatingText);
        detailAvailability  = findViewById(R.id.detailAvailability);
        detailStock         = findViewById(R.id.detailStock);
        detailDescription   = findViewById(R.id.detailDescription);
        detailShipping      = findViewById(R.id.detailShipping);
        detailReturn        = findViewById(R.id.detailReturn);
        detailWeight        = findViewById(R.id.detailWeight);
        detailWarranty      = findViewById(R.id.detailWarranty);
        detailSku           = findViewById(R.id.detailSku);
        detailMinOrder      = findViewById(R.id.detailMinOrder);

        // Intent থেকে product নাও
        ProductsItem item;
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU) {
            item = getIntent().getSerializableExtra("product", ProductsItem.class);
        } else {
            item = (ProductsItem) getIntent().getSerializableExtra("product");
        }
        if (item == null) return;

        // Toolbar title = product name
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(item.getTitle());
        }

        // Image Slider
        images = item.getImages();
        ImageSliderAdapter sliderAdapter = new ImageSliderAdapter(this, images);
        viewPager.setAdapter(sliderAdapter);
        indicator.setViewPager(viewPager);

        // Auto Scroll
        Runnable autoScroll = new Runnable() {
            @Override
            public void run() {
                if (images == null || images.isEmpty()) return;
                currentPage = (currentPage + 1) % images.size();
                viewPager.setCurrentItem(currentPage, true);
                autoScrollHandler.postDelayed(this, 3000);
            }
        };
        autoScrollHandler.postDelayed(autoScroll, 3000);

        // Manual swipe
        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                currentPage = position;
            }
        });

        // Data bind
        detailTitle.setText(item.getTitle());
        detailBrand.setText("Brand: " + item.getBrand());
        detailCategory.setText("Category: " + item.getCategory());
        detailPrice.setText("$" + item.getPrice());

        double original = item.getPrice() / (1 - item.getDiscountPercentage() / 100);
        detailOriginalPrice.setText("$" + String.format("%.2f", original));
        detailDiscount.setText((int) item.getDiscountPercentage() + "% OFF");

        detailRating.setRating((float) item.getRating());
        detailRatingText.setText(item.getRating() + " / 5");

        detailAvailability.setText(item.getAvailabilityStatus());
        detailStock.setText("Stock: " + item.getStock() + " units left");

        detailDescription.setText(item.getDescription());

        detailShipping.setText("🚚 " + item.getShippingInformation());
        detailReturn.setText("🔄 " + item.getReturnPolicy());
        detailWarranty.setText("🛡️ " + item.getWarrantyInformation());

        detailWeight.setText("Weight: " + item.getWeight() + " kg");
        detailSku.setText("SKU: " + item.getSku());
        detailMinOrder.setText("Minimum Order: " + item.getMinimumOrderQuantity() + " pcs");
    }


    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        autoScrollHandler.removeCallbacksAndMessages(null);
    }
}