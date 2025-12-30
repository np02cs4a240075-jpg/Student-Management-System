package attendance;

import java.time.LocalDate;

public class AttendanceService {
    private final AttendanceDAO dao = new AttendanceDAO();

   
    public boolean markPresent(int studentId, int courseId, LocalDate date) {
        if (dao.attendanceExists(studentId, courseId, date)) {
            return false;
        }
        Attendance a = new Attendance(0, studentId, courseId, date, "Present");
        return dao.markAttendance(a);
    }

    
    public boolean markAbsent(int studentId, int courseId, LocalDate date) {
        if (dao.attendanceExists(studentId, courseId, date)) {
            return false;
        }
        Attendance a = new Attendance(0, studentId, courseId, date, "Absent");
        return dao.markAttendance(a);
    }

    public boolean attendanceExists(int studentId, int courseId, LocalDate date) {
        return dao.attendanceExists(studentId, courseId, date);
    }

    public java.util.List<Attendance> getAttendanceByStudent(int studentId) {
        return dao.getAttendanceByStudent(studentId);
    }

    public java.util.List<Attendance> getAttendanceByCourse(int courseId) {
        return dao.getAttendanceByCourse(courseId);
    }

    public double calculateAttendancePercentage(int studentId, int courseId) {
        return dao.calculateAttendancePercentage(studentId, courseId);
    }
}