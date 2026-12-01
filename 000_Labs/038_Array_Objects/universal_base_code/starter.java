/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		Wizard[] wizArmy = new Wizard[100];
		int wizCount = 100;
		Warrior[] warArmy = new Warrior[100];
		int warCount = 100;

		for(int i = 0; i < wizArmy.length; i++) {
			wizArmy[i] = new Wizard();
		}

		for (int i = 0; i < warArmy.length; i++) {
			warArmy[i] = new Warrior();
		}

		while ((wizCount > 0) && (warCount > 0)){
			wizArmy[100-wizCount].attack(warArmy[100-warCount]);
			if(warArmy[100-warCount].isDead()){
				warCount--;
			} 
			if((wizCount<=0)||(warCount<=0)){
				break;
			}
			warArmy[100-warCount].attack(wizArmy[100-wizCount]);
			if(wizArmy[100-wizCount].isDead()){
				wizCount--;
			}
			
			
		}
		if (wizCount>0){
			System.out.println("The Wizards won, they have " + wizCount + " remaining");
		} else if (warCount>0){
			System.out.println("The Warriors won, they have " + warCount + " remaining");
		} else {
			System.out.println("error");
		}

	}

	
}
