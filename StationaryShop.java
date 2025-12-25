package com.java;

public class StationaryShop {
	int rawMaterial = 18000;
	int labourCost = 12000;
	int factoryOverhead = 6000;
	int wastageofMaterialPercentage = 5;
	int scrapWastageSoldPercentage = 2;
	int AdditionalCost = 7000;
	int TotalProduction = 2000;

	double wastage = rawMaterial * percentage(wastageofMaterialPercentage);
	double scrapRecovery = rawMaterial * percentage(scrapWastageSoldPercentage);
	double net_cost = rawMaterial + wastage - scrapRecovery;

	double percentage(double n) {
		return n / 100;
	}

	double calcu() {
		double TotalCost = (net_cost + labourCost + factoryOverhead + AdditionalCost);
		return TotalCost;
	}

	void display() {
		System.out.println(rawMaterial);
		System.out.println(labourCost);
		System.out.println(factoryOverhead);
		System.out.println(wastageofMaterialPercentage);
		System.out.println(scrapWastageSoldPercentage);

		System.out.println("*************************************");

		System.out.println(wastage);
		System.out.println(scrapRecovery);
		System.out.println(AdditionalCost);
		System.out.println(TotalProduction);
		double TotalCost = calcu();
		System.out.println("Total Cost :" + TotalCost);

		System.out.println(TotalCost / 2000);

		System.out.println(5.0 / 100);
	}

	public static void main(String[] args) {
		StationaryShop t1 = new StationaryShop();
		t1.display();

	}

}