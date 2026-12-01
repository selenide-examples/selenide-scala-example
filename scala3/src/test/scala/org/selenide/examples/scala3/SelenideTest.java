package org.selenide.examples.scala3;

import org.junit.Test;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.CollectionCondition.sizeLessThan;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.open;

public class SelenideTest {
  @Test
  public void webTestSample() {
    open("https://selenide.org");
    $(".site-footer").find(byText("Who uses Selenide")).click();
    $$("#selenide-users .user-card:not([hidden])").shouldHave(sizeGreaterThan(80));

    $$("#user-tags a").shouldHave(sizeGreaterThan(8));

    $("#user-tags a[data-tag=estonia]").click();
    $$("#selenide-users .user-card:not([hidden])").shouldHave(sizeGreaterThan(0), sizeLessThan(80));

    $("#user-tags a[data-tag=all]").click();
    $$("#selenide-users .user-card:not([hidden])").shouldHave(sizeGreaterThan(80));
  }
}
