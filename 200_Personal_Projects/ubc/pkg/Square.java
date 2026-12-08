/*
 *	Author:  
 *  Date: 
*/

package pkg;
import java.util.Scanner;
import java.util.Random;


public class Square {
	boolean bomb;    //is bomb or no
	boolean marked;		// is marked or no
	boolean mined;		// is mined or no
	public String display;		// green square, number, or flag
	int num;		// number of mines in its radius.
	public String [] numEmojis;



	public Square() {
		display = "🟩";



		numEmojis = new String[9];
		numEmojis [0] = " ";
		numEmojis [1] = "1";
		numEmojis [2] = "2";
		numEmojis [3] = "3";
		numEmojis [4] = "4";
		numEmojis [5] = "5";
		numEmojis [6] =	"6";
		numEmojis [7] = "7";
		numEmojis [8] = "8";
		
	}

	
	public void dig(){
		if (bomb) {
			System.out.println("");
		} else {
			display = "" + num;
		}
		 
	}

	public void mark(){
		display = "🚩";
	}

}
