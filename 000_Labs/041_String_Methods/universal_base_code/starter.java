/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a full name, first and last");
		String name = sc.nextLine();
 
		int spaInd = name.indexOf(" ");
		System.out.println("The last name is: ");
		System.out.println(name.substring(spaInd + 1));

		
	}
}
