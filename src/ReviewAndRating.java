import java.io.*;
public class ReviewAndRating {
	
	//view review
	public static void viewReview() {
		
		File reviewFile = new File("Review.txt");//Create a new File for review
		
		if(!reviewFile.exists()){//if don't have this file
			System.out.println("No Review available yet");
			return; //Go back
		}
		
		System.out.println("Health Care Consultation Review:");
		try(BufferedReader reviewReader = new BufferedReader(new FileReader(reviewFile))){//Read review file
			String textLine;
			boolean found = false;
			
			while((textLine = reviewReader.readLine()) != null){
				found = true;//when review file is not empty
				System.out.println(textLine);
			}
			
			if(!found) {//if no review found
				System.out.println("No review available");
			}
		}catch(IOException e) {
			System.out.println("Error reading Review!");
		}
	}
	
	// write review into review file
	public static void writeReviewToFile(User currentUser, String comment, int rating) {
		String userName =currentUser.getUserName(); //pass by parameter from HealthcareConsultationBooking
		try(BufferedWriter reviewWriter = new BufferedWriter(new FileWriter("Review.txt", true))){// new content will be added
			
			reviewWriter.write("User Name: "+ userName);
			reviewWriter.newLine();// Enter a new line
			reviewWriter.write("Rating: " + rating);
			reviewWriter.newLine();
			reviewWriter.write("Comment: "+ comment);
			reviewWriter.newLine();
			reviewWriter.write("----------------------------------------------------------------------------------");
			System.out.println("Review successfuly!");
		}catch(IOException e) {
			System.out.println("Error Saving Review!");
		}
	}

}
