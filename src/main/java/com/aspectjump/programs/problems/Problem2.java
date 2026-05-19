package com.aspectjump.programs.problems;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Problem2 {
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
		final int HOUR = 60;
		final int TWENTY_FIVE_MINUTE_BLOCK = 25;
		try (BufferedReader reader = 
				new BufferedReader(new InputStreamReader(System.in))) {
			System.out.printf("Enter total minutes to study: ");
			int timeInMinutes = Integer.parseInt(reader.readLine());
			
			int hours = timeInMinutes / HOUR;
			int minutes = timeInMinutes % HOUR;
			int twentyFiveMinuteBlocks = timeInMinutes / TWENTY_FIVE_MINUTE_BLOCK;
			int remainingMinutes = timeInMinutes % TWENTY_FIVE_MINUTE_BLOCK;
			System.out.println();
			System.out.println();
			System.out.printf("Study Schedule Breakdown:\n");
			System.out.printf("Hour: %d\n", hours);
			System.out.printf("Minutes: %d\n", minutes);
			System.out.printf("Complete 25-minute blocks: %d\n", 
					twentyFiveMinuteBlocks);
			System.out.printf("Remaining minutes: %d\n", remainingMinutes);
			
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

}
