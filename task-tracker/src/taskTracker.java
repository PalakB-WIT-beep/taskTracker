import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class taskTracker {
    static ArrayList<User> users = new ArrayList<User>();
    static ArrayList<Task> assignments = new ArrayList<Task>();
    static ArrayList<Task> assignmentsComplete = new ArrayList<Task>();
    static ArrayList<Message> messages = new ArrayList<Message>();
    static ArrayList<Benefits> benefits = new ArrayList<Benefits>();

    private static User currentUser = null;

    public static void main(String[] args) {
        loadAll();

        if (users.isEmpty()) {
            // Admins
            users.add(new User("admin1", "1234", true)); 
            users.add(new User("admin2", "1234", true));  
            // Employees
            users.add(new User("test", "badPWD", false));
            users.add(new User("test2", "evenWorsePWD", false)); 
        }
        if (benefits.isEmpty()) {
        benefits.add(new Benefits("test", 16.25, "Basic HMO", 10, 5, false, "Dental")); 
        benefits.add(new Benefits("test2", 18.00, "Gold PPO", 15, 7, true, "Dental, Vision"));
        }
        logIn();
        saveAll();
    }

    private static void loadAll() {
        users = loadObject("users.ser", users);
        assignments = loadObject("assignments.ser", assignments);
        messages = loadObject("messages.ser", messages);
        benefits = loadObject("benefits.ser", benefits);
    }

    private static void saveAll() {
        saveObject("users.ser", users);
        saveObject("assignments.ser", assignments);
        saveObject("messages.ser", messages);
        saveObject("benefits.ser", benefits);
    }

    private static void saveObject(String fileName, Object o) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(fileName))) {
            out.writeObject(o);
        } catch (Exception e) {
            System.out.println("Error saving " + fileName);
        }
    }

    private static <T> ArrayList<T> loadObject(String fileName, ArrayList<T> def) {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(fileName))) {
            return (ArrayList<T>) in.readObject();
        } catch (Exception e) {
            return def;
        }
    }

    public static void logIn() {
        Scanner input = new Scanner(System.in);

        while (true) {
            banner();
            System.out.println("1. Login");
            System.out.println("2. Create Account");
            System.out.print("1 or 2? ");

            String c = input.nextLine().trim();

            if (c.equals("1")) userPerm(input);
            else if (c.equals("2")) newAccount(input);
            else System.out.println("Invalid option.");
        }
    }

    private static void newAccount(Scanner input) {
        String password;
        String newPassword;
        String username;

        while (true) {
            System.out.print("Enter username (NO SPACES!): ");
            username = input.next().trim();

            boolean userTaken = false;
            for (User u : users) {
                if (u.uSER.equals(username)) {
                    userTaken = true;
                    break;
                }
            }

            if (userTaken) {
                System.out.println("Username taken!");
                continue;
            }
            break;
        }

        while (true) {
            System.out.print("Enter password: ");
            password = input.next();
            System.out.print("Enter password again [>:3]: ");
            newPassword = input.next();

            if (newPassword.equals(password)) break;
            else System.out.println("Passwords don't match! Try again");
        }

        users.add(new User(username, password, false));
        saveAll();
        System.out.println("Congratulations! Enjoy your new account :3");
    }

    private static void userPerm(Scanner input) {
        System.out.print("Username: ");
        String username = input.nextLine().trim();
        System.out.print("Password: ");
        String pass = input.nextLine().trim();

        for (User u : users) {
            if (u.uSER.equals(username) && u.pASS.equals(pass)) {
                currentUser = u;

                System.out.println("\nWelcome, " + currentUser.uSER + "!");
                showTasksOnLogin();
                showMessageCount();

                if (u.adminIsYes) adminM(input);
                else userM(input);

                return;
            }
        }
        System.out.println("Wrong user/password");
    }

    private static void showTasksOnLogin() {
        System.out.println("\n--- Your Assigned Tasks ---");
        boolean assigned = false;
        for (Task quest : assignments) {
            if (quest.getAssignedUser().equals(currentUser.uSER)) {
                quest.printTaskForUser();
                System.out.println("---------------------------");
                assigned = true;
            }
        }
        if (!assigned) System.out.println("No tasks assigned.");

        if (currentUser.adminIsYes) {
            System.out.println("\n--- All Completed Tasks ---");
            for (Task t : assignmentsComplete) {
                t.printTask(); // full info
                System.out.println("---------------------------");
            }
        }
    }

    private static void showMessageCount() {
        int inboxCount = 0;
        for (Message m : messages) {
            if (m.receiver.equals(currentUser.uSER)) inboxCount++;
        }
        System.out.println("You have " + inboxCount + " messages.\n");
    }

    private static void adminM(Scanner input) {
        while (true) {
            System.out.println("1. Send a message");
            System.out.println("2. Assign task to user");
            System.out.println("3. View assignments");
            System.out.println("4. View messages");
            System.out.println("5. View all users and their permissions");
            System.out.println("6. Manage employees");
            System.out.println("7. Manage employee benefits");
            System.out.println("8. Logout");

            System.out.print("Select option: ");
            String num = input.nextLine().trim();

            switch (num) {
                case "1": sendMessage(input); break;
                case "2": assignTask(input); break;
                case "3": viewAssignmentsAdmin(); break;
                case "4": readMessage(); break;
                case "5": viewAllUsers(); break;
                case "6": manageEmployees(input); break;
                case "7": manageBenefits(input); break;
                case "8": return;
            }
        }
    }

    private static void userM(Scanner input) {
        while (true) {
            System.out.println("1. Send a message");
            System.out.println("2. Mark task completed");
            System.out.println("3. View assignments");
            System.out.println("4. View messages");
            System.out.println("5. View your benefits/wage");
            System.out.println("6. Logout");

            System.out.print("Select option: ");
            String num = input.nextLine().trim();

            switch (num) {
                case "1": sendMessage(input); break;
                case "2": completeAssignment(input); break;
                case "3": viewAssignmentsUser(); break;
                case "4": readMessage(); break;
                case "5": getBenefits(); break;
                case "6": return;
            }
        }
    }
    private static void manageBenefits(Scanner input) {
    	System.out.println("Enter user to manage benefits for: ");
    	String employee = input.nextLine().trim();
    	
    	boolean userExist = false;
    	for (User u : users) {
    		if (u.uSER.equals(employee)) {
    			userExist = true;
    			break;
    		}
    	}
    	if (!userExist) {
    		System.out.println("User not found");
    		return;
    	}
    	
    	Benefits userBenefits = null;
    	for (Benefits ben : benefits) {
    		if (ben.getUser().equals(employee)) {
    			userBenefits = ben;
    			break;
    		}
    	}
    	
    	while (true) {
    		System.out.println("\n--- Managing benefits for: " + employee + " ---");
            System.out.println("1. View current benefits");
            System.out.println("2. Set hourly wage");
            System.out.println("3. Set health insurance");
            System.out.println("4. Set vacation days");
            System.out.println("5. Set sick days");          
            System.out.println("6. Set 401(k) status");
            System.out.println("7. Set other benefits");
            System.out.println("8. Back to main menu");
            System.out.print("Select option: ");	
            
            String option = input.nextLine().trim();
            
            switch (option) {
            case "1":
            	if (userBenefits != null) {
            		userBenefits.showBenefits();
            	} else {
            		System.out.println("No benefits assigned yet.");
            	}
            	break;
            case "2": 
            	System.out.print("Enter new wage: $");
            	try {
            		double wage = Double.parseDouble(input.nextLine().trim());
            		if (wage <= 0) {
            			System.out.println("You cheap piece of (the person who coded this has been fired)");
            			break;
            		}
            		if (userBenefits == null) {
            			userBenefits = new Benefits(employee);
            			benefits.add(userBenefits);
            		}
            		userBenefits.setWage(wage);
            		saveAll();
            		System.out.println("Wage updated");
            	} catch (NumberFormatException e) {
            		System.out.println("Invalid number format");
            	}
            	break;
            case "3": 
            	System.out.println("Enter health insurance plan: ");
            	String insurance = input.nextLine().trim();
            	
            	if (userBenefits == null) {
            		userBenefits = new Benefits(employee);
            		benefits.add(userBenefits);
            	}
            	userBenefits.setInsurance(insurance);
            	saveAll();
            	System.out.println("Health insurance updated");
            	break;
            case "4": 
            	System.out.print("Enter vacation days per year: ");
            	try {
            		int days = Integer.parseInt(input.nextLine().trim());
            		if (days <= 0) {
            			System.out.println("Wow! You suck");
            			break;
            		}
            		if (userBenefits == null) {
            			userBenefits = new Benefits(employee);
            			benefits.add(userBenefits);
            		}
            		userBenefits.setPTO(days);
            		saveAll();
            		System.out.println("Vacation days updated");
            	}	catch (NumberFormatException e) {
            		System.out.println("Invalid number format");
            	}
            	break;
            case "5": 
            	System.out.println("Enter sick days per year: ");
            	try {
            		int sickDays = Integer.parseInt(input.nextLine().trim());
            		if (sickDays <= 0) {
            			System.out.println("Sick");
            			break;
            		}
            		if (userBenefits == null) {
            			userBenefits = new Benefits(employee);
            			benefits.add(userBenefits);
            		}
            		userBenefits.setSickDays(sickDays);
            		saveAll();
            		System.out.println("Sick days updated");
            	} catch (NumberFormatException e) {
            		System.out.println("Invalid number format");
            	}
            	break;
            case "6": 
            	System.out.print("Does your employee have a 401(k)? Y/N: ");
            	String response = input.nextLine().trim();
            	boolean has401k = response.equalsIgnoreCase("y");
            	if (userBenefits == null) {
            		userBenefits = new Benefits(employee);
            		benefits.add(userBenefits);
            	}
            	userBenefits.set401k(has401k);
            	saveAll();
            	System.out.println("401(k) status updated");
            	break;
            case "7":
            	System.out.print("Enter other benefits (comma separated): ");
            	String other = input.nextLine().trim();
            	if (userBenefits == null) {
            		userBenefits = new Benefits(employee);
            		benefits.add(userBenefits);
            	}
            	userBenefits.setOtherBenefits(other);
            	saveAll();
            	System.out.println("Other benefits updated");
            	break;
            case "8":
            	return;
            	
            default:
            	System.out.println("Invalid option");
            }
    	}
    }
    private static void getBenefits() {
    for (Benefits b : benefits) {
    	if (b.getUser().equals(currentUser.uSER)) {
    		b.showBenefits();
    		return;
    	}
    }
    System.out.println("\nNo benefits package assigned yet.");
    System.out.println("Please contact your administrator.\n");
    }

    private static void viewAllUsers() {
        System.out.println("\n--- All Users and Their Permissions ---");
        for (User u : users) {
            String role = u.adminIsYes ? "Admin" : "Employee";
            System.out.println("Username: " + u.uSER + " | Role: " + role);
        }
        System.out.println("--------------------------------------\n");
    }

    private static void assignTask(Scanner input) {
        System.out.print("Task name: ");
        String task = input.nextLine().trim();
        System.out.print("Task description: ");
        String desc = input.nextLine().trim();
        System.out.print("Assign to which user?: ");
        String assignE = input.nextLine().trim();

        boolean exists = false;
        for (User u : users) {
            if (u.uSER.equals(assignE)) {
                exists = true;
                break;
            }
        }

        if (!exists) {
            System.out.println("User not found!");
            return;
        }

        assignments.add(new Task(task, desc, assignE, currentUser.uSER));
        saveAll();
        System.out.println("Task assigned!");
    }

    private static void viewAssignmentsAdmin() {
        if (assignments.isEmpty()) {
            System.out.println("No tasks currently assigned.");
            return;
        }

        for (Task quest : assignments) {
            quest.printTask(); // full info
            System.out.println("---------------------------");
        }
    }

    private static void viewAssignmentsUser() {
        boolean assigned = false;
        for (Task quest : assignments) {
            if (quest.getAssignedUser().equals(currentUser.uSER)) {
                quest.printTaskForUser();
                System.out.println("---------------------------");
                assigned = true;
            }
        }
        if (!assigned) System.out.println("You have no tasks assigned.");
    }

    private static void completeAssignment(Scanner input) {
        System.out.print("Which task have you completed?: ");
        String task = input.nextLine().trim();

        for (int i = 0; i < assignments.size(); i++) {
            Task quest = assignments.get(i);

            if (quest.getAssignedUser().equals(currentUser.uSER) && quest.getTaskName().equals(task)) {
                quest.updateStatus("Completed");
                assignmentsComplete.add(quest);
                assignments.remove(i);
                System.out.println("Task marked as complete!");
                saveAll();
                return;
            }
        }

        System.out.println("Task not found or not assigned to you.");
    }

    private static void sendMessage(Scanner input) {
        System.out.print("To: ");
        String receiver = input.nextLine().trim();
        System.out.print("Subject: ");
        String subject = input.nextLine().trim();
        System.out.println("Write your message below: ");
        String contents = input.nextLine();
        messages.add(new Message(subject, contents, currentUser.uSER, receiver));
        saveAll();
        System.out.println("Message sent!");
    }

    private static void readMessage() {
        boolean found = false;
        for (Message m : messages) {
            if (m.receiver.equals(currentUser.uSER)) {
                m.printMessage();
                System.out.println("---------------------");
                found = true;
            }
        }
        if (!found) System.out.println("No messages found.");
    }

    private static void manageEmployees(Scanner input) {
        System.out.print("Enter username to promote/demote/remove: ");
        String targetUsername = input.nextLine().trim();

        User targetUser = null;
        for (User u : users) {
            if (u.uSER.equals(targetUsername)) {
                targetUser = u;
                break;
            }
        }

        if (targetUser == null) {
            System.out.println("User not found.");
            return;
        }

        System.out.println("1. Promote to Admin");
        System.out.println("2. Demote to Employee");
        System.out.println("3. Remove user");
        System.out.print("Select option: ");
        String option = input.nextLine().trim();

        switch (option) {
            case "1":
                if (targetUser.adminIsYes) {
                    System.out.println("User is already an admin.");
                } else {
                    targetUser.adminIsYes = true;
                    System.out.println("User promoted to Admin.");
                }
                break;
            case "2":
                if (!targetUser.adminIsYes) {
                    System.out.println("User is already an employee.");
                } else {
                    targetUser.adminIsYes = false;
                    System.out.println("User demoted to Employee.");
                }
                break;
            case "3":
                users.remove(targetUser);
                System.out.println("User removed.");
                break;
            default:
                System.out.println("Invalid option.");
        }

        saveAll();
    }

    private static void banner() {
        System.out.println("*******  **    *    *******  *     *  *******    ******   *******  *******  *******  ******   ****** ");
        System.out.println("*     *  * *   *       *     *     *  *          *     *  *        *        *     *  *     *  *     *");
        System.out.println("*     *  *  *  *       *     *******  *******    ******   *******  *        *     *  ******   *     *");
        System.out.println("*     *  *   * *       *     *     *  *          *  *     *        *        *     *  *  *     *     *");
        System.out.println("*******  *    **       *     *     *  *******    *     *  *******  *******  *******  *    *   ****** ");
    }
}
