package com.aspectjump.oop;

public class ScheduleFactory {
	
	public Schedule createSchedule(int minutes) {
		return new ScheduleBuilder()
				.withMinutes(minutes)
				.build();
	}

}
