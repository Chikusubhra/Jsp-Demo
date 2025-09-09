<%@page import="java.util.*"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>Welcome to Jsp!</h1>
	<p>Current Date and Time: <%=new Date() %></p>
	<%! static String name="xyz";
				int x=5;
				int y=7;
				int sum(int num1,int num2){
					return num1+num2;
				}
	%>
	<h2><% out.println("welcome to home page"); %></h2>
	<%
	for(int i=0;i<=5;i++){
		for(int j=0;j<=i;j++){
			out.print("*");
		}
		out.print("<br>");
	}
	%>
</body>
</html>