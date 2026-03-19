package com.example.myapplication.Model;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;


public class Dimensions implements Parcelable {
	private Object depth;
	private Object width;
	private Object height;

	protected Dimensions(Parcel in) {
	}

	public static final Creator<Dimensions> CREATOR = new Creator<Dimensions>() {
		@Override
		public Dimensions createFromParcel(Parcel in) {
			return new Dimensions(in);
		}

		@Override
		public Dimensions[] newArray(int size) {
			return new Dimensions[size];
		}
	};

	public Object getDepth(){
		return depth;
	}

	public Object getWidth(){
		return width;
	}

	public Object getHeight(){
		return height;
	}

	@Override
	public int describeContents() {
		return 0;
	}

	@Override
	public void writeToParcel(@NonNull Parcel parcel, int i) {
	}
}
