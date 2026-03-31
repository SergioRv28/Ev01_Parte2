package cibertec.com.attendance;

import java.time.LocalDateTime;
import java.time.LocalTime;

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

        LocalDateTime now = clock.getCurrentDateTime();
        LocalTime currentTime= now.toLocalTime();
        LocalTime starTime= config.getStartTime();
        int tolerance= config.getLateToleranceMinutes();

        if(repository.hasCheckedToday(userId)){
            return"Error: Ya registro asistencia hoy";
        }

        if (currentTime.isAfter(starTime.plusMinutes(tolerance))){
            repository.saveAttendance(userId,method,now,"LATE");
            return "Asistencia registrada: Tardanza";
        }


        repository.saveAttendance(userId,method,now,"ON_TIME");
        return "Asistencia registrada: Entrada a tiempo";
    }

}
