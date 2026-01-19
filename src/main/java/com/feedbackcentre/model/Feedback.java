package com.feedbackcentre.model;


public class Feedback {
   String name;
   String email;
   int rating;
   String comments;

    public Feedback(String name,String email,int rating,String comments) {
          this.name=name;
          this.email=email;
          this.rating=rating;
          this.comments=comments;
    }
   
    public void setName(String name){
          this.name=name;
    }

    public void setEmail(String email){
          this.email=email;
    }

    public void setRating(int rating){
          this.rating=rating;
    }

    public void setComment(String comment){
          this.comments=comment;
    }

    public String getComment(){
     return comments;
    }
    public String getEmail(){
     return email;
    }
    public String getName(){
     return name;
    }

    public int getRating(){
     return rating;
    }
   
}

     