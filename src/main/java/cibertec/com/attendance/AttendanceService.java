package cibertec.com.attendance;

import java.time.LocalDateTime;

public class AttendanceService {
    private final Clock clock;
    private final AttendanceRepository repository;
    private final ConfigService config;

    public AttendanceService(Clock clock, AttendanceRepository repository, ConfigService config){
        this.clock= clock;
        this.repository= repository;
        this.config= config;
    }

    public String registerAttendance(String userId, String method){
        return null;
    }

}
