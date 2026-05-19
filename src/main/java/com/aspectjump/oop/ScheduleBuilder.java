package com.aspectjump.oop;

public class ScheduleBuilder {
	
	private int timeInMinutes;
	
	public ScheduleBuilder withMinutes(int timeInMinutes) {
		this.timeInMinutes = timeInMinutes;
		return this;
	}
	
	public Schedule build() {
		return new Schedule(timeInMinutes);
	}

}
