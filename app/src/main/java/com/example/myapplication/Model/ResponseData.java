package com.example.myapplication.Model;

import java.util.List;

public class ResponseData{
	private int total;
	private int limit;
	private int skip;
	private List<ProductsItem> products;

	public int getTotal(){
		return total;
	}

	public int getLimit(){
		return limit;
	}

	public int getSkip(){
		return skip;
	}

	public List<ProductsItem> getProducts(){
		return products;
	}
}