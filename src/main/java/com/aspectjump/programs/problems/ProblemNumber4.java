package com.aspectjump.programs.problems;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ProblemNumber4 {
    private static final int MINUTES_PER_HOUR = 60;
    private static final int STUDY_BLOCK_DURATION = 25;
    
    public static void main(String[] args) {
        new ProblemNumber1().manageStudySchedule();
    }
    
    public void manageStudySchedule() {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))) {
            int timeInMinutes = readValidInput(reader);
            Schedule schedule = new Schedule(timeInMinutes);
            displaySchedule(schedule);
        } catch (IOException e) {
            System.err.println("Error reading input: " + e.getMessage());
        }
    }
    
    private int readValidInput(BufferedReader reader) throws IOException {
        while (true) {
            try {
                System.out.print("Enter total minutes to study: ");
                int minutes = Integer.parseInt(reader.readLine().trim());
                if (minutes <= 0) {
                    System.out.println("Please enter a positive number of minutes.");
                    continue;
                }
                return minutes;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
    
    private void displaySchedule(Schedule schedule) {
        System.out.println("\nStudy Schedule Breakdown:");
        System.out.println("Hours: " + schedule.getHours());
        System.out.println("Minutes: " + schedule.getMinutes());
        System.out.println("Complete 25-minute blocks: " + schedule.getTwentyFiveMinuteBlocks());
        System.out.println("Remaining minutes: " + schedule.getRemainingMinutes());
    }
    
    static class Schedule {
        private final int timeInMinutes;
        
        public Schedule(int timeInMinutes) {
            this.timeInMinutes = timeInMinutes;
        }
        
        public int getHours() {
            return timeInMinutes / MINUTES_PER_HOUR;
        }
        
        public int getMinutes() {
            return timeInMinutes % MINUTES_PER_HOUR;
        }
        
        public int getTwentyFiveMinuteBlocks() {
            return timeInMinutes / STUDY_BLOCK_DURATION;
        }
        
        public int getRemainingMinutes() {
            return timeInMinutes % STUDY_BLOCK_DURATION;
        }
    }
}