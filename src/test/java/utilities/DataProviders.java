package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {
	
	@DataProvider(name="LoginData")
	public String[][] getData() throws IOException 
	{
		String path=".\\testData\\Opencart_LoginData.xlsx"; //taking xl from testData
		
		ExcelUtility xlutil=new ExcelUtility(path); //creating object for XLutility.. at the time of creating object for XLutility, we need to pass XLPath
				
		int totalrows=xlutil.getRowCount("Sheet1");
		int totalcols=xlutil.getCellCount("Sheet1", 1); //here we have to pass sheet name and row number
		
		String logindata[][]=new String[totalrows][totalcols]; //created for two dimensional array
		
		for(int i=1;i<=totalrows;i++) //1 //read the data from xl storing i
		{
			for(int j=0;j<totalcols;j++) //0 i is row j is col
			{
				logindata[i-1][j]=xlutil.getCellData("Sheet1", i, j); //1,0
			}
			
		}	
		return logindata; //returning two dimensional array
	}
	
	//Data provider 2
	//3....

}
