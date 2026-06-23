import java.util.ArrayList; // Store Array list
import java.io.*;
import java.util.List; // Import List from java.util

public class Administrator extends User{
	//instance variable
	private String passcode = "ABC123"; // User should use passcode to register as an administrator
	private static final String FILE_PATH = "doctor_time_slot/"; // A folder with store all doctor time slot separate with doctor, like dr sii, dr wong, and doctor soo
	
	//Constructor
	public Administrator(String userName, String email, String phoneNumber, String password) {
		super(userName, email, phoneNumber, password);
	}
	
	//Check passcode before allowing register as an administrator
	public boolean  authenticatePasscode(String passcode) {
		return this.passcode.equals(passcode); // Compares the entered passcode with the stored one and returns true if they match
	}
	
	//Create the folder to store doctor time slot if it doesn't exist
	public static void createDoctorFolder() {
		File doctorFolder = new File(FILE_PATH);
		if(!doctorFolder.exists()) {// If the folder does not exist
			doctorFolder.mkdir();// Create the folder
		}
	}
	
	//Save time slots for a specific doctor to their respective file
	private static void saveTimeSlotsToFile(String doctorName, List<String> doctorTimeSlots) {
		try(BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH + doctorName+ ".txt"))){// 
			//Open the file for writing (create or overwrite the file)
			for(String slot: doctorTimeSlots) {//Loop the time slot
				writer.write(slot);//write the time slot into file
				writer.newLine();//write a new line after each slot
			}
		}catch(IOException e) {
			System.out.println("Error writting to file.");
		}
	}
	
	//Load time slots for a specific doctor from their respective file
	public static List<String> loadTimeSlotFromFile(String doctorName){
		List<String> timeSlots = new ArrayList<>(); // List to store time slots
		
		File doctorTimeSlotFile = new File(FILE_PATH + doctorName + ".txt"); // Create file for doctor to store their own time slot
		
		if (!doctorTimeSlotFile.exists()) {
	        // File doesn't exist yet, no need to read, just return empty list
	        return timeSlots;
	    }
		try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH + doctorName + ".txt"))) {// Open doctor time slot file to read
            String textLine;
            while ((textLine = reader.readLine()) != null) { // Read each line from the file
                timeSlots.add(textLine); // Add the time slot to the list
            }
        } catch (IOException e) {
            System.out.println("Error reading from file."); 
        }
        return timeSlots; // Return the list of time slots
	}
	
    // Add a new time slot for a specific doctor
    public static void addTimeSlot(String doctorName, String timeSlot) {
    	createDoctorFolder();// call to create folder first
        List<String> timeSlots = loadTimeSlotFromFile(doctorName); // Load the current time slots from the file
        if (!timeSlots.contains(timeSlot)) { // If new time slot not in the file
            timeSlots.add(timeSlot); // then add the new time slot
            saveTimeSlotsToFile(doctorName, timeSlots); // Save the time slots to the file
            System.out.println("Time slot added successfully for " + doctorName); 
        } else {
            System.out.println("Time slot already exists for " + doctorName); 
        }
    }

    // Remove a time slot for a specific doctor
    public static void removeTimeSlot(String doctorName, String timeSlot) {
        List<String> timeSlots = loadTimeSlotFromFile(doctorName); // Load the current available time slots from the file
        if (timeSlots.contains(timeSlot)) { // If inside have the time slot 
            timeSlots.remove(timeSlot); // then remove the time slot
            saveTimeSlotsToFile(doctorName, timeSlots); // Save time slots to the file
            System.out.println("Time slot removed successfully for " + doctorName); 
        } else {
            System.out.println("Time slot not found for " + doctorName); 
        }
    }

    // Show time slots for a selected doctor
    public static void showDoctorTimeSlots(String doctorName) {
        List<String> timeSlots = loadTimeSlotFromFile(doctorName); // Load the time slots from the file
        if (!timeSlots.isEmpty()) { // If there are time slots available
            System.out.println("Time Slots for " + doctorName + ": "); 
            for (int i = 0; i < timeSlots.size(); i++) { // Loop time slot
                System.out.println((i + 1) + ". " + timeSlots.get(i)); // Display time slot 
            }
        } else {
            System.out.println("No time slots available for " + doctorName); 
        }
    }
	
}


