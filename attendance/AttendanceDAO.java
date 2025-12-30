package attendance;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;


public class AttendanceDAO {
    private final List<Attendance> records = new ArrayList<>();
    private int nextId = 1;

  
    public synchronized boolean markAttendance(Attendance attendance) {
        if (attendanceExists(attendance.getStudentId(), attendance.getCourseId(), attendance.getDate())) {
            return false;
        }
        attendance.setAttendanceId(nextId++);
        records.add(attendance);
        return true;
    }

    
    public synchronized boolean attendanceExists(int studentId, int courseId, LocalDate date) {
        return records.stream()
                .anyMatch(r -> r.getStudentId() == studentId &&
                               r.getCourseId() == courseId &&
                               r.getDate().equals(date));
    }

   
    public synchronized List<Attendance> getAttendanceByStudent(int studentId) {
        return Collections.unmodifiableList(
            records.stream()
                   .filter(r -> r.getStudentId() == studentId)
                   .collect(Collectors.toList())
        );
    }

    public synchronized List<Attendance> getAttendanceByCourse(int courseId) {
        return Collections.unmodifiableList(
            records.stream()
                   .filter(r -> r.getCourseId() == courseId)
                   .collect(Collectors.toList())
        );
    }

    public synchronized double calculateAttendancePercentage(int studentId, int courseId) {
        List<Attendance> list = records.stream()
                .filter(r -> r.getStudentId() == studentId && r.getCourseId() == courseId)
                .collect(Collectors.toList());
        if (list.isEmpty()) return 0.0;
        long presentCount = list.stream().filter(r -> "Present".equalsIgnoreCase(r.getStatus())).count();
        return (presentCount * 100.0) / list.size();
    }
}