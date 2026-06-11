package com.work.scheduler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.work.service.EmailService;

@Component
public class WeeklyReportScheduler {

    @Autowired
    private EmailService emailService;

//    // Every Monday at 9:00 AM
    @Scheduled(cron = "0 0 9 * * MON")
    public void sendReports() {

        System.out.println("Weekly Report Scheduler Started...");

        emailService.sendWeeklyReport();
    }
}