import java.time.LocalDate; // Import LocalDate to work with dates
import java.time.format.DateTimeFormatter; // Import DateTimeFormatter for formatting dates
import java.util.ArrayList; //Store array list
import java.util.Random; //Generate random booking id
import java.io.FileWriter;//FileWriter to write characters to a file
import java.io.BufferedWriter;//BufferedWriter to write text to a file efficiently
import java.io.IOException;//IOException to handle errors that may happen during file operations
import java.io.BufferedReader;// use BufferedReader because it makes reading each line easy instead of filereader for some case
import java.io.FileReader;
import java.util.List;

public class Appointment {
	
	//instance variable
	private int bookingId;
	private User patient;
	private String date;
	private String time;
	private String doctorName;
	private ArrayList<String> availableDates; // Store the next 10 days date
	
	//Constructor
	public Appointment(User patient) {
		this.bookingId = generateRandomBookingId(); //Generate random booking ID
		this.patient = patient;
		this.availableDates = new ArrayList<>();
	}
	
	// Method to generate a random booking ID between 001 and 999
    private int generateRandomBookingId() {
        Random random = new Random();
        // Generate a random number between 1 and 999
        int randomBookingId = random.nextInt(999) + 1;
        return randomBookingId; // Return the booking ID
    }
	
	//getter
	public int getBookingId() {
		return bookingId;
	}
	
	public User getPatient() {
		return patient;
	}
	
	public String getDate() {
		return date;
	}
	
	public String getTime() {
		return time;
	}
	
	public String getDoctorName() {
		return doctorName;
	}
	
	public ArrayList<String> getAvailableDates(){
		return availableDates;
	}
	
	//setter 
	public void setDate(String date) {
		this.date = date;
	}
	
	public void setTime(String time) {
		this.time = time;
	}
	
	public void setDoctorName(String doctorName) {
		this.doctorName = doctorName;
	}
	
	//Method for Appointment
	public void bookAppointment(String date, String time) {
		this.date = date;
		this.time = time;
		
	}
	
	//Generate the next 10 days available date
	public void generateAvailableDate() {
		LocalDate today = LocalDate.now(); //Get current date
		availableDates.clear(); // Clear previous dates before generating new ones
		for(int i = 1; i <= 10; i++) {
			availableDates.add(today.plusDays(i).format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
			}
		}
	
	//Show available date
	public void showAvailableDate() {
		System.out.println("Available date: ");
		for(String date: availableDates) {
			System.out.println(" - "+ date);
			}
		}
	
	//Create a file and store all patient appointment inside
	public void saveAppointmentToFile() {
		try (BufferedWriter writeAppointment = new BufferedWriter(new FileWriter("Appointments.txt", true))){
			String record = String.format("%03d | %s | %s | %s | %s | %s | %s", bookingId, patient.getUserName(), patient.getEmail(), patient.getPhoneNumber(), doctorName, date, time);
			writeAppointment.write(record);
			writeAppointment.newLine();
		}catch(IOException e) {
			System.out.println("Error saving appointment to file! ");
		}
	}
	
	//View all the appointment (for administrator)
	public static void viewAllAppointment() {
		try(BufferedReader readAppointment = new BufferedReader (new FileReader("Appointments.txt"))){
			String textLine;
			while((textLine = readAppointment.readLine()) != null) {//when inside is not empty
				System.out.println(textLine);
			}
				
		}catch(IOException e) {
			System.out.println("Error reading Appointment file!");
		}
	}
	
	//View appointment (by doctor)
	public static void viewAppointmentByDoctor(String doctorName) {
		try(BufferedReader readAppointment = new BufferedReader (new FileReader("Appointments.txt"))){
			String textLine;
			boolean found = false;
			System.out.println("===Appointment for "+ doctorName + "===");
			
			while((textLine= readAppointment.readLine()) != null) {
				if(textLine.contains("| "+ doctorName + " |")) {//With the same doctor name only show
					System.out.println(textLine);
					found = true;
				}
			}
			
			if(!found) {
				System.out.println("No appointments found for "+ doctorName);
			}
		}catch(IOException e) {
			System.out.println("Error reading Appointment");
		}
	}
	
	//View own appointment (for patient) identify by email
	public static void viewOwnAppointment(String userEmail) {
		try(BufferedReader readAppointment = new BufferedReader(new FileReader("Appointments.txt"))){
			String textLine;
			boolean found = false;
			
			while((textLine = readAppointment.readLine()) != null) {
				if(textLine.contains(userEmail)) {
					System.out.println(textLine);
					found = true;
				}
			}
			if(!found) {
				System.out.println("No Appointment Found");
			}
		}catch(IOException e) {
			System.out.println("Error reading Appointment file!");
		}
	}
	
	//Method to modify an appointment
	public static void modifyAppointment(String userName, String oldDoctor, String oldDate, String oldTime, String newDoctor, String newDate, String newTime) {
		List<String> modifyAppointment = new ArrayList<>();// List to store the updated appointments
		 boolean found = false; // to check weather can found the file
		 
		 try(BufferedReader appointmentRead = new BufferedReader(new FileReader("Appointments.txt"))){//Read the file
			 String textLine;
			 
			 while((textLine = appointmentRead.readLine()) != null) {
				 String [] session = textLine.split(" \\| ");// split the line with "|"
				 if(session.length >= 7 && session[1].equals(userName) && session[4].equals(oldDoctor) && session[5].equals(oldDate)&& session[6].equals(oldTime)) {
					 found = true;
					 String updatedLine = String.format("%s | %s | %s | %s | %s | %s | %s",session[0], session[1], session[2], session[3], newDoctor, newDate, newTime); // Update date and time
	                    modifyAppointment.add(updatedLine);
				 }else {
					 modifyAppointment.add(textLine); // unchanged appointment 
				 }
			 }
		 }catch(IOException e) {
			 System.out.println("Error reading file");
			 return; // Exit method
		 }
		 
		 if(!found) {
			 System.out.println("No appointment found for user: "+ userName);
		 }
		 
		 //write inside the file
		 try(BufferedWriter updateWriter = new BufferedWriter (new FileWriter("Appointments.txt"))){
			 
			 for(String updatedLine : modifyAppointment) {
				 updateWriter.write(updatedLine);
				 updateWriter.newLine();
			 }
		 }catch(IOException e) {
			 System.out.println("Error writting file");
		 }
	}

}
