package stepDefination;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class hooks {
	

	@Before("@NetBanking")
	public void netBankingSetup() {
		System.out.println("setup the enteries in NetBanking");
		System.out.println("(*********************&&&&&&&&&&&&&&*********************************************************************************)");
	}
	@Before("@Mortgauge")
	public void mortgGauge() {
		System.out.println("setup the enteries in mortgauge");
		System.out.println("(*********************&&&&&&&&&&&&&&&**************)");
	}
	@After
	public void terDown() {
		System.out.println("clear all");
		System.out.println("(*********************&&&&&&&&&&&&&&&**************)");
	}
	//Before-->Background-->Scenrio-->After
}
