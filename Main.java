
import java.util.Scanner;
import java.io.*;

public class Main{

    static Scanner sc = new Scanner(System.in);

    enum Role {
        ADMIN, DOCTOR, PATIENT
    }

    static class User {
        String username;
        String password;
        Role role;

        User(String username, String password, Role role) {
            this.username = username;
            this.password = password;
            this.role = role;
        }
    }

    static User[] users = {
        new User("admin", "admin123", Role.ADMIN),
        new User("doctor1", "doc123", Role.DOCTOR),
        new User("patient1", "patient123", Role.PATIENT)
    };

    // LOGIN
    static User login() {

        System.out.println("\n===== HOSPITAL LOGIN =====");

        System.out.print("Username: ");
        String username = sc.nextLine();

        System.out.print("Password: ");
        String password = sc.nextLine();

        for (User user : users) {

            if (user.username.equals(username)
                    && user.password.equals(password)) {

                System.out.println("\nLogin Successful!");
                System.out.println("Welcome " + user.role);

                return user;
            }
        }

        System.out.println("Invalid Username or Password!");
        return null;
    }

    // ADD PATIENT
    static void addPatient() {

        System.out.println("\n===== ADD NEW PATIENT =====");

        System.out.print("Patient Name: ");
        String name = sc.nextLine();

        System.out.print("Blood Group: ");
        String blood = sc.nextLine();

        System.out.print("Address: ");
        String address = sc.nextLine();

        System.out.print("Disease: ");
        String disease = sc.nextLine();

        try (FileWriter fw = new FileWriter("patients.txt", true);
             BufferedWriter bw = new BufferedWriter(fw)) {

            bw.write(name + " | " + blood + " | "
                    + address + " | " + disease);

            bw.newLine();

            System.out.println("\nPatient Added Successfully!");

        } catch (IOException e) {
            System.out.println("Error saving patient data!");
        }
    }

    // ADD DOCTOR
    static void addDoctor() {

        System.out.println("\n===== ADD NEW DOCTOR =====");

        System.out.print("Doctor Name: ");
        String name = sc.nextLine();

        System.out.print("Specialization: ");
        String specialization = sc.nextLine();

        System.out.print("Available Days: ");
        String days = sc.nextLine();

        try (FileWriter fw = new FileWriter("doctors.txt", true);
             BufferedWriter bw = new BufferedWriter(fw)) {

            bw.write(name + " | " + specialization + " | " + days);

            bw.newLine();

            System.out.println("\nDoctor Added Successfully!");

        } catch (IOException e) {
            System.out.println("Error saving doctor data!");
        }
    }

    // VIEW SAVED DATA
    static void viewData(String fileName) {

        System.out.println("\n===== SAVED RECORDS =====");

        try (BufferedReader br =
                     new BufferedReader(new FileReader(fileName))) {

            String line;
            boolean found = false;

            while ((line = br.readLine()) != null) {
                System.out.println(line);
                found = true;
            }

            if (!found) {
                System.out.println("No records found.");
            }

        } catch (FileNotFoundException e) {
            System.out.println("No records found yet.");
        } catch (IOException e) {
            System.out.println("Error reading file!");
        }
    }

    // ADMIN DASHBOARD
    static void adminDashboard() {

        while (true) {

            System.out.println("\n========== ADMIN DASHBOARD ==========");
            System.out.println("1. Add Patient");
            System.out.println("2. Add Doctor");
            System.out.println("3. View All Patients");
            System.out.println("4. View All Doctors");
            System.out.println("5. Logout");

            System.out.print("\nChoose Option: ");

            String choice = sc.nextLine();

            switch (choice) {

                case "1":
                    addPatient();
                    break;

                case "2":
                    addDoctor();
                    break;

                case "3":
                    viewData("patients.txt");
                    break;

                case "4":
                    viewData("doctors.txt");
                    break;

                case "5":
                    System.out.println("Admin Logged Out!");
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    // DOCTOR DASHBOARD
    static void doctorDashboard() {

        while (true) {

            System.out.println("\n===== DOCTOR DASHBOARD =====");
            System.out.println("1. View Patients");
            System.out.println("2. Logout");

            System.out.print("Choose Option: ");
            String choice = sc.nextLine();

            if (choice.equals("1")) {
                viewData("patients.txt");
            } else if (choice.equals("2")) {
                System.out.println("Doctor Logged Out!");
                return;
            } else {
                System.out.println("Invalid Choice!");
            }
        }
    }

    // PATIENT DASHBOARD
    static void patientDashboard() {

        while (true) {

            System.out.println("\n===== PATIENT DASHBOARD =====");
            System.out.println("1. View Doctors");
            System.out.println("2. Logout");

            System.out.print("Choose Option: ");
            String choice = sc.nextLine();

            if (choice.equals("1")) {
                viewData("doctors.txt");
            } else if (choice.equals("2")) {
                System.out.println("Patient Logged Out!");
                return;
            } else {
                System.out.println("Invalid Choice!");
            }
        }
    }

    // MAIN APPLICATION
    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println("   HOSPITAL MANAGEMENT SYSTEM");
        System.out.println("==================================");

        while (true) {

            System.out.println("\n1. Login");
            System.out.println("2. Exit");

            System.out.print("Choose Option: ");

            String choice = sc.nextLine();

            if (choice.equals("1")) {

                User loggedInUser = login();

                if (loggedInUser != null) {

                    switch (loggedInUser.role) {

                        case ADMIN:
                            adminDashboard();
                            break;

                        case DOCTOR:
                            doctorDashboard();
                            break;

                        case PATIENT:
                            patientDashboard();
                            break;
                    }
                }

            } else if (choice.equals("2")) {

                System.out.println("Hospital System Closed.");
                break;

            } else {
                System.out.println("Invalid Choice!");
            }
        }

        sc.close();
    }
}
