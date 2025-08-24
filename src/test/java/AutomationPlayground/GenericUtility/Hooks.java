package AutomationPlayground.GenericUtility;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeStep;
import io.cucumber.java.Scenario;

public class Hooks extends Baseclass {
	
	public static ExtentSparkReporter spark;
	public static ExtentReports report;
	public static ExtentTest test;
	
	@Before
	public void launchthebrowser(Scenario scenario) {
	
	spark=new ExtentSparkReporter("./extentReport/extentReport.html");
	spark.config().setDocumentTitle("DocumentTitle");
	spark.config().setTheme(Theme.DARK);
	spark.config().setReportName("ReportName");

	
	 report = new ExtentReports();
	report.attachReporter(spark);
	report.setSystemInfo("Environment", "TestNG environment");
	report.setSystemInfo("ReporterName", "Chandan_Rayappa ");
	report.setSystemInfo("Platform", "Windows 11");
	report.setSystemInfo("UnitTesting Tool", " TESTNG");
	report.setSystemInfo("Build management Tool", "Maven");
	report.setSystemInfo("AutomationTool", "Selenium ");
	
	test = report.createTest(scenario.getName());
	test.createNode(scenario.getName());
	}
	
	
	{
		
		setup();
	}
	
	@BeforeStep
	public void beforeStep(Scenario scenario)
	{
		System.out.println("execute before step");
		
		
	}
	
	@AfterStep
	public void afterStep(Scenario scenario)
	{
		System.out.println("execute after step");
		  if(scenario.isFailed())
	        {
	        	test.log(Status.FAIL,scenario.getName());
	        }
	       
	        
	        else
	        {
	        	test.log(Status.PASS,scenario.getName());
	        }
		
		
	}
	
	@After
	public void afterScenario(Scenario scenario) 
	{
	
		tearDown();
		System.out.println("Completed Scenario: " + scenario.getName());
        System.out.println("Status: " + scenario.getStatus());
        if(scenario.isFailed())
        {
        	test.log(Status.FAIL,scenario.getName());
        }
       
        
        else
        {
        	test.log(Status.PASS,scenario.getName());
        }
        report.flush();
	}

}
