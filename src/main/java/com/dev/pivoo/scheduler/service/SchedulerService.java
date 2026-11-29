package com.dev.pivoo.scheduler.service;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class SchedulerService {


    public void checkTimeslots(){

        System.out.println("Verifying the timeslots...");

        List<LocalDate> schedules = List.of(
                LocalDateTime.of(2026,10,20,20,00),
                LocalDateTime.of(2026,11,5,17,00),
                LocalDateTime.of(2026,11,18,22,00),
                LocalDateTime.of(2026,11,2,15,30)
        );

        List<LocalDateTime> schedulesNew = new ArrayList<>();

        for (LocalDateTime date : schedules){
            LocalDateTime scheduleNewDate = calculateNextDate(date);
            schedulesNew.add(scheduleNewDate);
        };

        System.out.println(schedulesNew);


    }

    public void testLate() {

        LocalDateTime scheduleDate = LocalDateTime.of(2026, 10, 20,20,00);
        LocalDateTime scheduleNewDate = calculateNextDate(scheduleDate);

        System.out.println("The schedule date is: " + scheduleDate);
        System.out.println("The schedule new date is: " + scheduleNewDate);



    }
w
    public LocalDateTime calculateNextDate(LocalDateTime scheduleDate){

        LocalDateTime scheduleNewDate = scheduleDate;

        while (scheduleNewDate.isBefore(LocalDateTime.now())){

            scheduleNewDate = scheduleNewDate.plusWeeks(1);
        }

        return scheduleNewDate;
    }
}
