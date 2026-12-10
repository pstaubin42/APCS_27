import java.util.*;
import java.io.*;

class starter {
	public static void main(String args[]) throws Exception {
		//Creating File instance to reference text file in Java
        File text = new File("./passwords.txt");			// This file must be in the same folder as your java/class files.
     
        //Creating Scanner instance to read File in Java
        Scanner numLines = new Scanner(text);			// Scanner for counting number of lines
        Scanner sc = new Scanner(text);					// New Scanner for taking in the lines.
     
	 	// Count number of lines in text file.
		int count = 0; 
        while(numLines.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
			numLines.nextLine();
            count++;
        }  
		
		String [] passwords = new String[count];		// This is the array you will be using.

        //Reading each line of the file using Scanner class
		int j = 0;
        while(sc.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
            String line = sc.nextLine();
            passwords[j] = line;
			j++;
        }  

		
        /* ----------------------------------------------------------------------------------------- */
		//! @ # $ % ^ & *


        int strLev1Count = 0;
        int strLev2Count = 0; 
        int strLev3Count = 0;
        
        
        String [] level1s = new String [999999];
        String [] level2s = new String [999999];
        String [] level3s = new String [999999];

        

        for (int i = 0; i < passwords.length; i++) {
            boolean hasThing = (passwords[i].contains("!") || passwords[i].contains("@") || passwords[i].contains("#") || passwords[i].contains("$") || passwords[i].contains("%") || passwords[i].contains("^") || passwords[i].contains("*"));
            boolean longEnough = passwords[i].length() >= 8;
            int strengthLevel = 0;
            if (hasThing) 
                strengthLevel++;
            if (longEnough) 
                strengthLevel += 2;

            if (strengthLevel == 1)  {
                level1s[strLev1Count] = passwords[i];
                strLev1Count++;
            } else if (strengthLevel == 2){
                 level2s[strLev2Count] = passwords[i];
                strLev2Count++;
            } else if (strengthLevel == 3) {
                level3s[strLev3Count] = passwords[i];
                strLev3Count++;
            }
        }

      
        System.out.println("Strength Level 1 passwords: " + strLev1Count);
        
        System.out.println("Strength Level 2 passwords: " + strLev2Count);
        

        System.out.println("Strength Level 3 passwords: " + strLev3Count);
        

	}
}
