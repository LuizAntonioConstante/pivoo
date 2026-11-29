package com.dev.pivoo.scheduler.repository;

import com.dev.pivoo.model.timeslot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface SchedulerRepository extends JpaRepository<timeslot, Long> {

    @Query("SELECT t FROM timeslot t WHERE t.timeslot_date < :now AND t.cancel_date IS NULL")
    List<timeslot> findOverdueSchedules(@Param("now") LocalDateTime today);
}
