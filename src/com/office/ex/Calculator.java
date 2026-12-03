package com.office.ex;

public class Calculator {
	
	// 덧셈
	public void addCal(int n1, int n2) {
		//int result = n1 + n2;
		//System.out.println("result: " + result);
		
		AddCal addCal = new AddCal();
		addCal.addCal(n1, n2);
		
	}
	
	// 뺄셈
	public void subCal(int n1, int n2) {
		//int result = n1 - n2;
		//System.out.println("result: " + result);
	
		SubCal subCal = new SubCal();
		subCal.subCal(n1, n2);
		
	}
		
	// 곱셈
	public void mulCal(int n1, int n2) {
		//int result = n1 * n2;
		//System.out.println("result: " + result);
	
		MulCal mulCal = new MulCal();
		mulCal.mulCal(n1, n2);
		
	}
	
	// 나눗셈
	public void divCal(int n1, int n2) {
		//int result = n1 / n2;
		//System.out.println("result: " + result);
	
		DivCal divCal = new DivCal();
		divCal.divCal(n1, n2);

	}

}
