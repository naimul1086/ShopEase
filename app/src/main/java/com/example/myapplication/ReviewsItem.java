package com.example.myapplication;

import java.io.Serializable;

public class ReviewsItem implements Serializable {
	private String date;
	private String reviewerName;
	private String reviewerEmail;
	private int rating;
	private String comment;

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
}
