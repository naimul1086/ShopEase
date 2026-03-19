package com.example.myapplication.Model;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;

import java.io.Serializable;

public class ReviewsItem implements Parcelable {
	private String date;
	private String reviewerName;
	private String reviewerEmail;
	private int rating;
	private String comment;

	protected ReviewsItem(Parcel in) {
		date = in.readString();
		reviewerName = in.readString();
		reviewerEmail = in.readString();
		rating = in.readInt();
		comment = in.readString();
	}

	public static final Creator<ReviewsItem> CREATOR = new Creator<ReviewsItem>() {
		@Override
		public ReviewsItem createFromParcel(Parcel in) {
			return new ReviewsItem(in);
		}

		@Override
		public ReviewsItem[] newArray(int size) {
			return new ReviewsItem[size];
		}
	};

	public String getDate(){
		return date;
	}

	public String getReviewerName(){
		return reviewerName;
	}

	public String getReviewerEmail(){
		return reviewerEmail;
	}

	public int getRating(){
		return rating;
	}

	public String getComment(){
		return comment;
	}

	@Override
	public int describeContents() {
		return 0;
	}

	@Override
	public void writeToParcel(@NonNull Parcel parcel, int i) {
		parcel.writeString(date);
		parcel.writeString(reviewerName);
		parcel.writeString(reviewerEmail);
		parcel.writeInt(rating);
		parcel.writeString(comment);
	}
}
