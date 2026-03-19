package com.example.myapplication.Model;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;


import java.util.List;

public class ProductsItem implements Parcelable {
	private List<String> images;
	private String thumbnail;
	private int minimumOrderQuantity;
	private double rating;
	private String returnPolicy;
	private String description;
	private int weight;
	private String warrantyInformation;
	private String title;
	private List<String> tags;
	private double discountPercentage;
	private List<ReviewsItem> reviews;
	private double price;
	private Meta meta;
	private String shippingInformation;
	private int id;
	private String availabilityStatus;
	private String category;
	private int stock;
	private String sku;
	private Dimensions dimensions;
	private String brand;

	protected ProductsItem(Parcel in) {
		images = in.createStringArrayList();
		thumbnail = in.readString();
		minimumOrderQuantity = in.readInt();
		rating = in.readDouble();
		returnPolicy = in.readString();
		description = in.readString();
		weight = in.readInt();
		warrantyInformation = in.readString();
		title = in.readString();
		tags = in.createStringArrayList();
		discountPercentage = in.readDouble();
		reviews = in.createTypedArrayList(ReviewsItem.CREATOR);
		price = in.readDouble();
		shippingInformation = in.readString();
		id = in.readInt();
		availabilityStatus = in.readString();
		category = in.readString();
		stock = in.readInt();
		sku = in.readString();
		brand = in.readString();
	}

	public static final Creator<ProductsItem> CREATOR = new Creator<ProductsItem>() {
		@Override
		public ProductsItem createFromParcel(Parcel in) {
			return new ProductsItem(in);
		}

		@Override
		public ProductsItem[] newArray(int size) {
			return new ProductsItem[size];
		}
	};

	public List<String> getImages(){
		return images;
	}

	public String getThumbnail(){
		return thumbnail;
	}

	public int getMinimumOrderQuantity(){
		return minimumOrderQuantity;
	}

	public double getRating(){
		return rating;
	}

	public String getReturnPolicy(){
		return returnPolicy;
	}

	public String getDescription(){
		return description;
	}

	public int getWeight(){
		return weight;
	}

	public String getWarrantyInformation(){
		return warrantyInformation;
	}

	public String getTitle(){
		return title;
	}

	public List<String> getTags(){
		return tags;
	}

	public double getDiscountPercentage(){
		return discountPercentage;
	}

	public List<ReviewsItem> getReviews(){
		return reviews;
	}

	public double getPrice(){
		return price;
	}

	public Meta getMeta(){
		return meta;
	}

	public String getShippingInformation(){
		return shippingInformation;
	}

	public int getId(){
		return id;
	}

	public String getAvailabilityStatus(){
		return availabilityStatus;
	}

	public String getCategory(){
		return category;
	}

	public int getStock(){
		return stock;
	}

	public String getSku(){
		return sku;
	}

	public Dimensions getDimensions(){
		return dimensions;
	}

	public String getBrand(){
		return brand;
	}

	@Override
	public int describeContents() {
		return 0;
	}

	@Override
	public void writeToParcel(@NonNull Parcel parcel, int i) {
		parcel.writeStringList(images);
		parcel.writeString(thumbnail);
		parcel.writeInt(minimumOrderQuantity);
		parcel.writeDouble(rating);
		parcel.writeString(returnPolicy);
		parcel.writeString(description);
		parcel.writeInt(weight);
		parcel.writeString(warrantyInformation);
		parcel.writeString(title);
		parcel.writeStringList(tags);
		parcel.writeDouble(discountPercentage);
		parcel.writeTypedList(reviews);
		parcel.writeDouble(price);
		parcel.writeString(shippingInformation);
		parcel.writeInt(id);
		parcel.writeString(availabilityStatus);
		parcel.writeString(category);
		parcel.writeInt(stock);
		parcel.writeString(sku);
		parcel.writeString(brand);
	}
}