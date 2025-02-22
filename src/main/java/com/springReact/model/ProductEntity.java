package com.springReact.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="productdetails")
public class ProductEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String productname;
    private int quantity;
    private String scale;
    private boolean availablestatus;
    private int availablequantity;
    private String imagesrc;
    
    public ProductEntity() {}
    
    public ProductEntity(String productname, int quantity, String scale, boolean availablestatus, int availablequantity, String imagesrc) {
    	this.setProductname(productname);
        this.setQuantity(quantity);
        this.setScale(scale);
        this.setAvailablestatus(availablestatus);
        this.setAvailablequantity(availablequantity);
        this.setImagesrc(imagesrc);
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getProductname() {
		return productname;
	}

	public void setProductname(String productname) {
		this.productname = productname;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public String getScale() {
		return scale;
	}

	public void setScale(String scale) {
		this.scale = scale;
	}

	public boolean isAvailablestatus() {
		return availablestatus;
	}

	public void setAvailablestatus(boolean availablestatus) {
		this.availablestatus = availablestatus;
	}

	public int getAvailablequantity() {
		return availablequantity;
	}

	public void setAvailablequantity(int availablequantity) {
		this.availablequantity = availablequantity;
	}

	public String getImagesrc() {
		return imagesrc;
	}

	public void setImagesrc(String imagesrc) {
		this.imagesrc = imagesrc;
	}

}
