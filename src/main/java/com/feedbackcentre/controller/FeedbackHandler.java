package com.feedbackcentre.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.feedbackcentre.model.*;

/**
 * Servlet implementation class FeedbackHandler
 */
public class FeedbackHandler extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public FeedbackHandler() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String name = request.getParameter("name");
        String email = request.getParameter("email");
        int rating = Integer.parseInt(request.getParameter("rating"));
        String comments = request.getParameter("comments");
        if(!validation(email,rating)) {
        	response.getWriter().write("error");
        	return;
        }
        Feedback feedback = new Feedback(name, email, rating, comments);

        FeedbackDAO feedbackDAO = new FeedbackDAOImpl();
        boolean isAdded = false;

        try {
            isAdded = feedbackDAO.addFeedback(feedback);
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (isAdded) {
        	response.getWriter().write("success");
        } else {
        	response.getWriter().write("error");
        }
	}
	
	public static boolean validation(String email,int rating) {
		if(FeedbackUtil.isValidEmail(email)&&FeedbackUtil.isValidRating(rating)) {
			return true;
		}
		return false;
	}

}
