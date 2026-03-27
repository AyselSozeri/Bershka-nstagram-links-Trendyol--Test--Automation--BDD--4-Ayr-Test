package steps;

import BaseFiles.JsonWebTypeReader;
import GeneralFiles.BasePage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.openqa.selenium.By;
import BaseFiles.DriverManager;
import io.cucumber.java.en.Given;
import java.util.Set;
import org.openqa.selenium.WebElement;
import java.util.List;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;







public class MainSteps {

    @And("^\"([^\"]*)\" tiklanir$")
    public void clickElement(String jsonParameterName) throws InterruptedException {
        By locator = JsonWebTypeReader.getLocator(jsonParameterName);
        BasePage basePage = new BasePage();
        basePage.clickElement(locator);
        Thread.sleep(2000);
    }

    @And("^\"([^\"]*)\" alanına \"([^\"]*)\" yazılır$")
    public void sendKeysToElement(String jsonParameterName, String text) {
        By locator = JsonWebTypeReader.getLocator(jsonParameterName);
        BasePage basePage = new BasePage();
        basePage.typeText(locator, text);
    }

    @And("^\"([^\"]*)\" alani icin ekrani asagi kaydir$")
    public void scrollDown(String jsonParameterName) {
        By locator = JsonWebTypeReader.getLocator(jsonParameterName);
        BasePage basePage = new BasePage();
        basePage.scrollDown(locator);
    }

    @Then("^\"([^\"]*)\" yazısı \"([^\"]*)\" içermelidir$")
    public void textShouldContain(String jsonParameterName, String expectedText) {
        By locator = JsonWebTypeReader.getLocator(jsonParameterName);
        BasePage basePage = new BasePage();
        String actualText = basePage.getText(locator);
        if (!actualText.contains(expectedText)) {
            throw new AssertionError("Beklenen metin: \"" + expectedText + "\", Ancak bulunan: \"" + actualText + "\"");
        }
    }


    @And("^\"([^\"]*)\" JS ile tiklanir$")
    public void jsClick(String jsonParameterName) {
        By locator = JsonWebTypeReader.getLocator(jsonParameterName);
        BasePage basePage = new BasePage();
        basePage.clickWithJS(locator);
    }


    @Then("^\"([^\"]*)\" elementi artık görünmemelidir$")
    public void elementShouldNotBeVisible(String jsonParameterName) {
        By locator = JsonWebTypeReader.getLocator(jsonParameterName);
        BasePage basePage = new BasePage();
        boolean isDisplayed = basePage.isElementDisplayed(locator);
        if (isDisplayed) {
            throw new AssertionError("Beklenmeyen şekilde hala görünüyor: " + jsonParameterName);
        }
    }

    @And("^\"([^\"]*)\" scroll edilip JS ile tiklanir$")
    public void scrollAndJSClick(String jsonParameterName) {
        By locator = JsonWebTypeReader.getLocator(jsonParameterName);
        BasePage basePage = new BasePage();
        basePage.scrollAndClickWithJS(locator);
    }


    @Given("Trendyol anasayfasına gidilir")
    public void goToTrendyolHomePage() {
        DriverManager.getDriver().get("https://www.trendyol.com/");
    }


    @Given("ınstagram anasayfasına gidilir")
    public void goToInstagramHomePage() {
        DriverManager.getDriver().get("https://www.instagram.com/");
    }


    @Given("Bershka anasayfasına gidilir")
    public void goToBershkaHomePage() {
        DriverManager.getDriver().get("https://www.bershka.com/tr/");
    }




    @And("yeni açılan sekmeye geçilir")
    public void switchToNewTab() {
        // Mevcut sekmeyi al
        String currentWindow = DriverManager.getDriver().getWindowHandle();

        // Tüm açık sekmeleri al
        Set<String> allWindows = DriverManager.getDriver().getWindowHandles();

        for (String window : allWindows) {
            if (!window.equals(currentWindow)) {
                DriverManager.getDriver().switchTo().window(window);
                break;

            }
        }
    }


    @And("sepete gidilir")
    public void goToCart() {
        DriverManager.getDriver().get("https://www.trendyol.com/sepetim");
    }


    @And("cantanın sepette oldugunu dogrula")
    public void verifyBagInCart() {
        String expectedProduct = "Penti Marget Ekru Çanta"; // beklenen ürün adı

        // Sayfa kaynağını al
        String pageSource = DriverManager.getDriver().getPageSource();

        // Kontrol et ve logla
        if (pageSource.contains(expectedProduct)) {
            System.out.println("✅ Sepetteki ürün bulundu: " + expectedProduct);
        } else {
            throw new AssertionError("❌ Sepette '" + expectedProduct + "' bulunamadı!");
        }
    }


    @And("sepetteki ürün silinir ve silindiği doğrulanır")
    public void deleteProductFromCartAndVerify() throws InterruptedException {
        BasePage basePage = new BasePage();

        // Ürün adının bulunduğu elementin xpath'i
        By productNameLocator = By.xpath("//div[contains(@class,'pb-basket-item')]//span[contains(@class,'pb-item')]");

        List<WebElement> products = DriverManager.getDriver().findElements(productNameLocator);

        if (products.isEmpty()) {
            System.out.println("ℹ️ Sepet zaten boştu, silinecek ürün yok.");
            return;
        }

        WebElement productElement = products.get(0);
        String productName = productElement.getAttribute("innerText").trim(); // daha güvenli
        System.out.println("🛒 Sepette silinecek ürün bulundu: " + productName);

        // Silme butonu
        By deleteButtonLocator = By.xpath("//div[contains(@class,'pb-basket-item')]//i[contains(@class,'i-trash')]");
        basePage.clickElement(deleteButtonLocator);
        System.out.println("🗑 '" + productName + "' silme butonuna tıklandı.");

        // DOM güncellenmesini bekle
        Thread.sleep(2000);

        // Sayfa kaynağından tekrar kontrol et
        String updatedPageSource = DriverManager.getDriver().getPageSource();

        if (updatedPageSource.contains(productName)) {
            throw new AssertionError("❌ '" + productName + "' sepette hâlâ var! Silinemedi.");
        } else {
            System.out.println("✅ '" + productName + "' başarıyla sepetten silindi.");
        }
    }


    @And("Sepetin bos oldugunu dogrula")
    public void verifyCartIsEmptyByAbsenceOfElement() {
        By sepetUrunElement = By.xpath("//div[@class='pb-basket-item checkout-saving-enabled']");
        BasePage basePage = new BasePage();

        boolean elementVar = basePage.isElementPresent(sepetUrunElement);

        if (elementVar) {
            throw new AssertionError("❌ Sepet dolu! Ürün elementi DOM'da bulundu.");
        } else {
            System.out.println("✅ Sepet boş. Ürün elementi DOM'da bulunamadı.");
        }
    }



}
