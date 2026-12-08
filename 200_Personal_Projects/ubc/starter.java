/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {

		Square [][] sqr = new Square[8][8];
		
		for(int i = 0; i < sqr.length; i++){
			fillArray(sqr[i]);
		}
		
		
	

		for(int i = 0; i < sqr.length; i++){
			for(int j = 0; j<8; j++){
				System.out.print(sqr[j][i].display);
			}
			System.out.println();
		}



		
	}

	public static void fillArray(Square [] arr){
		
		for (int i = 0; i < arr.length; i ++) {
			arr[i] = new Square();
	 	}
	}


}
