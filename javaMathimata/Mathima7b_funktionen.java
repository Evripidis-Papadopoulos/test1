package javaMathimata;

import java.util.Scanner;

public class Mathima7b_funktionen {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("δωσε εναν φυσικο αριθμο; ");
		int a = sc.nextInt();
		ausgabe(a);
		// TODO Auto-generated method stub

	}
	public static void ausgabe(int a) {
		
		for(int i=0;i<11;i++) {System.out.println(i+ "x" + a + "="+ i*a);}
		
		
	}
	

}
