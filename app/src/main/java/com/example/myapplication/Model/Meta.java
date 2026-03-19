package com.example.myapplication.Model;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;


public class Meta implements Parcelable {
	private String createdAt;
	private String qrCode;
	private String barcode;
	private String updatedAt;

	protected Meta(Parcel in) {
		createdAt = in.readString();
		qrCode = in.readString();
		barcode = in.readString();
		updatedAt = in.readString();
	}

	public static final Creator<Meta> CREATOR = new Creator<Meta>() {
		@Override
		public Meta createFromParcel(Parcel in) {
			return new Meta(in);
		}

		@Override
		public Meta[] newArray(int size) {
			return new Meta[size];
		}
	};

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

	@Override
	public int describeContents() {
		return 0;
	}

	@Override
	public void writeToParcel(@NonNull Parcel parcel, int i) {
		parcel.writeString(createdAt);
		parcel.writeString(qrCode);
		parcel.writeString(barcode);
		parcel.writeString(updatedAt);
	}
}
