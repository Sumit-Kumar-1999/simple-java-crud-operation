package com.java.Simple_Java_project.CRUD;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class CRUD_Operation {

    static int employeeId = 100;

    static final Scanner sc = new Scanner(System.in);

    static final Map<Integer, Map<String, Object>> employees = new HashMap<>();

    public static void main(String[] args) {
        performOperations();
    }

    // ========================= MAIN MENU =========================

    public static void performOperations() {

        while (true) {

            System.out.println();
            System.out.println("==================================================");
            System.out.println("             EMPLOYEE MANAGEMENT SYSTEM           ");
            System.out.println("==================================================");
            System.out.println("  1. Add Employee");
            System.out.println("  2. View Employee");
            System.out.println("  3. Update Employee");
            System.out.println("  4. Delete Employee");
            System.out.println("  5. Get All Employees");
            System.out.println("  6. Exit");
            System.out.println("==================================================");

            System.out.print("  Enter your choice : ");
            
            if (!sc.hasNextInt()) {
                System.err.println("\n!!!!!!!!!!!!!!!! INVALID INPUT !!!!!!!!!!!!!!!!");
                System.out.println("  Please enter a numeric choice (1-5).");

                sc.next();   // invalid input ko Scanner se remove karega

                continue;    // menu dobara show karega
            }
            
            int choice = sc.nextInt();
            
            switch (choice) {

                // ================= ADD =================
                case 1:

                    int id = addEmployee();

                    waitForSomeTime(5);

                    System.out.println("\n");
                    System.out.println("--------------------------------------------------");
                    System.out.println("          EMPLOYEE ADDED SUCCESSFULLY!            ");
                    System.out.println("--------------------------------------------------");
                    System.out.println("  Employee ID : " + id);
                    System.out.println("  Please save this ID for future reference.");
                    System.out.println("--------------------------------------------------");
                    break;

                // ================= VIEW =================
                case 2:

                    getEmployee();

                    break;

                // ================= UPDATE =================
                case 3:

                    updateEmployee();

                    break;

                // ================= DELETE =================
                case 4:

                    deleteEmployee();

                    break;

                case 5:
                	
                	getAllEmployees();
                	
                	break;
                // ================= EXIT =================
                case 6:

                    System.out.println("\n");
                    System.out.println("==================================================");
                    System.out.println("       Thank you for using Employee System!       ");
                    System.out.println("==================================================");

                    sc.close();
                    return;

                // ================= INVALID =================
                default:

                    System.out.println("\n");
                    System.out.println("!!!!!!!!!!!!!!!! INVALID CHOICE !!!!!!!!!!!!!!!!");
                    System.out.println("  Please select a valid option from the menu.");

                    break;
            }
        }
    }

    // ========================= ADD EMPLOYEE =========================

    public static int addEmployee() {

        Map<String, Object> employee = new HashMap<>();

        System.out.println("\n");
        System.out.println("==================================================");
        System.out.println("                 ADD EMPLOYEE                     ");
        System.out.println("==================================================");

        sc.nextLine();

        System.out.print("  Enter Name       : ");
        String name = sc.nextLine();

        System.out.print("  Enter Age        : ");
        int age = sc.nextInt();

        sc.nextLine();

        System.out.print("  Enter Department : ");
        String department = sc.nextLine();

        System.out.print("  Enter Salary     : ");
        int salary = sc.nextInt();

        System.out.print("  Enter Phone      : ");
        long phone = sc.nextLong();

        employee.put("Name", name);
        employee.put("Age", age);
        employee.put("Department", department);
        employee.put("Salary", salary);
        employee.put("Phone", phone);

        int id = employeeId++;

        employees.put(id, employee);

        return id;
    }

    // ========================= GET EMPLOYEE =========================

    public static void getEmployee() {

        System.out.println("\n");
        System.out.println("==================================================");
        System.out.println("                 VIEW EMPLOYEE                    ");
        System.out.println("==================================================");

        System.out.print("  Enter Employee ID : ");
        int id = sc.nextInt();

        Map<String, Object> employee = employees.get(id);

        if (employee == null) {

            System.out.println("\n--------------------------------------------------");
            System.out.println("              EMPLOYEE NOT FOUND!                 ");
            System.out.println("--------------------------------------------------");
            System.out.println("  No employee exists with ID : " + id);
            System.out.println("--------------------------------------------------");

            return;
        }

        System.out.println("\n--------------------------------------------------");
        System.out.println("              EMPLOYEE DETAILS                    ");
        System.out.println("--------------------------------------------------");

        System.out.println("  Employee ID : " + id);
        System.out.println("  Name        : " + employee.get("Name"));
        System.out.println("  Age         : " + employee.get("Age"));
        System.out.println("  Department  : " + employee.get("Department"));
        System.out.println("  Salary      : " + employee.get("Salary"));
        System.out.println("  Phone       : " + employee.get("Phone"));

        System.out.println("--------------------------------------------------");
    }

    // ========================= UPDATE EMPLOYEE =========================

    public static void updateEmployee() {

        System.out.println("\n");
        System.out.println("==================================================");
        System.out.println("                UPDATE EMPLOYEE                   ");
        System.out.println("==================================================");

        System.out.print("  Enter Employee ID : ");
        int id = sc.nextInt();

        Map<String, Object> employee = employees.get(id);

        if (employee == null) {

            System.out.println("\n--------------------------------------------------");
            System.out.println("              EMPLOYEE NOT FOUND!                 ");
            System.out.println("--------------------------------------------------");

            return;
        }

        System.out.println("\n--------------------------------------------------");
        System.out.println("  What do you want to update?");
        System.out.println("--------------------------------------------------");
        System.out.println("  Name");
        System.out.println("  Age");
        System.out.println("  Salary");
        System.out.println("  Department");
        System.out.println("  Phone");
        System.out.println("--------------------------------------------------");

        sc.nextLine();

        System.out.print("  Enter attribute : ");
        String attribute = sc.nextLine();

        switch (attribute.trim()) {

            case "Name":

                System.out.print("  Enter new name : ");
                String name = sc.nextLine();

                employee.put("Name", name);

                System.out.println("\n  ✓ Name updated successfully!");

                break;

            case "Age":

                System.out.print("  Enter new age : ");
                int age = sc.nextInt();

                employee.put("Age", age);

                System.out.println("\n  ✓ Age updated successfully!");

                break;

            case "Salary":

                System.out.print("  Enter new salary : ");
                int salary = sc.nextInt();

                employee.put("Salary", salary);

                System.out.println("\n  ✓ Salary updated successfully!");

                break;

            case "Department":

                System.out.print("  Enter new department : ");
                String department = sc.nextLine();

                employee.put("Department", department);

                System.out.println("\n  ✓ Department updated successfully!");

                break;

            case "Phone":

                System.out.print("  Enter new phone : ");
                long phone = sc.nextLong();

                employee.put("Phone", phone);

                System.out.println("\n  ✓ Phone updated successfully!");

                break;

            default:

                System.out.println("\n--------------------------------------------------");
                System.out.println("              INVALID ATTRIBUTE!                  ");
                System.out.println("--------------------------------------------------");
                System.out.println("  Please enter exactly:");
                System.out.println("  Name / Age / Salary / Department / Phone");
                System.out.println("--------------------------------------------------");

                break;
        }
    }

    // ========================= DELETE EMPLOYEE =========================

    public static void deleteEmployee() {

        System.out.println("\n");
        System.out.println("==================================================");
        System.out.println("                DELETE EMPLOYEE                   ");
        System.out.println("==================================================");

        System.out.print("  Enter Employee ID : ");
        int id = sc.nextInt();

        Map<String, Object> removedEmployee = employees.remove(id);

        if (removedEmployee == null) {

            System.out.println("\n--------------------------------------------------");
            System.out.println("              EMPLOYEE NOT FOUND!                 ");
            System.out.println("--------------------------------------------------");
            System.out.println("  No employee exists with ID : " + id);
            System.out.println("--------------------------------------------------");

        } else {

            System.out.println("\n--------------------------------------------------");
            System.out.println("          EMPLOYEE DELETED SUCCESSFULLY!          ");
            System.out.println("--------------------------------------------------");
            System.out.println("  Employee ID : " + id);
            System.out.println("--------------------------------------------------");
        }
    }
    
 // ========================= GET ALL EMPLOYEE =========================
    
    public static void getAllEmployees() {
    	
    	if(employees == null) {
    		System.out.println("\n--------------------------------------------------");
            System.out.println("              EMPLOYEE NOT FOUND!                   ");
            System.out.println("----------------------------------------------------");
    	}
    	
    	System.out.println("\n--------------------------------------------------");
        System.out.println("              EMPLOYEE DETAILS                      ");
        System.out.println("--------------------------------------------------");
        
        for (Map.Entry<Integer, Map<String, Object>> entry : employees.entrySet()) {
			Integer emp_id = entry.getKey();
			Map<String, Object> employee = entry.getValue();
			
			System.out.println("  Employee ID : " + emp_id);
	        System.out.println("  Name        : " + employee.get("Name"));
	        System.out.println("  Age         : " + employee.get("Age"));
	        System.out.println("  Department  : " + employee.get("Department"));
	        System.out.println("  Salary      : " + employee.get("Salary"));
	        System.out.println("  Phone       : " + employee.get("Phone"));

	        System.out.println("--------------------------------------------------");
			
		}
    }

    // ========================= WAIT =========================

    public static void waitForSomeTime(int n) {

        System.out.print("\n  Please wait");
        try {
            for (int i = 1; i < n; i++) {
                Thread.sleep(500);
                System.out.print(".");
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}