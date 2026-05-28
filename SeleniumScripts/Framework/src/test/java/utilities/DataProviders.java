package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {
	
	@DataProvider(name="LoginData")
	public Object[][] getData() throws IOException{
		
		
		
		String path="/Users/bincymathew/eclipse-workspace/Framework/testData/LoginData.xlsx";
		//String path="./testData/LoginData.xlsx";
		
		
		
		System.out.println(path);
		
		ExcelUtility xlutil=new ExcelUtility(path);
		System.out.println("Inside DataProvider");
		
		int totalrows=xlutil.getRowCount("Sheet1");
		System.out.println(totalrows);
		int totalcols=xlutil.getCellCount("Sheet1",1);
		System.out.println(totalcols);
		Object[][] logindata=new Object[totalrows][totalcols];
		
		
		for (int i=1;i<=totalrows;i++) { //1  ignoring header
			
			for(int j=0;j<totalcols;j++) {
				
				logindata[i-1][j]=xlutil.getCellData("Sheet1", i, j);  //index start from 0
			}
		}
		/*System.out.println(logindata[0][0]);
		System.out.println(logindata[0][1]);
		System.out.println(logindata[0][2]);
		
		System.out.println(logindata[1][0]);
		System.out.println(logindata[1][1]);
		System.out.println(logindata[1][2]);
		
		System.out.println(logindata[2][0]);
		System.out.println(logindata[2][1]);
		System.out.println(logindata[2][2]);
		
		System.out.println(logindata[3][0]);
		System.out.println(logindata[3][1]);
		System.out.println(logindata[3][2]);
		
		System.out.println(logindata[4][0]);
		System.out.println(logindata[4][1]);
		System.out.println(logindata[4][2]);*/
		
	
		return logindata; //returning 2 dim array
		
		
	}

}
