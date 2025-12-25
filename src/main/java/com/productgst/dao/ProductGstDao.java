package com.productgst.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.productgst.entity.ProductGst;
import com.productgst.repository.ProductGstRepository;
@Repository
public class ProductGstDao {
	
@Autowired
ProductGstRepository gr;
	public List<ProductGst> postgst(List<ProductGst> g) {
		// TODO Auto-generated method stub
		return gr.saveAll(g);
	}
	public Integer getgst(Integer per) {
		// TODO Auto-generated method stub
		return gr.getgst(per);
	}

}
