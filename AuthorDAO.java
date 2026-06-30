package com.wipro.book.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.wipro.book.bean.AuthorBean;
import com.wipro.book.util.DBUtil;

public class AuthorDAO {

	public AuthorBean getAuthor(int authorCode) {
		AuthorBean ab = null;
		try {
			Connection con = DBUtil.getDBConnection();
			PreparedStatement ps = con.prepareStatement("SELECT * FROM AUTHOR_TBL WHERE AUTHOR_CODE=?");
			ps.setInt(1, authorCode);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				ab = new AuthorBean();
				ab.setAuthorCode(rs.getInt(1));
				ab.setAuthorName(rs.getString(2));
				ab.setContactNo(rs.getLong(3));

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return ab;
	}

	public AuthorBean getAuthor(String authorName) {
		AuthorBean ab = null;
		try {
			Connection con = DBUtil.getDBConnection();
			PreparedStatement ps = con.prepareStatement("SELECT * FROM AUTHOR_TBL WHERE AUTHOR_NAME=?");
			ps.setString(1, authorName);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				ab = new AuthorBean();
				ab.setAuthorCode(rs.getInt(1));
				ab.setAuthorName(rs.getString(2));
				ab.setContactNo(rs.getLong(3));

			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return ab;
	}
}
