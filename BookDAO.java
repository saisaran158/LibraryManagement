package com.wipro.book.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.wipro.book.bean.AuthorBean;
import com.wipro.book.bean.BookBean;
import com.wipro.book.util.DBUtil;

public class BookDAO {

	public BookBean fetchBook(String isbn) {
		BookBean bb = new BookBean();
		AuthorBean ab = new AuthorBean();
	    AuthorDAO ad =new AuthorDAO();
		try {
			Connection con = DBUtil.getDBConnection();
			PreparedStatement ps1 = con.prepareStatement("SELECT * FROM BOOK_TBL WHERE ISBN=?");
			ps1.setString(1, isbn);
			ResultSet rs1 = ps1.executeQuery();
			if (rs1.next()) {
				bb.setIsbn(isbn);
				bb.setBookName(rs1.getString("BOOK_TITLE"));
				bb.setAuthor(ad.getAuthor(rs1.getInt(4)));
				bb.setBookType(rs1.getString("BOOK_TYPE").charAt(0));
				bb.setCost(rs1.getFloat("BOOK_COST"));
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bb;
	}

	public int createBook(BookBean BookBean) {
		try {
			Connection con = DBUtil.getDBConnection();
			PreparedStatement ps = con.prepareStatement("INSERT INTO BOOK_TBL VALUES(?,?,?,?,?)");
			ps.setString(1, BookBean.getIsbn());
			ps.setString(2, BookBean.getBookName());
			ps.setString(3, String.valueOf(BookBean.getBookType()));
			ps.setInt(4, BookBean.getAuthor().getAuthorCode());
			ps.setFloat(5, BookBean.getCost());
			int res = ps.executeUpdate();
			if (res == 1) {
				return 1;
			}
		} catch (Exception e) {
			e.printStackTrace();
			return 0;
		}
		return 0;
	}
}
