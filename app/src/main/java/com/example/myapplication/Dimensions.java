package com.example.myapplication;

import java.io.Serializable;

public class Dimensions implements Serializable {
	private Object depth;
	private Object width;
	private Object height;

	public Object getDepth(){
		return depth;
	}

	public Object getWidth(){
		return width;
	}

	public Object getHeight(){
		return height;
	}
}
