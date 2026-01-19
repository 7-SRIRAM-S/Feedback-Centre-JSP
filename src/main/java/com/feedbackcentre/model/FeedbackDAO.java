package com.feedbackcentre.model;

import java.util.List;

public interface FeedbackDAO {
	public boolean addFeedback(Feedback feedback);
	public List listFeedbacks();
}
