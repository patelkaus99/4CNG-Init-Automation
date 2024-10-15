package core.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

@Test
@CucumberOptions(
        plugin = {
                "pretty",
                "html:target/cucumber/cucumber.html" ,
                "me.jvt.cucumber.report.PrettyReports:target/cucumber/",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
        },
        glue = {"core"},
        features = "src/test/resources/features",
        tags = "@smoke-client-journey")


public class ClientJourneySmokeTestRunnerTest extends AbstractTestNGCucumberTests {

    /**
     * https://cucumber.io/docs/guides/parallel-execution/#testng
     *
     * Cucumber can be executed in parallel using TestNG and Maven test execution
     * plugins by setting the dataprovider parallel option to true.
     *
     * In TestNG the scenarios and rows in a scenario outline are executed in
     * multiple threads. One can use either Maven Surefire or Failsafe plugin for
     * executing the runners.
     **/


    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
