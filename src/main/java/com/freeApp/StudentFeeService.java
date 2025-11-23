package com.freeApp;

public class StudentFeeService {
	
	private DiscountServic discountServic;
	
	StudentFeeService(DiscountServic discountServic) {
		this.discountServic = discountServic;
	}
	
	public int calculateFinalFee() {
		int fee = 10000;
		
		int dis = discountServic.disAmount();
		return fee - dis;	
	}

}
