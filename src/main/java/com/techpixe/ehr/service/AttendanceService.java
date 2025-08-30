package com.techpixe.ehr.service;

import com.techpixe.ehr.entity.Attendance;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

public interface AttendanceService {
    Attendance createAttendance(Long empId, LocalTime punchIn,  LocalDate date);



    Attendance updateAttendance(Long id,LocalTime punchOut,
                               
                                LocalTime punchIn,
                                
                                LocalDate  date,
                                String   name);


    Attendance getAttendanceByDate(Long empId, LocalDate date);

}
