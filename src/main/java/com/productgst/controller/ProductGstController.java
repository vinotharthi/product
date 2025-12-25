package com.productgst.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.productgst.entity.ProductGst;
import com.productgst.service.ProductGstService;

@RestController
@RequestMapping(value="/progst/api")
public class ProductGstController {
	@Autowired
	ProductGstService gs;
	@PostMapping(value="/postGst")
	public List<ProductGst> postgst(@RequestBody List<ProductGst> g){
		return gs.postgst(g);
	}
	@GetMapping(value="/getper/{per}")
	public Integer getgst(@PathVariable Integer per){
		return gs.getgst(per);
	}

}
