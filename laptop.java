package com;

public class laptop {
	private String company;
	private String model;
	private String  memory;
	private String RAM;
	private  String   cost;
	public laptop() {
		}
	public laptop(String company ,String model, String memory,String  RAM, String   cost) {
		this.company=company;
		this.model=model;
		this.memory=memory;
		this.RAM=RAM;
		this.cost=cost;	
	}
	public void setcompany(String company) {
		this.company=company;
	}
	public String Getcompany()	{
	return company;
	}
public void   setmodel(String model) {
	
	this.model=model;
	
}
public String Getmodel() {
	return model;
	
}
public void setmemory(String memory) {
	this.memory=memory;
}
public String  Getmemory() {
	return memory;
}
public void setRAM(String RAM) {
	this.RAM=RAM;
}
public String  GetRAM() {
	return RAM;
	
}
public void setcost(String  cost) {
	this.cost=cost;
}
public String  Getcost() {
	return cost;
}
public void display() {
	System.out.println(" company of the laptop: " +Getcompany());
	System.out.println("model of the laptop:" +Getmodel());
	System.out.println("memory of the laptop:" +Getmemory());
	System.out.println("RAM of the laptop:" +GetRAM());
	System.out.println("cost of the laptop:" +Getcost());
}

}


