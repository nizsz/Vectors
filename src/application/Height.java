package application;

import java.util.Locale;
import java.util.Scanner;

public class Height {
	public static void main(String[]args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Quantas pessoas serao digitadas? ");
		
		int n = sc.nextInt();
		
		String[] names = new String[n];
		int[] age = new int[n];
		double[] height = new double[n];
		
		
		for(int i=0; i<n ; i++) {	
			System.out.println("Dados da " + (i+1) + "a pessoa:");
			System.out.print("Nome: ");
			names[i] = sc.next();
			System.out.print("Idade: ");
			age[i] = sc.nextInt();
			System.out.print("Altura: ");
			height[i] = sc.nextDouble();
		}
		
		double sum = 0.0;
		
		for (int i=0; i<n; i++) {
			sum = sum + height[i];
		}
		
		double avgHeight = sum / n;
		System.out.println();
		System.out.printf("Altura media: %.2f%n", avgHeight);
		
		int count = 0;
		
		for (int i = 0; i<n; i++) {
			if (age[i] < 16) {
				count += 1;
			}
		}
		
		double percent = count * 100.0 / n;
		
		System.out.printf("Pessoas com menos de 16 anos: %.2f%%%n", percent);
		
		for (int i = 0; i<n; i++) {
			if (age[i] < 16) {
				System.out.println(names[i]);
			}
		}
		
		
		sc.close();
	}
}
