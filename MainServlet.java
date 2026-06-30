package com.wipro.book.servlets;

import java.io.IOException;

import com.wipro.book.bean.BookBean;
import com.wipro.book.dao.AuthorDAO;
import com.wipro.book.service.Administrator;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {

	Administrator aa = new Administrator();
	
	public String addBook(HttpServletRequest request) {
		AuthorDAO ad = new AuthorDAO();
		BookBean bb = new BookBean();
		bb.setIsbn(request.getParameter("isbn"));
		bb.setBookName(request.getParameter("bname"));

		bb.setAuthor(ad.getAuthor(request.getParameter("author")));

		bb.setBookType(request.getParameter("type").charAt(0));
		bb.setCost(Float.parseFloat(request.getParameter("cost")));
		return aa.addBook(bb);

	}

	public BookBean viewBook(String isbn) {
		return aa.viewBook(isbn);
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		if("addBook".equals(request.getParameter("operation"))) {
			String res=addBook(request);
			if("SUCCESS".equals(res)) {
				RequestDispatcher rd1=request.getRequestDispatcher("/Menu.html");
				rd1.forward(request, response);
				
			}
			else if("FAILURE".equals(res)) {
				RequestDispatcher rd2=request.getRequestDispatcher("/Failure.html");
				rd2.forward(request, response);
				
			}
			else if("INVALID".equals(res)) {
				RequestDispatcher rd3=request.getRequestDispatcher("/Invalid.html");
				rd3.forward(request, response);
			}
		}
		else if("Search".equals(request.getParameter("operation"))) {
			BookBean bb=viewBook(request.getParameter("isbn"));
			if(bb==null) {
				RequestDispatcher rd4=request.getRequestDispatcher("/Invalid.html");
				rd4.forward(request, response);
			}
			else {
				request.setAttribute("book", bb);
				RequestDispatcher rd5=request.getRequestDispatcher("/View.jsp");
				rd5.forward(request, response);
			}
		}
	}

}
