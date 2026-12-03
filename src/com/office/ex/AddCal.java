package com.office.ex;

public class AddCal implements IOperator {
	
	// 덧셈
	private void addCal(int n1, int n2) {
		int result = n1 + n2;
		System.out.println("result: " + result);
	}

	@Override
	public void operate(int n1, int n2) {
		addCal(n1, n2);
		
	}

}
