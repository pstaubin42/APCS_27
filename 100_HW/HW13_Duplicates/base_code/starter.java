/*
 *	Author: Pascal
 *  Date: 11/10/26
 * 	Collaborator(s): 
*/

import java.util.*;

class starter {
	public static void main(String args[]) {
		int [] arr = new int[20];	// The array in question
		
		for(int x = 0; x < 20; x++){
			arr[x] = (int)(10*Math.random()+1);
			
		}
		System.out.println("The array: ");
		for(int i = 0; i<20; i++) {
			System.out.print(arr[i] + " ");
		}
		System.out.println();
		
		
		dupeChecker(arr);
		contsChecker(arr);


	}

	public static void dupeChecker (int [] arr) {
		int [] dupes = new int[20];	//stores index of duplicates
		int countD = 0; // dupe counter

		int target = (int)(10*Math.random()+1);
		System.out.println("Checking for dupes of " + target);
		
		int x = 0;
		for(int i = 0; i < 20; i++) {
			if(target == arr[i]){
				dupes[countD] = i;
				countD ++;
			}	
		}
		System.out.println();

		System.out.println(countD + " duplicates of " + target);
		for (int i = 0; i < countD; i++) {
			System.out.println("Dupe at: " + dupes[i]);
		}
		System.out.println();

	}

	public static void contsChecker(int [] arr){
		int [] conts = new int[20];	//store index of conts
		int [] bruh = new int[19];	//store what # conts are
		int countC = 0;	// conts counter
		int yo = 0;	// bruh counter, counts number of indexes that have a conts, counts instances of consecutivity
	
		for (int i = 0; i<19; i++) {
			if(arr[i] == arr[i+1]){
				conts[countC] = i;
				countC++;
				conts[countC] = i+1;
				countC++;
				bruh[yo] = i;
				yo ++;
			}
		}
		
		int y = 0;
		for (int i = 0; i < yo; i++){
			System.out.print(bruh[i] + " repeats at ");
			while(y<2) {
				System.out.print(conts[y] + ", ");
				y++;
			}
		}
		System.out.println();

	}

	

}
