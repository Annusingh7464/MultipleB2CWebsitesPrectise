package utilities;



	import com.aventstack.extentreports.ExtentReports;
	import com.aventstack.extentreports.reporter.ExtentSparkReporter;
	import com.aventstack.extentreports.reporter.configuration.Theme;

	public class ReportGenrate  {
	    private static ExtentReports extent;

	    public static ExtentReports getInstance() {
	        if (extent == null) {
	            String reportPath = System.getProperty("user.dir") + "/reports/ExtentReport.html";
	            ExtentSparkReporter reporter = new ExtentSparkReporter(reportPath);
	            reporter.config().setTheme(Theme.DARK);
	            reporter.config().setDocumentTitle("B2C Multi-Site Test Report");
	            reporter.config().setReportName("Automation Results");

	            extent = new ExtentReports();
	            extent.attachReporter(reporter);
	            extent.setSystemInfo("Tester", "Arjun Singh");
	            extent.setSystemInfo("Environment", "QA");
	        }
	        return extent;
	    }
	}


