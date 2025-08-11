package client;

import model.Department;
import service.DepartmentService;
import exception.DepartmentNotFoundException;

import java.util.List;
import java.util.Scanner;

public class DepartmentClient {
    public static void main(String[] args) {
        DepartmentService service = new DepartmentService();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Department Management System ---");
            System.out.println("1. Add Department");
            System.out.println("2. Get Department by ID");
            System.out.println("3. Get All Departments");
            System.out.println("4. Update Department");
            System.out.println("5. Delete Department by ID");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter Location: ");
                        String location = sc.nextLine();
                        service.addDepartment(new Department(id, name, location));
                        System.out.println("Department added.");
                        break;
                    case 2:
                        System.out.print("Enter Department ID: ");
                        Department d = service.getDepartmentById(sc.nextInt());
                        System.out.println(d);
                        break;
                    case 3:
                        List<Department> list = service.getAllDepartments();
                        for (Department dept : list)
                            System.out.println(dept);
                        break;
                    case 4:
                        System.out.print("Enter Department ID to update: ");
                        int upId = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter New Name: ");
                        String newName = sc.nextLine();
                        System.out.print("Enter New Location: ");
                        String newLoc = sc.nextLine();
                        service.updateDepartment(new Department(upId, newName, newLoc));
                        System.out.println("Department updated.");
                        break;
                    case 5:
                        System.out.print("Enter Department ID to delete: ");
                        service.deleteDepartmentById(sc.nextInt());
                        System.out.println("Department deleted.");
                        break;
                    case 6:
                        System.out.println("Exiting...");
                        break;
                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (DepartmentNotFoundException e) {
                System.out.println(e.getMessage());
            }

        } while (choice != 6);

        sc.close();
    }
}
