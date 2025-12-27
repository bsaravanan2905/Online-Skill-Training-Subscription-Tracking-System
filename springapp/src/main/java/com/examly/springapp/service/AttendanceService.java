package com.examly.springapp.service;

import com.examly.springapp.model.Attendance;
import java.util.List;
import java.util.Optional;

public interface AttendanceService {
    Attendance saveAttendance(Attendance attendance);
    Optional<Attendance> getAttendanceById(Long id);
    List<Attendance> getAllAttendances();
    Attendance updateAttendance(Long id, Attendance attendance);
    void deleteAttendance(Long id);
}
