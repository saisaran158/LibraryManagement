package com.wipro.book.service;

import com.wipro.book.bean.BookBean;
import com.wipro.book.dao.BookDAO;

public class Administrator {

	BookDAO bk = new BookDAO();

	public String addBook(BookBean bookBean) {
		int res = 0;
		if (bookBean != null && !bookBean.getBookName().isEmpty() && !bookBean.getIsbn().isEmpty()
				&& bookBean.getBookType() != ' ' && (bookBean.getBookType() == 'G' || bookBean.getBookType() == 'T')
				&& bookBean.getCost() != 0 && !bookBean.getAuthor().getAuthorName().isEmpty()) {
			res = bk.createBook(bookBean);
			if (res == 1) {
				return "SUCCESS";
			}
			return "FAILURE";
		} else {
			return "INVALID INPUT";
		}

	}
	public BookBean viewBook(String isbn) {
		BookBean bb=null;
		bb=bk.fetchBook(isbn);
		return bb;
	}

}
