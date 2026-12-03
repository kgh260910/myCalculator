package com.office.ex;

public class MulCal implements IOperator {
	
	// 곱셈
	private void mulCal(int n1, int n2) {
		int result = n1 * n2;
		System.out.println("result: " + result);
	}

	@Override
	public void operate(int n1, int n2) {
		mulCal(n1, n2);
		
	}

}
