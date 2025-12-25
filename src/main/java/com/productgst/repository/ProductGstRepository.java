package com.productgst.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.productgst.entity.ProductGst;

public interface ProductGstRepository extends JpaRepository<ProductGst, Integer> {

	
	@Query(value="SELECT gstper FROM gstdb.product_gst WHERE barcode = ?",nativeQuery = true)
	Integer getgst(Integer per);
	
	

}
