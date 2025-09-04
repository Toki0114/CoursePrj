package iuh.fit.oop;
import java.util.Scanner;

public class TestCourse {
    public static void main(String[] args) {
        CourseList list = new CourseList(10);
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Add course");
            System.out.println("2. Remove course");
            System.out.println("3. Search by ID");
            System.out.println("4. Search by Title");
            System.out.println("5. Search by Department");
            System.out.println("6. Find max credit course");
            System.out.println("7. Department with most courses");
            System.out.println("8. Sort courses by title");
            System.out.println("9. Show all courses");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter ID: ");
                    String id = sc.nextLine();
                    System.out.print("Enter title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter credit: ");
                    int credit = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter department: ");
                    String dept = sc.nextLine();
                    Course c = new Course(id, title, credit, dept);
                    list.addCourse(c);
                }
                case 2 -> {
                    System.out.print("Enter ID to remove: ");
                    String id = sc.nextLine();
                    list.removeCourse(id);
                }
                case 3 -> {
                    System.out.print("Enter ID: ");
                    String id = sc.nextLine();
                    System.out.println(list.searchCourseById(id));
                }
                case 4 -> {
                    System.out.print("Enter title keyword: ");
                    String title = sc.nextLine();
                    for (Course c : list.searchCourseByTitle(title))
                        System.out.println(c);
                }
                case 5 -> {
                    System.out.print("Enter department: ");
                    String dept = sc.nextLine();
                    for (Course c : list.searchCourseByDepartment(dept))
                        System.out.println(c);
                }
                case 6 -> System.out.println("Max credit course: " + list.findMaxCreditCourse());
                case 7 -> System.out.println("Department with most courses: " + list.findDepartmentWithMostCourses());
                case 8 -> {
                    for (Course c : list.sortCoursesByTitle())
                        System.out.println(c);
                }
                case 9 -> {
                    for (Course c : list.getCourses())
                        System.out.println(c);
                }
            }
        } while (choice != 0);
        sc.close();
    }
}