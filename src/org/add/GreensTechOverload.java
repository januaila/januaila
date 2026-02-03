package org.add;

public class GreensTechOverload {
	public void greensOmr() {
		System.out.println("greensTambaran");
	}
	public void greensOmr(String Address) {
		System.out.println("greens tamabaram");
	}
	public void greensOmr(int Address) {
		System.out.println(135+"xyz street");
	}
	public static void main(String[]args) {
		GreensTechOverload a=new GreensTechOverload();
		
		a.greensOmr();
		a.greensOmr(135);
		a.greensOmr("tamabaram");
	}

}
