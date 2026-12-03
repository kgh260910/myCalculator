package com.office.ex;

public class MainClass {

	public static void main(String[] args) {
		
		Calculator calculator = new Calculator();
		
		/*
		calculator.addCal(20, 10); // 30
		calculator.subCal(20, 10); // 10
		calculator.mulCal(20, 10); // 200
		calculator.divCal(20, 10); // 2
		*/
		/*
		calculator.doOperate(20, 10, new AddCal());
		calculator.doOperate(20, 10, new SubCal());
		calculator.doOperate(20, 10, new MulCal());
		calculator.doOperate(20, 10, new DivCal());
		*/
		new Assembler().execute();

	}

}
