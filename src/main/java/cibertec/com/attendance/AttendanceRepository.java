package cibertec.com.attendance;

import java.time.LocalDateTime;

public interface AttendanceRepository {
    boolean hasCheckedToday(String userId);
    void saveAttendance(String userId, String method, LocalDateTime timestamp, String status);
}
