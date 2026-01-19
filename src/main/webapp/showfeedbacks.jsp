<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.feedbackcentre.model.Feedback" %>   
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>BizHub-Feedbacks</title>
<link rel="stylesheet" href="./css/feedbacks.css">
</head>
<body>
	<header>
          <h2 id="home" title="click to go home-page">BizHub</h2>
          <div class="side-links">
               <span id="list" title="click to view feedbacks">feedbacks</span>
           </div>
   </header>
   <div class="container">
    <table border="1">
        <thead>
            <tr>
                <th>S.No</th>
                <th>Name</th>
                <th>Email</th>
                <th>Rating</th>
                <th>Comments</th>
            </tr>
        </thead>
        <tbody>
            <%
                List feedbackList = (List) request.getAttribute("feedbacks");
            	if(feedbackList == null ){
            %>		
		            <tr>
		                <td colspan="5"><p>No Feedbacks Found</p></td>
		            </tr>
            <%
            	}
	            	else {
	                for (int i = 0; i < feedbackList.size(); i++) {
	                    Feedback feedback = (Feedback) feedbackList.get(i);  
	        %>
	                <tr>
	                	<td><%= i+1 %></td>
	                    <td><%= feedback.getName() %></td>
	                    <td><%= feedback.getEmail() %></td>
	                    <td><%= feedback.getRating() %> / 5</td>
	                    <td><%= feedback.getComment() %></td>
	                </tr>
	         <%
	                }
            	}
            %>
        </tbody>
    </table>
    </div>
    <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
    <script src="./script/script.js"></script>
</body>
</html>