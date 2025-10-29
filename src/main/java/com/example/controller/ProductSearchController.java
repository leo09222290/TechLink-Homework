package com.example.controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import java.util.List;

import com.example.dao.ProductDao;
import com.example.model.Product;
import com.example.service.ProductSearchService;

@WebServlet("/search")
public class ProductSearchController extends HttpServlet {
	private final ProductSearchService productSearchService = new ProductSearchService();

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String keyword = request.getParameter("keyword");
		List<Product> products = productSearchService.findByName(keyword);
		// 把查詢結果放入 request
		request.setAttribute("products", products);
		request.setAttribute("keyword", keyword);
		// 回傳給 JSP 顯示
		RequestDispatcher rd = request.getRequestDispatcher("search.jsp");
		rd.forward(request, response);
	}
}
