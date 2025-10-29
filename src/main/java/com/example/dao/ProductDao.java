package com.example.dao;


import java.sql.Connection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.example.model.Product;
import com.example.utils.JDBCUtils;


public class ProductDao {
	public List<Product> findByName(String keyword) {
		List<Product> list = new ArrayList<>();
		String sql = "SELECT * FROM products WHERE name LIKE ?";

		try (
				
			Connection conn = JDBCUtils.getConnection(); 
			PreparedStatement ps = conn.prepareStatement(sql)
					) 
		{

			ps.setString(1, "%" + keyword + "%");
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				Product p = new Product();
				p.setId(rs.getInt("id"));
				p.setName(rs.getString("name"));
				p.setPrice(rs.getDouble("price"));
				p.setStock(rs.getInt("stock"));
				list.add(p);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
}
