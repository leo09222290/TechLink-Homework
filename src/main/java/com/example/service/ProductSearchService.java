package com.example.service;

import java.util.List;

import com.example.dao.ProductDao;
import com.example.model.Product;

public class ProductSearchService {
	private final ProductDao dao = new ProductDao();
	public List<Product> findByName(String keyword) {
	       return dao.findByName(keyword);
	}

}
