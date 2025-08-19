package com;

public class laptoop extends laptop {
	public static void main(String[]args) {
		System.out.println("laptop details");
		laptop m=new laptop();
		m.setcompany("dell");
		m.setmodel("version 13");
		m.setmemory("512 GB");
		m.setRAM("32 GB");
		m.setcost("75000");
		m.display();
}
}