package com.aspectjump.programs.problems;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ProblemNumber1 {
	
	/**
	 * Create a program that help student manage their study
	 * schedule. 
	 * 1. Accept the total minutes a student plans to study
	 * 2. Convert it into hours and remaining minutes
	 * 3. Calculate how may 25-minute study blocks they can complete
	 * 4. Show the remaining minutes the don't fit into a full 25-minute block
	 * 
	 * OUTPUT:
	 * 		Enter total minutes to study: 145

			Study Schedule Breakdown:
			Hours: 2
			Minutes: 25
			Complete 25-minute blocks: 5
			Remaining minutes: 20
	 */

	public static void main(String[] args) {
		new ProblemNumber1().manageStudySchedule();
	}
	
	public void manageStudySchedule() {
		try (BufferedReader reader = 
				new BufferedReader(new InputStreamReader(System.in))) {
			System.out.print("Enter total minutes to study:");
			int timeInMinutes = Integer.parseInt(reader.readLine());
			
			Schedule schedule = new ProblemNumber1().new Schedule(timeInMinutes);
			System.out.println("Study Schedule Breakdown:");
			System.out.println("Hour: " + schedule.getHours());
			System.out.println("Minutes: " + schedule.getMinutes());
			System.out.println("Complete 25-minute blocks: " + schedule.getTwentyFiveMinuteBlocks());
			System.out.println("Remaining minutes: " + schedule.getRemainingMinutes());
			
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	class Schedule {
		
		private int timeInMinutes;
		
		public Schedule(int timeInMinutes) {
			this.timeInMinutes = timeInMinutes;
		}

		public int getHours() {
			return timeInMinutes / 60;
		}

		public int getMinutes() {
			return timeInMinutes % 60;
		}

		public int getTwentyFiveMinuteBlocks() {
			return timeInMinutes / 25;
		}

		public int getRemainingMinutes() {
			return timeInMinutes % 25;
		}
		
	}

}
