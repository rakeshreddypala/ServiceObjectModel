package com.utils.specificationTableUtility;

public class Specs {
	public String name;
	public String status;

	public Specs(String name) {
		super();
		this.name = name;
	}
	public Specs(String name, String status) {
		super();
		this.name = name;
		this.status = status;
	}

	public String getName() {
		return name;
	}
	public String getStatus() {
		return status;
	}

}
