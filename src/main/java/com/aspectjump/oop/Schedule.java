package com.aspectjump.oop;

public class Schedule {
	
	private static final int MINUTE_PER_HOUR = 60;
	private static final int STUDY_BLOCK_DURATION = 25;
	
	private int timeInMinutes = 0;
	
	public Schedule(int timeInMinutes) {
		this.timeInMinutes = timeInMinutes;
	}

	public int getHour() {
		return timeInMinutes / MINUTE_PER_HOUR;
	}
	
	public int getMinutes() {
		return timeInMinutes % MINUTE_PER_HOUR;
	}
	
	public int getTwentyFivMinutesBlocks() {
		return timeInMinutes / STUDY_BLOCK_DURATION;
	}
	
	public int getRemainingMinutes() {
		return timeInMinutes % STUDY_BLOCK_DURATION;
	}
}
