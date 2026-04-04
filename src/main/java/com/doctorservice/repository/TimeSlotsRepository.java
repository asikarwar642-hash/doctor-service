package com.doctorservice.repository;

import com.doctorservice.entity.TimeSlots;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TimeSlotsRepository extends JpaRepository <TimeSlots,Long> {
    @Query(value = "SELECT * FROM time_slots WHERE schedule_id =:scheduleId", nativeQuery = true)
    List<TimeSlots> getAllTImeSlots(@Param("scheduleId") long scheduleId,
                                    @Param("isAvailable") boolean isAvailable,
                                    @Param("slotDate") String slotDate);
}
