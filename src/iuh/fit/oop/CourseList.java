package iuh.fit.oop;
import java.util.*;

public class CourseList {
    private Course[] courses;
    private int count;

    public CourseList(int n) {
        if (n <= 0)
            throw new IllegalArgumentException("Length of the array must be greater than 0");
        courses = new Course[n];
        count = 0;
    }
    public boolean addCourse(Course c) {
        if (count >= courses.length) return false;
        if (searchCourseById(c.getId()) != null) {
            System.out.println("Course ID already exists!");
            return false;
        }
        courses[count++] = c;
        return true;
    }
    public Course[] getCourses() {
        return Arrays.copyOf(courses, count);
    }

    public Course searchCourseById(String id) {
        for (int i = 0; i < count; i++) {
            if (courses[i].getId().equalsIgnoreCase(id)) return courses[i];
        }
        return null;
    }
    public Course[] searchCourseByTitle(String title) {
        List<Course> result = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            if (courses[i].getTitle().toLowerCase().contains(title.toLowerCase())) {
                result.add(courses[i]);
            }
        }
        return result.toArray(new Course[0]);
    }
    public Course[] searchCourseByDepartment(String dept) {
        List<Course> result = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            if (courses[i].getDepartment().equalsIgnoreCase(dept)) {
                result.add(courses[i]);
            }
        }
        return result.toArray(new Course[0]);
    }
    public boolean removeCourse(String id) {
        for (int i = 0; i < count; i++) {
            if (courses[i].getId().equalsIgnoreCase(id)) {
                courses[i] = courses[count - 1]; 
                courses[count - 1] = null;
                count--;
                return true;
            }
        }
        System.out.println("Course ID not found!");
        return false;
    }
    public Course findMaxCreditCourse() {
        if (count == 0) return null;
        Course max = courses[0];
        for (int i = 1; i < count; i++) {
            if (courses[i].getCredit() > max.getCredit()) {
                max = courses[i];
            }
        }
        return max;
    }
    public String findDepartmentWithMostCourses() {
        if (count == 0) return null;
        Map<String, Integer> map = new HashMap<>();
        for (int i = 0; i < count; i++) {
            map.put(courses[i].getDepartment(),
                    map.getOrDefault(courses[i].getDepartment(), 0) + 1);
        }
        return Collections.max(map.entrySet(), Map.Entry.comparingByValue()).getKey();
    }
    public Course[] sortCoursesByTitle() {
        Course[] sorted = getCourses();
        Arrays.sort(sorted, Comparator.comparing(Course::getTitle));
        return sorted;
    }
}