package com.feedbackcentre.model;

import java.util.regex.Pattern;

public class FeedbackUtil {
     public static boolean isValidEmail(String email){
          String regex="^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
          return Pattern.matches(regex,email);
     }

     public static boolean isValidRating(int rating){
          return rating>=1&&rating<=5;
     }
}
