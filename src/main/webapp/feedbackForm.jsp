<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>BizHub-Feedback Form</title>
<link rel="stylesheet" href="./css/style.css">
</head>
<body>
	 <div class="popup-overlay" id="popupOverlay">
        <div class="popup-container">
            <div class="popup-header">
                <p id="popupTitle">Are you sure ?</p>
            </div>
            <div class="popup-body">
                <p id="popupMessage">about this feedback will be submitted</p>
            </div>
            <div class="popup-footer">
                <button id="confirmBtn" class="popup-btn confirm-btn">Confirm</button>
                <button id="cancelBtn" class="popup-btn">Cancel</button>
            </div>
        </div>
    </div>
     <div class="container">
          <header>
               <h2 id="home" title="click to go home-page">BizHub</h2>
               <div class="side-links">
               		<span id="list" title="click to view feedbacks">feedbacks</span>
               </div>
          </header>
          <div class="form-container">
               <form id="feedbackForm" action="FeedbackHandler" method="post">
                    <div class="name-wrapper">
                        <label for="name">Name</label>
                        <input type="text" id="name" name="name" placeholder="Enter your name" required>
                        <div id="nameError" class="error" style="display: none;">Name is required</div>
                    </div>
                    <div class="email-wrapper">
                        <label for="email">Email</label>
                        <input type="email" id="email" name="email" placeholder="Enter your email" required>
                        <div id="emailError" class="error" style="display: none;">Please enter a valid email address</div>
                    </div>
                    <div class="rating-wrapper">
                        <label for="rating">Rating</label>
                        <select name="rating" id="rating" required>
                            <option value="" selected disabled>Select any Rating</option>
                            <option value="1">1</option>
                            <option value="2">2</option>
                            <option value="3">3</option>
                            <option value="4">4</option>
                            <option value="5">5</option>
                        </select>
                        <div id="ratingError" class="error" style="display: none;">Rating is required</div>
                    </div>
                    <div class="comments-wrapper">
                        <label for="comments">Comments</label>
                        <textarea name="comments" id="comments" cols="30" placeholder="Enter your comments" rows="10" required></textarea>
                        <div id="commentsError" class="error" style="display: none;">Comments are required</div>
                    </div>
                    <div class="button-wrapper">
                        <button type="submit" id="submit">Submit</button>
                        <button type="reset" id="clear">Clear</button>
                    </div>
                </form>
          </div>
     </div>
     <script src="https://cdn.jsdelivr.net/npm/dompurify@2.4.0/dist/purify.min.js"></script>
     <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
     <script src="./script/script.js"></script>
</body>
</html>