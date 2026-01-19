$(document).ready(function init(){
	
		$("#home").on("click",()=>{
			window.location.href="feedbackForm.jsp";
		});
		
		$("#list").on("click",()=>{
			$.ajax({
				url:"/FeedbBackCentre/FeedbackServlet",
				method: "GET",
				success: (response)=>{
					if(response){
						window.location.href="/FeedbBackCentre/FeedbackServlet";
					}
					else{
						window.location.href="error.jsp";	
					}	
				},
				error: (err)=>{
					console.log("Error : "+err);
					window.location.href="error.jsp";
				}
			})
		});
		
     const form=$("#feedbackForm");
     form.on("submit",(e)=>{
          e.preventDefault();
          isValidForm=true;
          const name=$("#name");
          const email=$("#email")[0];
          const rating=$("#rating");
          const comments=$("#comments");
          const popupOverlay = $('#popupOverlay');
          const confirmBtn = $('#confirmBtn');
          const cancelBtn = $('#cancelBtn');

          if(!name.val().trim()){
               $("#nameError").show();
               isValidForm=false;
          }
          else{
               $("#nameError").hide();
          }

          if(!email.validity.valid){
               $("#emailError").show();
               isValidForm=false;
          }
          else{
               $("#emailError").hide();
          }

          if(!rating.val()){
               $("#ratingError").show();
               isValidForm=false;
          }
          else{
               $("#ratingError").hide();
          }

          if(!comments.val().trim()){
               $("#commentsError").show();
               isValidForm=false;
          }
          else{
               $("#commentsError").hide();
          }

          if(isValidForm){
               popupOverlay.css('display','flex');
          }

          confirmBtn.on('click', () => {
                const sanitizedName = DOMPurify.sanitize(name.val());
	            const sanitizedEmail = DOMPurify.sanitize(email.value);  
	            const sanitizedRating = DOMPurify.sanitize(rating.val());
	            const sanitizedComments = DOMPurify.sanitize(comments.val());
	
	            $.ajax({
	                url: '/FeedbBackCentre/FeedbackHandler',  
	                method: 'POST',
	                data: {
	                    name: sanitizedName,
	                    email: sanitizedEmail,
	                    rating: sanitizedRating,
	                    comments: sanitizedComments
	                },
	                success: (response)=>{
						if(response==="success"){
							window.location.href="success.jsp";
						}
						else{
							window.location.href="error.jsp";
						}
					},
					error: (err)=>{
						console.log("Error : "+err);
						window.location.href="error.jsp";
					}
	            }); 
	            $("#clear").click();
               popupOverlay.hide();
           });
       
           cancelBtn.on('click', () => {
               popupOverlay.hide();
           });
     
          popupOverlay.on('click', (e) => {
               if (e.target === popupOverlay[0]) {
                   popupOverlay.hide();
               }
           });
     })
});