import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

class Student {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public String toString() {
        return "ID: " + id + ", Name: " + name;
    }
}

public class StudentRecordManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();
        HashMap<Integer, Student> map = new HashMap<>();
        int choice;

        do {
            System.out.println("1.Add 2.Search 3.Update 4.Delete 5.Display 0.Exit");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();
                    if (map.containsKey(id)) {
                        System.out.println("ID already exists.");
                    } else {
                        Student s = new Student(id, name);
                        students.add(s);
                        map.put(id, s);
                        System.out.println("Student added.");
                    }
                    break;
                case 2:
                    System.out.print("Enter ID to search: ");
                    id = sc.nextInt();
                    System.out.println(map.containsKey(id) ? map.get(id) : "Student not found.");
                    break;
                case 3:
                    System.out.print("Enter ID to update: ");
                    id = sc.nextInt();
                    sc.nextLine();
                    if (map.containsKey(id)) {
                        System.out.print("Enter new name: ");
                        map.get(id).name = sc.nextLine();
                        System.out.println("Student updated.");
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;
                case 4:
                    System.out.print("Enter ID to delete: ");
                    id = sc.nextInt();
                    Student removed = map.remove(id);
                    if (removed != null) {
                        students.remove(removed);
                        System.out.println("Student deleted.");
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;
                case 5:
                    for (Student s : students) System.out.println(s);
                    break;
                case 0:
                    System.out.println("Program ended.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 0);
        sc.close();
    }
}
