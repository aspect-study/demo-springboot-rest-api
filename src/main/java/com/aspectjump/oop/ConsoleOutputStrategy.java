package com.aspectjump.oop;

public class ConsoleOutputStrategy implements OutputStrategy {

	@Override
	public void displaySchedule(Schedule schedule) {
		
		System.out.println();
		System.out.println("Study Schedule Breakdown:");
		System.out.println("Hours: " + schedule.getHour());
		System.out.println("Minutes: " + schedule.getMinutes());
		System.out.println("Complete 25-minute block: " + schedule.getTwentyFivMinutesBlocks());
		System.out.println("Remaining minutes: " + schedule.getRemainingMinutes());
		
	}

}
