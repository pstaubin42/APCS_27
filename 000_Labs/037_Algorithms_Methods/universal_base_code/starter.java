/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		int[] nums = new int[100];
		for (int i = 0; i < 100; i++){
			nums[i] = (int)(1+100*Math.random());
		}

		toStringArray(nums);
		getArrayAverage(nums);
		getArrayMax(nums);
		getArrayMin(nums);

		
	}

	public static void toStringArray(int[] arr){
		for (int i = 0; i < arr.length; i++){
			System.out.println(arr[i]);
		}
	}

	public static double getArrayAverage(int[] arr){
		int total = 0;
		
		for (int i : arr){
			total += arr[i];
		}

		return total/arr.length;
	}
	
	public static int getArrayMax(int[] arr){
		int max = Integer.MIN_VALUE;
		for(int i : arr) {
			if (arr[i] > max){
				max = arr[i];
			}
		}
		return max;
	}

	public static int getArrayMin(int[] arr){
		int min = Integer.MAX_VALUE;
		for (int i : arr){
			if (arr[i] < min) {
				min = arr[i];
			}
		}
		return min;
	}
}
