package com.aspectjump.programs.problems;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Problem3 {
	/**
	 * Create a program that helps teachers 
	 * calculate the final grade for a student. The program should:
	 * Accept scores for 3 assignments (each scored out of 100)
	 * Calculate the average score
	 * Convert the average score to a letter grade
	 * Determine if the student passed or failed
	 *
	 *Grade conversion rules:
	 *90-100 = A
	 *80-89 = B
	 *70-79 = C
	 *60-69 = D
	 *Below 60 = F
	 *
	 *A student passes if they get a D or higher.
	 *
	 *OUTPUT:
	 *	Enter score for Assignment 1: 85
		Enter score for Assignment 2: 92
		Enter score for Assignment 3: 78

		Final Grade Report:
		Average Score: 85.0
		Letter Grade: B
		Status: PASSED
	 */
	final static int ZERO = 0;
	final static int ONE_HUNDRED = 100;
	public static void main(String[] args) {
		try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))) {
			double[] grade = new double[3];
			int score;
			for (int i = 0; i < grade.length; i++) {
				do {
					System.out.printf("Enter score for Assignment %d: ", i + 1);
					score = Integer.parseInt(reader.readLine());
					if (isInvalidScore(score)) {
						System.out.printf("Error: Score must be between %d and %d!%n", ZERO, ONE_HUNDRED);
					}
				}while(isInvalidScore(score));
				grade[i] = score;
			}
			display(grade);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	private static void display(double[] grades) {
		System.out.println();
		double averageScore = calculateAverage(grades);
		String letterGrade = convertGrade (averageScore);
		System.out.printf("Final Grade Report:%n");
		System.out.printf("Average Score: %.1f%n", averageScore);
		System.out.printf("Letter Grade: %s%n", letterGrade);
		System.out.printf("Status: %s%n", determineStatus(letterGrade));
	}

	public static String determineStatus(String letterGrade) {
		return "F".equals(letterGrade) ? "FAILED" : "PASSED";
	}

	private static boolean isInvalidScore(int score) {
		return score < ZERO || score > ONE_HUNDRED;
	}

	private static double calculateAverage(double[] grades) { 
		//Pede din ganito, pero okay din gamitin nalang yung stream kasi may sum function na.
		//int sum = 0;
		//for (double grade : grades) {
		//	sum += grade;
		//}
		return Arrays.stream(grades).sum() /  grades.length;
	}

	public static String convertGrade (Double averageScore) {
		String letterGrade;
		if (averageScore >= 90) {
			letterGrade = "A";
		} else if (averageScore >= 80) {
			letterGrade = "B";
		} else if (averageScore >= 70) {
			letterGrade = "C";
		} else if (averageScore >= 60) {
			letterGrade = "D";
		} else {
			letterGrade = "F";
		}
		return letterGrade;
	}
}
