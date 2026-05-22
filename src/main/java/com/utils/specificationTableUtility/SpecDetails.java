package com.utils.specificationTableUtility;

import java.util.ArrayList;
import java.util.List;

public class SpecDetails {
	public String name;
	public List<String> detail;
	public List<ArrayList<String>> value;
	public SpecDetails(String name, List<String> detail, List<ArrayList<String>> value) {
		super();
		this.name = name;
		this.detail = detail;
		this.value = value;
	}
	public String getName() {
		return name;
	}
	public List<String> getDetail() {
		return detail;
	}
	public List<ArrayList<String>> getValue() {
		return value;
	}
}
