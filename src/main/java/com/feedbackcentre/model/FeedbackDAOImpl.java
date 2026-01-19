package com.feedbackcentre.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FeedbackDAOImpl implements FeedbackDAO{

	
	public  List listFeedbacks() {
		List feedbackList=new ArrayList();
		Connection con=DBConnection.getInstance().getConnection();
		String query="select * from feedback limit 30";
		try {
			PreparedStatement ps=con.prepareStatement(query);
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				feedbackList.add(
					new Feedback(
							rs.getString("name"),
		                    rs.getString("email"),
		                    rs.getInt("rating"),
		                    rs.getString("comments")
					)
				);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return feedbackList;
	}

	public boolean addFeedback(Feedback feedback) {
		Connection con=DBConnection.getInstance().getConnection();
		String query="insert into feedback(name,email,rating,comments) values(?,?,?,?)";
		try {
			PreparedStatement ps=con.prepareStatement(query);
			ps.setString(1, feedback.getName());
			ps.setString(2, feedback.getEmail());
			ps.setInt(3, feedback.getRating());
			ps.setString(4, feedback.getComment());
			ps.execute();
			return true;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

}
