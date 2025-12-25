package com;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;


@RestController
public class Controller {
	@Autowired
	RestTemplate rt;
	
	@GetMapping("netprice")
	public List<ProductPojo> getNetPrice() {
		String url1="http://localhost:8092/pro/api/getProduct";
		String url2="http://localhost:8093/progst/api/getper/";
		List<ProductPojo>x=rt.exchange(url1, HttpMethod.GET,null,new ParameterizedTypeReference <List<ProductPojo>>() {}).getBody();
		x.forEach(y->{
			int s=rt.exchange(url2+y.getBarcode(),  HttpMethod.GET,null,int.class).getBody();
			y.setPrice(y.getPrice()+y.getPrice()*s/100);
		});
		
		
		return x;
		
	}

}
