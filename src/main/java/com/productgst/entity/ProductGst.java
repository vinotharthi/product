package com.productgst.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="product_gst")
public class ProductGst {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int gstID;
	private int gstper;
	private int barcode;
	public int getGstID() {
		return gstID;
	}
	public void setGstID(int gstID) {
		this.gstID = gstID;
	}
	public int getGstper() {
		return gstper;
	}
	public void setGstper(int gstper) {
		this.gstper = gstper;
	}
	public int getBarcode() {
		return barcode;
	}
	public void setBarcode(int barcode) {
		this.barcode = barcode;
	}
	

}
