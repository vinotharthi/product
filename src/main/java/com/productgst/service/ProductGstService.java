package com.productgst.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.productgst.dao.ProductGstDao;
import com.productgst.entity.ProductGst;
@Service
public class ProductGstService {
	@Autowired
	ProductGstDao gd;
	public List<ProductGst> postgst(List<ProductGst> g) {
		// TODO Auto-generated method stub
		return gd.postgst(g);
	}
	public Integer getgst(Integer per) {
		 
		return gd.getgst(per);
	}

}
