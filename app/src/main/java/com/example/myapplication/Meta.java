package com.example.myapplication;

import java.io.Serializable;

public class Meta implements Serializable {
	private String createdAt;
	private String qrCode;
	private String barcode;
	private String updatedAt;

	public String getCreatedAt(){
		return createdAt;
	}

	public String getQrCode(){
		return qrCode;
	}

	public String getBarcode(){
		return barcode;
	}

	public String getUpdatedAt(){
		return updatedAt;
	}
}
