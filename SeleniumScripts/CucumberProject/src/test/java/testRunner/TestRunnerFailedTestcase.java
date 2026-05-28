package testRunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)

@CucumberOptions(features="src/test/resources/Features",glue={"StepDefenitions"},
dryRun=false,
monochrome=true,
plugin= {"pretty",
		"junit:target/JunitReports/report.json" ,
		"html:test-output",
         "html:target/HtmlReports/report.html",
		"rerun:target/failedrerun.txt"
		},
tags= "@smoketest or @regressiontest" 

		)

public class TestRunnerFailedTestcase {

}
