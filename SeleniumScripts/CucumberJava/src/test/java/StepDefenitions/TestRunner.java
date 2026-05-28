package StepDefenitions;

import org.junit.runner.RunWith;

import io.cucumber.junit.CucumberOptions;
//add import stmt manually
import io.cucumber.junit.Cucumber;

//plugin={"pretty","html:target/HtmlReports/report.html"}
//plugin={"pretty","json:target/JSONReports/report.json"}
//plugin={"pretty","junit:target/JunitReports/report.xml"}

@RunWith(Cucumber.class)
@CucumberOptions(features="src/test/resources/Features",glue={"StepDefenitions"},monochrome=true,
plugin={"pretty","junit:target/JunitReports/report.json" ,
		"html:target/HtmlReports/report.html"},


tags="@smoketest"

		)
public class TestRunner {

}
