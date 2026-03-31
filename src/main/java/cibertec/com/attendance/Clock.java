package cibertec.com.attendance;

import java.time.LocalDateTime;

public interface Clock {
    LocalDateTime getCurrentDateTime();
}
