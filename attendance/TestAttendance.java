import attendance.AttendanceService;
import attendance.Attendance;
import java.time.LocalDate;
import java.util.List;

public class TestAttendance {
    public static void main(String[] args) {
        AttendanceService service = new AttendanceService();

        int studentId = 101;
        int courseId = 501;

        LocalDate d1 = LocalDate.of(2025, 12, 1);
        LocalDate d2 = LocalDate.of(2025, 12, 2);
        LocalDate d3 = LocalDate.of(2025, 12, 3);

        System.out.println("Marking attendance:");
        System.out.println("Mark present day1: " + service.markPresent(studentId, courseId, d1)); 
        System.out.println("Mark absent day2: " + service.markAbsent(studentId, courseId, d2)); 
        System.out.println("Mark present day3: " + service.markPresent(studentId, courseId, d3)); 

     
        System.out.println("Attempt duplicate mark on day1: " + service.markPresent(studentId, courseId, d1)); 

        List<Attendance> byStudent = service.getAttendanceByStudent(studentId);
        System.out.println("Attendance records for student " + studentId + ":");
        byStudent.forEach(System.out::println);

        double perc = service.calculateAttendancePercentage(studentId, courseId);
        System.out.printf("Attendance percentage for student %d in course %d = %.2f%%%n", studentId, courseId, perc);
    }
}