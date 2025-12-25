package com.product.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.product.dao.ProductDao;
import com.product.entity.Product;
@Service
public class ProductService {
	@Autowired
	ProductDao pd;

	public List<Product> getpost(List<Product> p) {
		
		return pd.getpost(p);
	}

	public List<Product> getid() {
		// TODO Auto-generated method stub
		return pd.getid();
	}

}
