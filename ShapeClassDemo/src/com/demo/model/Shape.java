package com.demo.model;

public abstract class Shape {
	private string color;

	public Shape() {
		super();
	}

	public Shape(string color) {
		super();
		this.color = color;
	}

	public string getColor() {
		return color;
	}

	public void setColor(string color) {
		this.color = color;
	}

	@Override
	public String toString() {
		return "Shape [color=" + color +]";
	}
}
