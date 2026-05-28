package testRunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)

@CucumberOptions(features="src/test/resources/Features/Login.feature",glue={"StepDefenitions"},
dryRun=false,
monochrome=true,
plugin={"pretty",
		"junit:target/JunitReports/report.json" ,
		"html:test-output",
         "html:target/HtmlReports/report.html"},
tags="@sanity"

		)

public class TestRunner2 {

}
