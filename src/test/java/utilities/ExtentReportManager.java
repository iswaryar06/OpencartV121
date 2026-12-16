package utilities;

import java.awt.Desktop;
import java.io.File;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.apache.commons.mail.ImageHtmlEmail;
import org.apache.commons.mail.resolver.DataSourceUrlResolver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import testBase.BaseClass;

public class ExtentReportManager implements ITestListener{
	
	public ExtentSparkReporter sparkReporter; //UI of the report
	public ExtentReports extent; //populate common info on the report
	public ExtentTest test; //creating test case entries in the report and update status of the test methods
	
	String repName;
	
	
	//ITestContext provides the information about the current testNG Execution...We use it to access the current <test> configuration and retrieve parameters such as OS and browser from the TestNG XML, which can then be displayed in the report.
	public void onStart(ITestContext testContext) //testcontext --> which test method is going to execute, that test method is stored in this variable 
	{
		
		/* SimpleDateFormat df=new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss"); //it will give like 2026.08.... 
		Date dt=new Date(); //get the current date and time
		String currentdatetimestamp=df.format(dt); dt la store panrom*/
		
		String timeStamp=new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date()); //time Stamp
		
		repName="Test-Report-" + timeStamp + ".html"; //timeStamp will dynamically generated
		
		sparkReporter=new ExtentSparkReporter(".\\reports\\"+repName); //location of the report
		
		sparkReporter.config().setDocumentTitle("Automation Report"); //title of the report
		sparkReporter.config().setReportName("Functional Testing"); //name of the report
		sparkReporter.config().setTheme(Theme.DARK);
		
		extent=new ExtentReports();
		extent.attachReporter(sparkReporter); // this statement will combine ui and populated info
		
		extent.setSystemInfo("Application", "opencart");
		extent.setSystemInfo("Module", "Admin");
		extent.setSystemInfo("Sub Module", "Customers");
		extent.setSystemInfo("User Name", System.getProperty("user.name"));
		extent.setSystemInfo("Environment", "QA");	
		
		//capture os & browser dynamically from xml file to reports
		
		String os=testContext.getCurrentXmlTest().getParameter("os");
		extent.setSystemInfo("Operating System",os);
		
		String browser=testContext.getCurrentXmlTest().getParameter("broswer");
		extent.setSystemInfo("Browser",browser);
		
		//Groups info also i can also populate in reports		
		List <String> includedGroups = testContext.getCurrentXmlTest().getIncludedGroups(); //it will capture all groups whatever mentioned in xml file
		if(!includedGroups.isEmpty()) {
			extent.setSystemInfo("Groups", includedGroups.toString()); //some values are in group, print it
		}	
	}
	
	
	public void onTestSuccess(ITestResult result) //result contains all details of the test methods so we can find name of the test method
	{
		//here storing data not object
		test=extent.createTest(result.getTestClass().getName()); //create a new entry in the report and returns the name of the class which is passed (to display groups in report)
		test.assignCategory(result.getMethod().getGroups()); //to display groups in report
		test.log(Status.PASS, "Test case PASSED is:"+ result.getName()); //update status p/f/s
		
	}
	
	public void onTestFailure(ITestResult result)
	{
		test=extent.createTest(result.getTestClass().getName()); //creating new test entry in the report by getting name of the test
		test.assignCategory(result.getMethod().getGroups()); //to display groups in report
		
		test.log(Status.FAIL, result.getName()+" got failed");
		test.log(Status.INFO, result.getThrowable().getMessage());
		
		try
		{
			//we can't call directly from base class because it is not a static class...we want to create object for that
			
			String imgPath=new BaseClass().captureScreen(result.getName());
			test.addScreenCaptureFromPath(imgPath);
		}
		
		catch(Exception e1)
		{
			e1.printStackTrace();
		}
	}
	
	public void onTestSkipped(ITestResult result)
	{
		test=extent.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.SKIP, result.getName()+" got skipped");
		test.log(Status.INFO, result.getThrowable().getMessage());
	}
	
	public void onFinish(ITestContext context)
	{
		extent.flush(); //whatever we have created here, everything will update to the report
		
		//if report is generated we will open manually...for that case once the report is generated, it will open in browser automatically...for that write code
		
		String pathOfExtentReport=System.getProperty("user.dir")+"\\reports\\"+repName;
		File extentReport=new File(pathOfExtentReport);
		
		try
		{
			Desktop.getDesktop().browse(extentReport.toURI()); //desktop is a predefined class...getDesktop is a predefined class ...will open the report in browser automatically
		//uri is identifying the location of the report file
		
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		//as soon as the report is generated, send the reports to ur team automatically
		/*
		try
		{
			URL url=new URL("file:///"+System.getProperty("user.dir")+"\\reports\\"+repName);
			
			//Create the email message
			ImageHtmlEmail email = new ImageHtmlEmail();
			email.setDataSourceResolver(new DataSourceUrlResolver(url));
			email.setHostName("smtp.gmail.com");
			email.setSmtpPort(465);
			email.setAuthentication("iswaryaravichandran06@gmail.com", "Ishra@2003");
			email.setSSLOnConnect(true);
			email.setFrom("iswaryaravichandran06@gmail.com"); //Sender
			email.setSubject("Test Results");
			email.setMsg("Please find the attached Report...");
			email.addTo("iswaryasasi06@gmail.com"); //receiver
			email.attach(url,"extent report","please check report...");
			email.send(); //send the email
		}
		catch(Exception e)
		{
			e.printStackTrace();
		} */
	}
	
	

}

