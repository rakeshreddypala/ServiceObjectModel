package com.utils.specificationTableUtility;

import org.openqa.selenium.By;

public class ByLocatorsOfBrand {
	public By byProduct;
	public By bySubProduct;
	public By byModel;
	public boolean isModelAvailable;
	public By byProductLink;
	public By bySubProductLink;
	public By byModelLink;

	public ByLocatorsOfBrand(By byProduct, By bySubProduct, By byModel, boolean isModelAvailable, By byProductLink, By bySubProductLink, By byModelLink) {
		super();
		this.byProduct = byProduct;
		this.bySubProduct = bySubProduct;
		this.byModel = byModel;
		this.isModelAvailable =  isModelAvailable;
		this.byProductLink = byProductLink;
		this.bySubProductLink = bySubProductLink;
		this.byModelLink = byModelLink;

	}
	public By getByProduct() {
		return byProduct;
	}
	public By getBySubProduct() {
		return bySubProduct;
	}
	public By getByModel() {
		return byModel;
	}
	public boolean getModelAvailability() {
		return isModelAvailable;
	}
	public By getByProductLink() {
		return byProductLink;
	}
	public By getBySubProductLink() {
		return bySubProductLink;
	}
	public By getByModelLink() {
		return byModelLink;
	}
	
}