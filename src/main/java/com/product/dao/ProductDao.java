package com.product.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.product.entity.Product;
import com.product.repository.ProductRepository;

@Repository
public class ProductDao {
	@Autowired
	ProductRepository pr;

	public List<Product> getpost(List<Product> p) {
		// TODO Auto-generated method stub
		return pr.saveAll(p);
	}

	public List<Product> getid() {
		// TODO Auto-generated method stub
		return pr.findAll();
	}

}
