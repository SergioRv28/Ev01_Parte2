package cibertec.com.attendance;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class AttendanceServiceTest {

    @Mock
    private Clock clock;
    @Mock
    private AttendanceRepository repository;
    @Mock
    private ConfigService config;
    @InjectMocks
    private AttendanceService attendanceService;
/*
//TEST01
    @Test
    @DisplayName("Registro exitoso dentro del horario sin tardanza")
    void testSuccessfulAttendanceWithinSchedule() {
        LocalDateTime now = LocalDateTime.of(2026,3,30,8,0);// 8:00am
        when(clock.getCurrentDateTime()).thenReturn(now);
        when(config.getStartTime()).thenReturn(LocalTime.of(8,0));
        when(config.getLateToleranceMinutes()).thenReturn(15);
        when(repository.hasCheckedToday("EMP001")).thenReturn(false);

        //ejecutamos
        String result = attendanceService.registerAttendance("EMP001", "huella");
        //verificamos
        assertEquals("Asistencia registrada: Entrada a tiempo", result);
        // verificamos si guardo
        verify(repository, times(1)).saveAttendance(eq("EMP001"), eq("huella"),eq(now), eq("ON_TIME"));
    }

 */
//TEST02
@Test
@DisplayName("Registro con tardanza fuera de tolerancia debe marcar como tarde")
void testLateAttendanceBeyondTolerance() {
    LocalDateTime now = LocalDateTime.of(2026,3,30,8,31);// 8:31am es tarde
    when(clock.getCurrentDateTime()).thenReturn(now);
    when(config.getStartTime()).thenReturn(LocalTime.of(8,0));
    when(config.getLateToleranceMinutes()).thenReturn(15);// tolerancia hasta las 8:15am
    when(repository.hasCheckedToday("EMP002")).thenReturn(false);

    //ejecutamos
    String result = attendanceService.registerAttendance("EMP002", "codigo");
    //verificamos
    assertEquals("Asistencia registrada: Tardanza", result);
    // verificamos si guardo
    verify(repository, times(1)).saveAttendance(eq("EMP002"), eq("codigo"),eq(now), eq("LATE"));
}
}