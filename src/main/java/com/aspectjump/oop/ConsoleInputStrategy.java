package com.aspectjump.oop;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ConsoleInputStrategy implements InputStrategy {

	@Override
	public int getStudyMinutes() throws IOException {
		int minutes;

		try (BufferedReader reader = 
				new BufferedReader(
						new InputStreamReader(System.in))) {
			while(true) {
				try {
					System.out.println("Enter total minutes to study: ");
					minutes = Integer.parseInt(reader.readLine());
					if ( minutes <= 0 ) {
						System.out.println("Please enter a valid number of minutes.");
						continue;
					}
					return minutes;
				}catch (NumberFormatException e) {
					System.out.println("Please enter a valid number of minutes.");
					continue;
				}
			}
		}
	}

}
