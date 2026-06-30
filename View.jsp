<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.wipro.book.bean.BookBean"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
	BookBean bb = (BookBean) request.getAttribute("book");
	if (bb == null) {
%>
		<p>No Matching Schedules exists! Please try again!</p>
	<%
	} else {
	%>
	<table border="1">
		<thead>
			<tr>
				<th>Title</th>
				<th>Author Name</th>
			</tr>
		</thead>
		<tbody>
			<tr>
				<td><%=bb.getBookName()%></td>
				<td><%=bb.getAuthor().getAuthorName()%></td>
			</tr>
			
		</tbody>
	</table>
	<%
	}
	%>
</body>
</html>