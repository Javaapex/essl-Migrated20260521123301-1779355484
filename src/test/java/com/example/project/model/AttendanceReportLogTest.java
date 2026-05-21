```java
package com.example.project.model;


import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import com.example.project.service.AttendanceReportLogService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class AttendanceReportLogTest {

    @Mock
    private AttendanceReportLogService attendanceReportLogService;

    @InjectMocks
    private AttendanceReportLog attendanceReportLog;

    @BeforeEach
    void setup() {
        attendanceReportLog = new AttendanceReportLog();
    }

    @Test
    void testGetId() {
        // Arrange
        Long expectedId = 1L;

        // Act
        attendanceReportLog.setId(expectedId);

        // Assert
        assertThat(attendanceReportLog.getId()).isEqualTo(expectedId);
    }

    @Test
    void testGetReportDate() {
        // Arrange
        LocalDate expectedReportDate = LocalDate.of(2022, 1, 1);

        // Act
        attendanceReportLog.setReportDate(expectedReportDate);

        // Assert
        assertThat(attendanceReportLog.getReportDate()).isEqualTo(expectedReportDate);
    }

    @Test
    void testGetType() {
        // Arrange
        String expectedType = "Daily";

        // Act
        attendanceReportLog.setType(expectedType);

        // Assert
        assertThat(attendanceReportLog.getType()).isEqualTo(expectedType);
    }

    @Test
    void testGetSummary() {
        // Arrange
        String expectedSummary = "18 employees, 2 weekend workers";

        // Act
        attendanceReportLog.setSummary(expectedSummary);

        // Assert
        assertThat(attendanceReportLog.getSummary()).isEqualTo(expectedSummary);
    }

    @Test
    void testGetStatus() {
        // Arrange
        String expectedStatus = "Success";

        // Act
        attendanceReportLog.setStatus(expectedStatus);

        // Assert
        assertThat(attendanceReportLog.getStatus()).isEqualTo(expectedStatus);
    }

    @Test
    void testSetIdNull() {
        // Act and Assert
        assertThrows(NullPointerException.class, () -> attendanceReportLog.setId(null));
    }

    @Test
    void testSetReportDateNull() {
        // Act and Assert
        assertThrows(NullPointerException.class, () -> attendanceReportLog.setReportDate(null));
    }

    @Test
    void testSetTypeNull() {
        // Act and Assert
        assertThrows(NullPointerException.class, () -> attendanceReportLog.setType(null));
    }

    @Test
    void testSetSummaryNull() {
        // Act and Assert
        assertThrows(NullPointerException.class, () -> attendanceReportLog.setSummary(null));
    }

    @Test
    void testSetStatusNull() {
        // Act and Assert
        assertThrows(NullPointerException.class, () -> attendanceReportLog.setStatus(null));
    }
}
```