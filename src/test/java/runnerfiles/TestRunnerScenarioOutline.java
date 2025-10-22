package runnerfiles;

import org.junit.runner.RunWith;

import io.cucumber.junit.CucumberOptions;
import io.cucumber.junit.Cucumber;

@RunWith(Cucumber.class)
@CucumberOptions(
	    features="src/test/resources/ScenarioOutline.feature",
	    glue= {"stepDefinition"},  // only this package
	    plugin={"pretty","html:target/scenarioOutlineReport.html"}
	)

public class TestRunnerScenarioOutline {

}
