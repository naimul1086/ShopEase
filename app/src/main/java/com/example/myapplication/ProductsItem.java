package com.example.myapplication;

import java.io.Serializable;
import java.util.List;

public class ProductsItem implements Serializable {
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
}