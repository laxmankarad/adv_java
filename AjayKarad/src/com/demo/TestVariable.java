package com.demo;

import java.util.stream.Stream;

public class TestVariable {
	public static void main(String[] arg) {
		int [][] arr2=new int[3][];
		ArrayVariableService.acceptData(arr2);
		ArrayVariableService.displayData(arr2);
		int[] arr=ArrayVariableService.findminROwwise(arr2);
		for(int i=0;i<arr.length;i++) {
			System.out.println("Minimum of" +i+"th row -->" +arr[i]);
		}
		
		for (int num:arr) {
			System.out.println("Minimum of row --->" +num);
		}
		Stream.of(arr).forEach(num-> System.out.println("minimum of th row --->"+num));
		arr=ArrayVariableService.findminColumnwise(arr2);
		
		for(int i=0; i<arr.length;i++) {
			System.out.println("Minimum of" )
		}
	}

}
