```java
package com.example.project.cron;

import com.example.project.controller.AttendanceController;
import com.example.project.service.WeeklyAttendanceReportService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AttendanceCronPMTest {

    @Mock
    private WeeklyAttendanceReportService weeklyReportService;

    @Mock
    private AttendanceController attendanceController;

    @InjectMocks
    private AttendanceCronPM attendanceCronPM;

    @BeforeEach
    public void setup() {
        attendanceCronPM = new AttendanceCronPM(weeklyReportService, attendanceController);
    }

    @Test
    public void sendDailyEmail_NoArgs_SendEmail() {
        // Arrange
        when(attendanceController.sendAttendanceEmailHtml(anyString(), anyString(), anyString(), anyString())).thenReturn("Email sent");

        // Act
        attendanceCronPM.sendDailyEmail();

        // Assert
        verify(attendanceController, times(1)).sendAttendanceEmailHtml(anyString(), anyString(), anyString(), anyString());
        verifyNoMoreInteractions(attendanceController);
    }

    @Test
    public void sendDailyEmail_Exception_LogError() {
        // Arrange
        when(attendanceController.sendAttendanceEmailHtml(anyString(), anyString(), anyString(), anyString())).thenThrow(new RuntimeException("Test exception"));

        // Act
        attendanceCronPM.sendDailyEmail();

        // Assert
        verify(attendanceController, times(1)).sendAttendanceEmailHtml(anyString(), anyString(), anyString(), anyString());
        verifyNoMoreInteractions(attendanceController);
        assertEquals("Error while executing daily attendance cron", attendanceCronPM.log.getName());
    }

    @Test
    public void sendWeeklyEmail_ValidDates_SendEmail() {
        // Arrange
        LocalDate today = LocalDate.now();
        LocalDate currentMonday = today.minusDays(today.getDayOfWeek().getValue() - 1);
        LocalDate previousMonday = currentMonday.minusWeeks(1);
        when(weeklyReportService.getWeekStartMonday(any())).thenReturn(currentMonday);
        when(attendanceController.sendWeeklyAttendanceEmailHtml(anyString(), anyString())).thenReturn("Email sent");

        // Act
        attendanceCronPM.sendWeeklyEmail();

        // Assert
        verify(attendanceController, times(1)).sendWeeklyAttendanceEmailHtml(previousMonday.toString(), "Cron");
        verify(weeklyReportService, times(1)).getWeekStartMonday(today);
        verifyNoMoreInteractions(attendanceController, weeklyReportService);
    }

    @Test
    public void sendWeeklyEmail_NullDates_SendEmail() {
        // Arrange
        when(weeklyReportService.getWeekStartMonday(any())).thenReturn(LocalDate.now());
        when(attendanceController.sendWeeklyAttendanceEmailHtml(anyString(), anyString())).thenReturn("Email sent");

        // Act
        attendanceCronPM.sendWeeklyEmail();

        // Assert
        verify(attendanceController, times(1)).sendWeeklyAttendanceEmailHtml(anyString(), "Cron");
        verify(weeklyReportService, times(1)).getWeekStartMonday(any());
        verifyNoMoreInteractions(attendanceController, weeklyReportService);
    }

    @Test
    public void sendWeeklyEmail_InvalidDates_SendEmail() {
        // Arrange
        LocalDate today = LocalDate.now();
        LocalDate currentMonday = today.minusDays(today.getDayOfWeek().getValue() - 1);
        LocalDate previousMonday = currentMonday.minusWeeks(1);
        when(weeklyReportService.getWeekStartMonday(any())).thenReturn(currentMonday);
        when(attendanceController.sendWeeklyAttendanceEmailHtml(anyString(), anyString())).thenThrow(new RuntimeException("Test exception"));

        // Act
        attendanceCronPM.sendWeeklyEmail();

        // Assert
        verify(attendanceController, times(1)).sendWeeklyAttendanceEmailHtml(previousMonday.toString(), "Cron");
        verify(weeklyReportService, times(1)).getWeekStartMonday(today);
        verifyNoMoreInteractions(attendanceController, weeklyReportService);
    }
}
```