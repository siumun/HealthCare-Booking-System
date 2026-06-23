import java.util.Scanner;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;
import java.io.*;
import java.util.List;
//Will use BufferedReader because it makes reading each line easy. If use FileReader, I would have to manually process each character, which is harder and longer."

public class HealthcareConsultationBooking {
	private static Scanner input = new Scanner(System.in);//Create a Scanner object to read user input
    private static ArrayList<User> users = new ArrayList<>();//Create an ArrayList to store all registered users
   
    
    //Load patient from file into the 'users' ArrayList
    private void loadPatientFromFile() {
    	try (BufferedReader br = new BufferedReader(new FileReader("patient.txt"))) {
            String textLine;
            while ((textLine = br.readLine()) != null) {
                String[] patientInfo = textLine.split(",");// Split line by comma
                if (patientInfo.length == 4) {  // check 4 thing username, email, phone, password
                    String userName = patientInfo[0];
                    String email = patientInfo[1];
                    String phoneNumber = patientInfo[2];
                    String password = patientInfo[3];
                    User user = new Patient(userName, email, phoneNumber, password); // Create new patient
                    users.add(user);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading from file.");
            e.printStackTrace();
        }
    }
    
    //Load administrator from file into 'users' ArayList
    private void loadAdministratorsFromFile() {
    	
    	try (BufferedReader br = new BufferedReader(new FileReader("administrator.txt"))) {//raed file administrator
            String line;
            while ((line = br.readLine()) != null) {
                String[] adminInfo = line.split(",");
                if (adminInfo.length == 4) {  // check 4 thing username, email, phone, password
                    String userName = adminInfo[0];
                    String email = adminInfo[1];
                    String phoneNumber = adminInfo[2];
                    String password = adminInfo[3];
                    Administrator admin = new Administrator(userName, email, phoneNumber, password);
                    users.add(admin); // Add administrator to users list
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading from administrator file.");
            e.printStackTrace();
        }
    }
    
    //Save user into file (overwrite mode) for user update their information
    private void saveAllUsersToFile() {
    	try (PrintWriter patientWriter = new PrintWriter(new FileWriter("patient.txt", false)); //false = overwrite
    			 PrintWriter adminWriter = new PrintWriter(new FileWriter("administrator.txt", false))) { // false = overwrite
            for (User user : users) {
                if(user instanceof Administrator) {
                	adminWriter.println(user.getUserName()+ "," + user.getEmail() +","+  user.getPhoneNumber() + "," + user.getPassword());
                }else if(user instanceof Patient){
                	 patientWriter.println(user.getUserName() + "," + user.getEmail() + "," + user.getPhoneNumber() + "," + user.getPassword());
                }
            }
        } catch (IOException e) {
            System.out.println("An error occurred while saving users to file.");
            e.printStackTrace();
        }
    }
    

    // Check if an email is already taken
    public boolean isEmailTaken(String email) {
        for (User user : users) { // loop through all users
            if (user.getEmail().equalsIgnoreCase(email)) { // compare emails ignoring case
                return true; // if match found, email is taken
            }
        }
        return false; // if no match found, email is available
    }

    // Check if a username is already taken
    public boolean isUserNameTaken(String userName) {
        for (User user : users) { // loop through all users
            if (user.getUserName().equalsIgnoreCase(userName)) { // compare usernames 
                return true; // if match found, username is taken
            }
        }
        return false; // if no match found, username is available
    }

    
	public static void main(String [] args) {
		HealthcareConsultationBooking app = new HealthcareConsultationBooking();
		app.loadPatientFromFile(); //Load existing users (Patient) from file
		app.loadAdministratorsFromFile(); //Load existing users(administrators) from file
		app.showLogInPage();
	}
	
	//Login / Register Page
	public void showLogInPage() {
		while (true) {
            System.out.println("\n=====WELCOME TO HEALTHCARE BOOKING SYSTEM=====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter Your Choice: ");
            
            String choice = input.nextLine();
            
            if (choice.equals("1")) {
                register();
            } else if (choice.equals("2")) {
                login();
            } else if (choice.equals("3")) {
                System.out.println("Exiting program...");
                break;
            } else {
                System.out.println("\nInvalid choice. Please try again.");
            }
		}
	}
	
	//Register
	public void register() {
		boolean registrationDone = false;
		while(!registrationDone) {
			try {
				System.out.println("Register as a/an: ");
				System.out.println("1. Patient");
				System.out.println("2. Administrator");
				String roleSelect = input.nextLine();
				
				//Parse the input(roleSelect) to an integer)
				int role = Integer.parseInt(roleSelect);
				
				if(role == 1) {
					registerPatient();
					registrationDone = true;
				}else if(role == 2){
					registerAdministrator();
					registrationDone = true;
				}else {
					System.out.println("Invalid number! Please select 1 or 2");
				}
			}catch(Exception e) {// If the input not an integer will be jump to the catch block
				System.out.println("Invalid input. Please enter a valid number");
			}
		}
	}
		
	
	public void registerPatient() {
	    String userName;
	    while (true) {
	        try {
	            System.out.println("Enter username: ");
	            userName = input.nextLine();
	            if (userName.trim().isEmpty()) {
	                throw new Exception("Username cannot be empty or only space.");
	            }else if(isUserNameTaken(userName)) {//check duplicate username
	            	throw new Exception("Username already taken. Please choose another one.");
	            }
	            break; // valid username, break the loop
	        } catch (Exception e) {
	            System.out.println("Error: " + e.getMessage());
	        }
	    }

	    String email;
	    while (true) {
	        try {
	            System.out.println("Enter email: ");
	            email = input.nextLine();
	            if (email.isEmpty()) {
	                throw new Exception("Email cannot be empty!");
	            } else if (!email.contains("@")) {
	                throw new Exception("Email must contain '@'.");
	            } else if (email.contains(" ")) {
	                throw new Exception("Email must not contain spaces.");
	            }else if (isEmailTaken(email)) { // check duplicate email)
	            	 throw new Exception("Email is already registered. Please use another one.");
	            }
	            break; // valid email, break the loop
	        } catch (Exception e) {
	            System.out.println("Error: " + e.getMessage());
	        }
	    }

	    String phoneNumber;
	    while (true) {
	        try {
	            System.out.println("Enter phone number: ");
	            phoneNumber = input.nextLine();
	            if (phoneNumber.isEmpty()) {
	                throw new Exception("Phone number cannot be empty.");
	            } else if (!phoneNumber.matches("\\d+")) {
	                throw new Exception("Phone number must contain only digits.");
	            }
	            break; // valid phone number
	        } catch (Exception e) {
	            System.out.println("Error: " + e.getMessage());
	        }
	    }

	    String password;
	    while (true) {
	        try {
	            System.out.println("Enter password: ");
	            password = input.nextLine();
	            if (password.isEmpty()) {
	                throw new Exception("Password cannot be empty.");
	            }
	            break; // valid password
	        } catch (Exception e) {
	            System.out.println("Error: " + e.getMessage());
	        }
	    }

	    // All inputs are valid — now create the patient
	    User patient = new Patient(userName, email, phoneNumber, password);
	    users.add(patient);
	    System.out.println("Patient registered successfully.");
	    
	    //saveUserToFile
	    savePatientToFile(patient);
	}
	
	// Method to save user information into a file
	private void savePatientToFile(User patient) {
	    try (FileWriter patientWriter = new FileWriter("patient.txt", true);  
	         PrintWriter printPatientWriter = new PrintWriter(patientWriter)) {
	        
	        // Write patient info to file (username,email,phone,password)
	        printPatientWriter.println(patient.getUserName() + "," + patient.getEmail() + "," + patient.getPhoneNumber() + "," + patient.getPassword());
	        
	    } catch (IOException e) {
	        System.out.println("An error occurred while saving user information to file.");
	        e.printStackTrace();
	    }  
	}  

//register as an administrator
	public void registerAdministrator() {
		String userName;
	    while (true) {
	        try {
	            System.out.println("Enter username: ");
	            userName = input.nextLine();
	            if (userName.trim().isEmpty()) {
	                throw new Exception("Username cannot be empty or only space.");
	            }else if(isUserNameTaken(userName)) {
	            	throw new Exception("Username already taken. Please choose another one.");
	            }
	            break; // valid username, break the loop
	        } catch (Exception e) {
	            System.out.println("Error: " + e.getMessage());
	        }
	    }

	    String email;
	    while (true) {
	        try {
	            System.out.println("Enter email: ");
	            email = input.nextLine();
	            if (email.isEmpty()) {
	                throw new Exception("Email cannot be empty!");
	            } else if (!email.contains("@")) {
	                throw new Exception("Email must contain '@'.");
	            } else if (email.contains(" ")) {
	                throw new Exception("Email must not contain spaces.");
	            }else if(isEmailTaken(email)) {
	            	throw new Exception("Email is already registered. Please use another one.");
	            }
	            break; // valid email, break the loop
	        } catch (Exception e) {
	            System.out.println("Error: " + e.getMessage());
	        }
	    }

	    String phoneNumber;
	    while (true) {
	        try {
	            System.out.println("Enter phone number: ");
	            phoneNumber = input.nextLine();
	            if (phoneNumber.isEmpty()) {
	                throw new Exception("Phone number cannot be empty.");
	            } else if (!phoneNumber.matches("\\d+")) {
	                throw new Exception("Phone number must contain only digits.");
	            }
	            break; // valid phone number
	        } catch (Exception e) {
	            System.out.println("Error: " + e.getMessage());
	        }
	    }

	    String password;
	    while (true) {
	        try {
	            System.out.println("Enter password: ");
	            password = input.nextLine();
	            if (password.isEmpty()) {
	                throw new Exception("Password cannot be empty.");
	            }
	            break; // valid password
	        } catch (Exception e) {
	            System.out.println("Error: " + e.getMessage());
	        }
	    }
	    
	    //Check the passcode
	    while (true) {
	        try {
	            System.out.println("Enter administrator passcode: ");
	            String enteredPasscode = input.nextLine();
	            Administrator admin = new Administrator(userName, email, phoneNumber, password);
	            if (!admin.authenticatePasscode(enteredPasscode)) {
	                throw new Exception("Invalid passcode. Please try again.");
	            }
	            users.add(admin);
	            System.out.println("Administrator registered successfully.");
	            
	            //Save to file
	            saveAdministratorsToFile(admin); // Save admin information to 'administrators.txt'
	            break;
	        } catch (Exception e) {
	            System.out.println("Error: " + e.getMessage());
	        }
	    }

	}
	//Save administrator 
	private void saveAdministratorsToFile(Administrator administrator) {
		 try (FileWriter fileWriter = new FileWriter("administrator.txt", true);  // true = append mode
		      PrintWriter printWriter = new PrintWriter(fileWriter)) {
		      printWriter.println(administrator.getUserName() + "," + administrator.getEmail() + "," + administrator.getPhoneNumber() + "," + administrator.getPassword());
		      
		    } catch (IOException e) {
		        System.out.println("An error occurred while saving administrator information to file.");
		        e.printStackTrace();
		    }
	}
	
	// Global variable to hold the logged-in user
	public User currentUser = null;  
	
	//Login
	public void login() {
		System.out.println("=== Login Page ===");
		System.out.println("Enter username (or type 3 to exit): ");
		String userName = input.nextLine();
		
		if("3".equals(userName)) {
			System.out.println("Exiting Program...");
			return; //Exit the login method and the program
		}
		
		System.out.println("Enter password: ");
		String password = input.nextLine();
		
		boolean found = false;
		for(User user: users) {
			if(user.getUserName().equals(userName)&& user.getPassword().equals(password)) {//if
				System.out.println("Login Successfull! Welcome "+ user.getUserName());
				currentUser = user; // Store the current login user
				found = true;
				
				if(user instanceof Patient) {
					patientMainPage();
				}else if(user instanceof Administrator) {
					administratorMainPage();
				}
				break;
			}
		}
		
		if(!found) {
			System.out.println("Invalid username or password. Please try again.");
		}
	}
	
	//Menu for login patient users
	public void patientMainPage(){
		try {
			while(true) {
				System.out.println("===Main Menu===");
				System.out.println("1. Book Appointment");
				System.out.println("2. View Appointment");
				System.out.println("3. Edit Appointment");
				System.out.println("4. Personal Infomation");
				System.out.println("5. Frequently Asked Question (FAQ)");
				System.out.println("6. Review And Feedback");
				System.out.println("7. Log Out");
				System.out.println("Enter Your Choice: ");
				int choice = Integer.parseInt(input.nextLine()); 
				if(choice > 7 || choice < 1) {
					System.out.println("Select only 1 to 7");
				}else {
					switch(choice) {
					case 1: 
						bookingAppointment();
						break;
					case 2:
						viewAppointment();
						break;
					case 3:
						editAppointment();
						break;
					case 4:
						personalInfomation();
						break;
					case 5:
						faq();
						break;
					case 6:
						reviewAndRating();
						break;
					case 7:
						System.out.println("Logging Out...");
						showLogInPage();
					}
				}
				
			}
			
		}catch(Exception e ) {
			System.out.println("Error: "+ e.getMessage());
		}
		
		
	}
	
	//Book Appointment
	public void bookingAppointment() {
		try {
			System.out.println("===Book Appointment===");
			Appointment apt = new Appointment(currentUser); //Create appointment for the current user
			apt.generateAvailableDate(); //generate available date for booking
			apt.showAvailableDate(); //Show available date to user
			//Step1 : choose date
			System.out.println("Enter Date (Example: 2025-04-27) : ");
			String selectedDate = input.nextLine();
			
			if(apt.getAvailableDates().contains(selectedDate)) {//If date is correct then continue step2: choose doctor
				System.out.println("===Doctor===");
				System.out.println("1. Dr Sii");
				System.out.println("2. Dr Wong");
				System.out.println("3. Dr Soo");
				System.out.println("Enter Your Choice: ");
				String doctorChoice = input.nextLine();
				
				String doctorName = "";
				if(doctorChoice.equals("1")) {
					doctorName ="Dr Sii";
				}else if(doctorChoice.equals("2")) {
					doctorName = "Dr Wong";
				}else if(doctorChoice.equals("3")) {
					doctorName = "Dr Soo";
				}else {
					System.out.println("Invalid Choice!");
				}
				
				List<String> doctorAvailableSlot = Administrator.loadTimeSlotFromFile(doctorName);
				
				//Step3: Choose doctor available time slot
				if(doctorAvailableSlot.isEmpty()) {
					System.out.println("No available slot for "+ doctorName);
				return;
				}
				
				//show selected doctor time slot
				System.out.println("===Available Time Slot for "+ doctorName + ": ===");
				for(int i = 0; i < doctorAvailableSlot.size(); i++) {
					System.out.println((i+1)+ ". " + doctorAvailableSlot.get(i));
				}
				
				//ask to choose
				System.out.println("Enter the number of your prefered time slot: ");
				int timeSlotChoice = input.nextInt();
				input.nextLine(); // consume newline
				
				if(timeSlotChoice < 1 || timeSlotChoice > doctorAvailableSlot.size()) {
					System.out.println("Invalid time slot selected!");
					return;
				}
				
				//from int change to string to match the method bookAppointment
				String selectedTime = doctorAvailableSlot.get(timeSlotChoice -1);
				
				//Step 4: book the appointment
				apt.bookAppointment(selectedDate, selectedTime);
				apt.setDoctorName(doctorName);
				apt.saveAppointmentToFile();
				System.out.println("Your Appointment booked successfully!");
				System.out.println("Your Booking ID is "+ apt.getBookingId());
				makeRegisterPayment();
			}else {
				throw new Exception("Selection of date is error!");
			}
		}catch(Exception e) {
			System.out.println("Error: "+ e.getMessage());
		}
		
	}
	
	//Make Payment
	public void makeRegisterPayment() {
		try {
			double fee = 50.00;
			System.out.println("===Payment===");
			 System.out.println("Registration Fee: RM " + fee);
			 System.out.println("Please choose a payment method:");
		        System.out.println("1. Credit Card");
		        System.out.println("2. Online Banking");
		        System.out.println("3. E-Wallet");
		        System.out.println("4. Bank Transfer");
		        System.out.println("Enter Your Choice: ");
		        int paymentChoice = input.nextInt();
		        input.nextLine();
		        
		        switch (paymentChoice) {
	            case 1:
	                System.out.println("Processing credit card payment of: RM" + fee);
	                System.out.println("Payment successful...");
	                System.out.println("Going back to main menu...");
	                patientMainPage();
	                break;
	            case 2:
	                System.out.println("Processing online banking payment of: RM" + fee);
	                System.out.println("Payment successful...");
	                System.out.println("Going back to main menu...");
	                patientMainPage();
	                break;
	            case 3:
	                System.out.println("Processing e-wallet payment of: RM" + fee);
	                System.out.println("Payment successful...");
	                System.out.println("Going back to main menu...");
	                patientMainPage();
	                break;
	            case 4:
	                System.out.println("Processing bank transfer payment of: RM" + fee);
	                System.out.println("Payment successful...");
	                System.out.println("Going back to main menu...");
	                patientMainPage();
	                break;
	            default:
	                System.out.println("Invalid choice. Please try again.");
	        }

		}catch(Exception e) {
			System.out.println("Error: " + e.getMessage());
			 input.nextLine(); 
		}
		
	}
	
	//View Appointment
	public void viewAppointment() {
		System.out.println("===Appointment===");
		System.out.println("Booking ID | User Name | Email | Phone Number | Doctor Name| Date | Time");
		Appointment.viewOwnAppointment(currentUser.getEmail());
		System.out.println("Enter 1 back to main menu: ");
		String back = input.nextLine();
		if(back.equals("1")) {
			patientMainPage();
		}else {
			System.out.println("Invalid Input!");
		}
	}
	
	//Edit Appointment
	public void editAppointment() {
		System.out.println("===Edit Appointment===");
		
		//1.read appointment and store into arraylist
		List<String> userAppointment = new ArrayList<>(); //List to store current user booked appointment
		try (BufferedReader appointmentReader = new BufferedReader( new FileReader("Appointments.txt"))){
			String textLine;
			while((textLine = appointmentReader.readLine()) != null) {
				String [] session = textLine.split(" \\| ");
				
				if(session.length>= 7 &&session[1].equals(currentUser.getUserName())) {
					userAppointment.add(textLine);
				}
			}
		}catch(IOException e) {
			System.out.println("Error Reading Appointment!");
			return;
		}
		
		if(userAppointment.isEmpty()) {
			System.out.println("No appointments found!");
			return;
		}
		//2.Display and select which appointment to edit
		System.out.println("Select the appointment to modify");
		for(int i=0; i < userAppointment.size(); i++) {
			System.out.println((i+1)+ ". "+ userAppointment.get(i));
		}
		System.out.println("Enter Your Choice: ");
		int aptChoice = input.nextInt();
		input.nextLine();
		
		if(aptChoice < 1 || aptChoice > userAppointment.size()) {
			System.out.println("Invalid Choice!");
		}
		
		String selectedBookedAppointment = userAppointment.get(aptChoice -1);
		String [] details = selectedBookedAppointment.split(" \\| ");
		String oldDoctor = details[4];
		String oldDate =details[5];
		String oldTime = details[6];
		
		//3 ask foe new doctor , date and time
		Appointment apt = new Appointment(currentUser); 
	    apt.generateAvailableDate();                    // Generate available dates
	    apt.showAvailableDate();                        // Show available dates
		System.out.println("Enter new appointment date(yyyy--MM-dd): ");
		String newDate = input.nextLine();
		
		if (!apt.getAvailableDates().contains(newDate)) {
	        System.out.println("Invalid date selected!");
	        return;
	    }
		
		System.out.println("===Doctor===");
		System.out.println("1. Dr Sii");
		System.out.println("2. Dr Wong");
		System.out.println("3. Dr Soo");
		System.out.println("Enter Your Choice: ");
		String newDoctor = input.nextLine();
		
		String newDoctorName = "";
		if(newDoctor.equals("1")) {
			newDoctorName ="Dr Sii";
		}else if(newDoctor.equals("2")) {
			newDoctorName = "Dr Wong";
		}else if(newDoctor.equals("3")) {
			newDoctorName = "Dr Soo";
		}else {
			System.out.println("Invalid Choice!");
		}
		
		List<String> doctorAvailableSlot = Administrator.loadTimeSlotFromFile(newDoctorName);
		
		//Choose doctor available time slot
		if(doctorAvailableSlot.isEmpty()) {
			System.out.println("No available slot for "+ newDoctorName);
		return;
		}
		
		//show selected doctor time slot
		System.out.println("===Available Time Slot for "+ newDoctorName + ": ===");
		for(int i = 0; i < doctorAvailableSlot.size(); i++) {
			System.out.println((i+1)+ ". " + doctorAvailableSlot.get(i));
		}
		
		//ask to choose
		System.out.println("Enter the number of your prefered time slot: ");
		int newTime = input.nextInt();
		input.nextLine(); // consume newline
		
		if(newTime < 1 || newTime > doctorAvailableSlot.size()) {
			System.out.println("Invalid time slot selected!");
			return;
		}
		
		//from int change to string to match the method bookAppointment
		String selectedNewTime = doctorAvailableSlot.get(newTime -1);
		
		String modifyUser = currentUser.getUserName();
		Appointment.modifyAppointment(modifyUser, oldDoctor, oldDate, oldTime, newDoctorName, newDate, selectedNewTime);
		System.out.println("Update Successfullt!");
		
		String back ="";
		do {
			System.out.println("Enter 1 back to main menu: ");
			back=input.nextLine();
			if(back.equals("1")) {
				patientMainPage();
			}else {
				System.out.println("Invalid Input!");
			}
		}while(!back.equals("1"));
	}
	
	//View & Edit personal Information
	public void personalInfomation() {
		if(currentUser != null) {
			try {
				//show current user personal information
				System.out.println("===Personal Information===");
				System.out.println("User Name: "+ currentUser.getUserName());
				System.out.println("Email: "+ currentUser.getEmail());
				System.out.println("Phone Number: "+ currentUser.getPhoneNumber());
				System.out.println("1. Edit Personal Information");
				System.out.println("2. Back to Menu");
				System.out.println("Enter Your Choice: ");
				int choice =Integer.parseInt(input.nextLine());
				
				if(choice == 1) {
					System.out.println("1. Change Password");
					System.out.println("2. Update Phone Number");
					System.out.println("3. Update Email");
					System.out.println("4. Back to Main Menu");
					System.out.println("Enter Your Choice: ");
					int choiceEdit = Integer.parseInt(input.nextLine());
					
					if(choiceEdit == 1) {
						System.out.println("Enter You New Password: ");
						String newPassword = input.nextLine(); //Get new password
						if (newPassword.isEmpty()) {
			                throw new Exception("Password cannot be empty.");
			            }
						currentUser.setPassword(newPassword); //Set new password
						saveAllUsersToFile(); // save changes
						System.out.println("Password update successfully!");
						
				}else if(choiceEdit == 2) {
					System.out.println("Update Your Phone Number: ");
					String newPhoneNumber = input.nextLine(); //input new phone number
					if (newPhoneNumber.isEmpty()) {
		                throw new Exception("Phone number cannot be empty.");
		            } else if (!newPhoneNumber.matches("\\d+")) {
		                throw new Exception("Phone number must contain only digits.");
		            }
					currentUser.setPhoneNumber(newPhoneNumber); // Set phone number
					saveAllUsersToFile(); // save changes
					System.out.println("Phone number update successfully!");
					
				}else if(choiceEdit == 3) {
					System.out.println("Enter Your New Email: ");
					String newEmail = input.nextLine();
					if (newEmail.isEmpty()) {
		                throw new Exception("Email cannot be empty!");
		            } else if (!newEmail.contains("@")) {
		                throw new Exception("Email must contain '@'.");
		            } else if (newEmail.contains(" ")) {
		                throw new Exception("Email must not contain spaces.");
		            }else if(isEmailTaken(newEmail)) {
		            	throw new Exception("Email is already registered. Please use another one.");
		            }
					currentUser.setEmail(newEmail);
					saveAllUsersToFile(); // save changes
					System.out.println("Email update successfully!");
				}else if(choiceEdit == 4) {
					System.out.println("Returning to Main Menu...");
					return; //Exit 
				}
			}else if(choice == 2) {
				//Go back to menu
				System.out.println("Going Back to Main Menu...");
				return;
			}else {
				throw new Exception("Invalid choice. Returning to Personal Infomation...");
			}
			
		}catch(Exception e) {
			System.out.println("Error: "+ e.getMessage());
		}
	   }
	}
	
	//Frequently Asked Question (FAQ)
	public void faq() {
		//Create 2 list, one to store question and one to store answer
		List<String> questionProvide = new ArrayList<>();
		List<String> answer = new ArrayList<>();
		
		try {//open FAQ file to read
			BufferedReader qnaReader = new BufferedReader(new FileReader("FAQ.txt"));
			String textLine;
			
			while((textLine = qnaReader.readLine())!= null ){
				String [] session = textLine.split("\\|", 2); //Split into two session,question and answer identify by "|"
				if(session.length == 2) {
					questionProvide.add(session[0]);//Add question into list
					answer.add(session[1]);//Add answer into list
				}
			}
			qnaReader.close(); //Close the file after read
			
			while(true) {
				System.out.println("===Frequently Asked Question (FAQ)===");
				for(int i =0; i < questionProvide.size(); i++) {//Show the question
					System.out.println(questionProvide.get(i));
				}
				System.out.println("Enter the number to view the answer: ");
				int qChoice = input.nextInt();
				input.nextLine();// consume new line after input
				
				if(qChoice > 0 && qChoice <= questionProvide.size()) {
					System.out.println("Answer: "+ answer.get(qChoice - 1));
					System.out.println("Enter 1 back to FAQ question or enter 2 back to main menu: ");
					String back = input.nextLine();
					
					if(back.equals("2")) {
						break; //exit FAQ
					}else if(!back.equals("1")){
						 System.out.println("Invalid number!");
					}
				}else {
					System.out.println("Invalid number!");
				}
			}
		}catch(Exception e) {
			System.out.println("Error: "+ e.getMessage());
		}
	}
	
	//View Review and Make Rating
	public void reviewAndRating() {
		System.out.println("===Review & Rating===");
		ReviewAndRating.viewReview();
		System.out.println("1. Make a review and rating");
		System.out.println("2. Back to menu");
		System.out.println("Enter Your Choice: ");
		String choice = input.nextLine();
		
		if(choice.equals("1")) {
			System.out.println("Comment:");
			String comment = input.nextLine();
			System.out.println("Rating (1-5): ");
			int rating;
			
			try {
				rating =Integer.parseInt(input.nextLine());
				if(rating < 1 || rating > 5) {
					System.out.println("Rating must be between 1 to 5!");
				}
				
				ReviewAndRating.writeReviewToFile(currentUser, comment, rating);
	
			}catch(Exception e) {
				System.out.println("Error: "+ e.getMessage());
			}
			
			String back ="";
			do {
				System.out.println("Enter 1 back to menu: ");
				back= input.nextLine();
				 patientMainPage();
				
				if(!back.equals("1")) {
					System.out.println("Invalis Input!");
				}
			}while(!back.equals("1"));
			
		}else if(choice.equals("2")) {
			patientMainPage();
		}else {
			System.out.println("Invalid choice. Please enter 1 or 2.");
		}
	}
	//When login as an administrator will login into administrator page
	public void administratorMainPage() {
		try {
			System.out.println("===Main Menu===");
			System.out.println("1. View Patient Information");
			System.out.println("2. View Patient Booking");
			System.out.println("3. Manage Doctor Time Slot");
			System.out.println("4. Log Out");
			System.out.println("Enter Your Choice: ");
			int choice = Integer.parseInt(input.nextLine());
			if(choice == 1) {
				viewPatientInformation();
			}else if(choice == 2) {
				viewPatientBooking();
			}else if(choice == 3) {
				manageDoctorTimeSlot();
			}else if(choice == 4) {
				System.out.println("Logging Out...");
				showLogInPage();
			}else {
				System.out.println("Invalid Input!");
			}
		}catch(Exception e) {
			System.out.println("Error: "+ e.getMessage());
		}
		
	}
	
	//View patient information
	public void viewPatientInformation() {
		System.out.println("===Patient Information===");
		System.out.println("User Name , Email , Phone Number");
		try {
			File patientInfoFile = new File("patient.txt");
			
			//check have the file or not
			if(!patientInfoFile.exists()) {
				throw new Exception("File not found!");
			}else {
				try(Scanner readFile = new Scanner(patientInfoFile)){
					while(readFile.hasNextLine()) {//with something in next line
						String [] patientData = readFile.nextLine().split(",");// Read a line and separate them with commas and put them into the array
						System.out.println(patientData[0] + " , "+ patientData[1] + " , "+ patientData[2]); // show first, second and third data which are username, email and phone number, due to password is patient privacy so it don't show out
					}
				}
				String backInput;
				do {
					System.out.println("Press 1 to go back to the menu:");
                    backInput = input.nextLine();

                    if (backInput.equals("1") ) {
                        System.out.println("Going back to the main menu...");
                        administratorMainPage(); 
                    }
                    
                    System.out.println("Invalid input! Please press '1' to go back to the menu.");
                } while (backInput != "1") ;
                	
             
			}
		}catch(Exception e) {
			System.out.println("Error: "+ e.getMessage());
		}
	}
	
	//View Patient booking
	public void viewPatientBooking() {
		try {
			String viewSelection ="";
			do {
				System.out.println("===Patient Booking===");
				System.out.println("1. View All");
				System.out.println("2. View By Doctor");
				System.out.println("Enter Your Choice: ");
				viewSelection = input.nextLine();
				if(viewSelection.equals("1")) {//View all booking
					System.out.println("===All Appointment===");
					Appointment.viewAllAppointment();
					String backInput;
					do {
						System.out.println("Press 1 to go back to the menu:");
	                    backInput = input.nextLine();

	                    if (backInput.equals("1") ) {
	                        System.out.println("Going back to the main menu...");
	                        administratorMainPage(); 
	                    }else {
	                    	System.out.println("Invalid input! Please press 1 to go back to the menu: ");
	                    }
	                } while (backInput != "1") ;
					
					
				}else if(viewSelection.equals("2")) {//view specific doctor booking
					String doctorChoice = "";
				    String doctorName = "";
				    boolean validDoctor = false;
					
					do {
						System.out.println("===Doctor===");
						System.out.println("1. Doctor Sii");
						System.out.println("2. Doctor Wong");
						System.out.println("3. Doctor Soo");
						System.out.println("Enter Your Choice: ");
						doctorChoice = input.nextLine();
						
						
						switch(doctorChoice) {
						case "1":
							doctorName = "Dr Sii";
							validDoctor = true;
							break;
						case "2":
							doctorName = "Dr Wong";
							validDoctor = true;
							break;
						case "3":
							doctorName = "Dr Soo";
							validDoctor = true;
							break;
							default:
								System.out.println("Invalid Choice!");
								
						}
					}while(!validDoctor);
					
					Appointment.viewAppointmentByDoctor(doctorName);
					String backInput;
					do {
						System.out.println("Press 1 to go back to the menu:");
	                    backInput = input.nextLine();

	                    if (backInput.equals("1") ) {
	                        System.out.println("Going back to the main menu...");
	                        administratorMainPage(); 
	                    }
	                    
	                    System.out.println("Invalid input! Please press '1' to go back to the menu.");
	                } while (backInput != "1") ;
				}else {
					System.out.println("Invalid input!");
				}
			}while(!viewSelection.equals("1") && !viewSelection.equals("2"));

		}catch(Exception e) {
			System.out.println("Error: "+ e.getMessage());
		}
		
	}
	
	//Manage doctor time slot
	public void manageDoctorTimeSlot() {
		System.out.println("===Manage Doctor Time Slot===");
		while(true) {
			System.out.println("1. Add Time Slot");
			System.out.println("2. Remove Time Slot");
			System.out.println("3. View Doctor Time Slot");
			System.out.println("4. Back to Menu");
			System.out.println("Please Enter Your Choice: ");
			
			try {
				int adminChoice = Integer.parseInt(input.nextLine());
				//Add time slot
				if(adminChoice == 1) {//add doctor time slot
					
					String chooseDoctor;
					String doctorName = "";
					String timeSlot = "";
					boolean doctorValid = false;
					do {
						System.out.println("===Doctor===");
						System.out.println("1. Dr Sii");
						System.out.println("2. Dr Wong");
						System.out.println("3. Dr Soo");
						System.out.println("Please Enter Your Choice: ");
						chooseDoctor = input.nextLine();
						
						
						if(chooseDoctor.equals("1")) {
							doctorName = "Dr Sii";
							doctorValid = true;
						}else if(chooseDoctor.equals("2")) {
							doctorName = "Dr Wong";
							doctorValid = true;
						}else if(chooseDoctor.equals("3")) {
							doctorName = "Dr Soo";
							doctorValid = true;
						}else {
							System.out.println("Invalid choice!");
						}
					}while(!doctorValid);
						
					System.out.println("Enter Time Slot to Add (Example: 9:00AM - 9:15AM): ");
					timeSlot = input.nextLine();
					Administrator.addTimeSlot(doctorName, timeSlot);
					
					
					String back = "";
					do {
						System.out.println("Enter 1 back to main menu: ");
						back = input.nextLine();
						
						if(!back.equals("1")) {
							System.out.println("Invalid Input!");
						}
					}while(!back.equals("1"));
					
					administratorMainPage();
					
				}else if(adminChoice == 2) {//Remove Time Slot
					String doctorName = "";
					boolean doctorValid = false;
					String chooseDoctor="";
					do {
						System.out.println("===Doctor===");
						System.out.println("1. Dr Sii");
						System.out.println("2. Dr Wong");
						System.out.println("3. Dr Soo");
						System.out.println("Please Enter Your Choice: ");
						chooseDoctor = input.nextLine();
						
						
					    if (chooseDoctor.equals("1")) {
					        doctorName = "Dr Sii";
					        doctorValid = true;
					        
					    } else if (chooseDoctor.equals("2")) {
					        doctorName = "Dr Wong";
					        doctorValid = true;
					    } else if (chooseDoctor.equals("3")) {
					        doctorName = "Dr Soo";
					        doctorValid = true;
					    } else {
					        System.out.println("Invalid choice!");
					    }
					}while(!doctorValid);
					
				    List<String> timeSlots = Administrator.loadTimeSlotFromFile(doctorName); //Show the time slot
				    
				    if (timeSlots.isEmpty()) {
				        System.out.println("No time slots available for " + doctorName);
				        continue; //Go back
				    }
				    System.out.println("=== Available Time Slots ===");
				    for (int i = 0; i < timeSlots.size(); i++) {
				        System.out.println((i + 1) + ". " + timeSlots.get(i));
				    }
				    int Index;
				    boolean indexTrue = false;
				    do {
				    	System.out.println("Enter the number of the time slot you want to remove (Example: 1): ");
					    Index =Integer.parseInt(input.nextLine());
					    
					    if(Index < 1 || Index >timeSlots.size()) {
					    	System.out.println("Invalid time slot selection!");
					    }else {
					    	String selectedTimeSlot = timeSlots.get(Index - 1); // because the first  1. is store in [0]
					    	indexTrue = true;
					    	Administrator.removeTimeSlot(doctorName, selectedTimeSlot);
					    }
				    }while(!indexTrue);
				    
				    String back = "";
					do {
						System.out.println("Enter 1 back to main menu: ");
						back = input.nextLine();
						
						if(!back.equals("1")) {
							System.out.println("Invalid Input!");
						}
					}while(!back.equals("1"));
					
					administratorMainPage();

				}else if(adminChoice == 3) {//View all doctor time slot
					
					String chooseDoctor ="";
					String doctorName = "";
					boolean doctorValid = false;
					
					do {
						System.out.println("===Doctor===");
						System.out.println("1. Dr Sii");
						System.out.println("2. Dr Wong");
						System.out.println("3. Dr Soo");
						System.out.println("Please Enter Your Choice: ");
						chooseDoctor = input.nextLine();
						
						
					    if (chooseDoctor.equals("1")) {
					        doctorName = "Dr Sii";
					        doctorValid = true;
					    } else if (chooseDoctor.equals("2")) {
					        doctorName = "Dr Wong";
					        doctorValid = true;
					    } else if (chooseDoctor.equals("3")) {
					        doctorName = "Dr Soo";
					        doctorValid = true;
					    } else {
					        System.out.println("Invalid choice!");
					    }
					}while(!doctorValid);
					
				    Administrator.showDoctorTimeSlots(doctorName);//call to show doctor time slot
				    
				    String back = "";
				    boolean backValid = false;
					do {
						 System.out.println("Enter 1 Back to Main Menu: ");
						    back = input.nextLine();
						    if(back.equals("1")) {
						    	backValid = true;
						    	System.out.println("Going back to Main Menu...");
						    	administratorMainPage();
						    }else {
						    	System.out.println("Invalid input!");
						    }
					}while(!backValid);
				   
				}else if(adminChoice == 4) {
					System.out.println("Going back to Main Menu...");
					administratorMainPage();
				}
			}catch(Exception e) {
				System.out.println("Error: "+ e.getMessage());
			}
		}
		
	}
}
