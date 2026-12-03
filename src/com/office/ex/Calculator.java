package com.office.ex;

public class Calculator {
	
	public void doOperate(int n1, int n2, IOperator iOperator) {
		iOperator.operate(n1, n2);
	}
	
	/*
	// 덧셈
	public void addCal(int n1, int n2) {
		//int result = n1 + n2;
		//System.out.println("result: " + result);
		
		//AddCal addCal = new AddCal();
		//addCal.addCal(n1, n2);
		IOperator operator = new AddCal();
		operator.operate(n1, n2);
		
	}
	
	// 뺄셈
	public void subCal(int n1, int n2) {
		//int result = n1 - n2;
		//System.out.println("result: " + result);
	
		//SubCal subCal = new SubCal();
		//subCal.subCal(n1, n2);
		IOperator operator = new SubCal();
		operator.operate(n1, n2);
		
	}
		
	// 곱셈
	public void mulCal(int n1, int n2) {
		//int result = n1 * n2;
		//System.out.println("result: " + result);
	
		//MulCal mulCal = new MulCal();
		//mulCal.mulCal(n1, n2);
		IOperator operator = new MulCal();
		operator.operate(n1, n2);
		
	}
	
	// 나눗셈
	public void divCal(int n1, int n2) {
		//int result = n1 / n2;
		//System.out.println("result: " + result);
	
		//DivCal divCal = new DivCal();
		//divCal.divCal(n1, n2);
		IOperator operator = new DivCal();
		operator.operate(n1, n2);
		
	}
	*/
}
