package cibertec.com.attendance;

import java.time.LocalTime;

public interface ConfigService {
    int getLateToleranceMinutes();
    LocalTime getStartTime();
    LocalTime getEndTime();
}
