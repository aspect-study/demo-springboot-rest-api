package com.aspectjump.oop;

public class StudyScheduleManager {
	
	private final InputStrategy inputStrategy;
	private final OutputStrategy outputStrategy;
	
	public StudyScheduleManager(InputStrategy inputStrategy
			, OutputStrategy outputStrategy) {
		this.inputStrategy = inputStrategy;
		this.outputStrategy = outputStrategy;
	}

	private void manageSchedule() {
		try {
			int minutes = inputStrategy.getStudyMinutes();
			Schedule schedule = new ScheduleFactory().createSchedule(minutes);
			outputStrategy.displaySchedule(schedule);
		}catch (Exception e) {
			System.err.println("Erro reading input: " + e.getMessage());
		}
	}

	public static void main(String[] args) {
		
		StudyScheduleManager manager = new StudyScheduleManager
				(new ConsoleInputStrategy(), new ConsoleOutputStrategy());
		manager.manageSchedule();
		
	}

}
