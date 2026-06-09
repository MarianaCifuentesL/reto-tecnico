package co.com.movii.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/",
        //tags = "@orders",
        snippets = CucumberOptions.SnippetType.CAMELCASE,
        glue = "co.com.movii.stepDefinitions"
)
public class MoviiPromotionsRunner {
}