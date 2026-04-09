package runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.runner.RunWith;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@RunWith(Cucumber.class)
@CucumberOptions(
        // FEATURE DOSYALARI - resources altındaki doğru yol
        features = "src/test/resources/features",

        // STEP DEFINITIONS paketi
        glue = {"stepdefinitions", "hooks"},

        // ALLURE PLUGIN'leri (sadece Allure için gerekli olanlar)
        plugin = {
                "pretty",                                    // Konsol çıktısı
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm", // ANA ALLURE PLUGIN
                "json:target/allure-results/cucumber.json",  // JSON raporu (Allure için)
                "junit:target/allure-results/junit.xml"      // JUnit XML (Allure için)
        },

        // RAPOR AYARLARI
        monochrome = true,           // Konsol çıktısını düzenle
        dryRun = false,              // Testleri çalıştır (false = çalıştır, true = sadece kontrol)

        // TAG FİLTRELEME (Opsiyonel - istediğiniz tag'i yazın)
        tags = "@JAVA-8",  // Örnek: sadece smoke veya regression tag'lı testler

        // ÖZELLİKLER
        //strict = true,               // Eksik step varsa test başarısız olsun
        publish = false              // Cucumber Cloud'a publish etme (false yapın)
)
public class ResourceRunner {

    private static final Logger logger = LogManager.getLogger(ResourceRunner.class);

    @BeforeClass
    public static void setUp() {
        logger.info("=========================================");
        logger.info("🔵 RESOURCE RUNNER BAŞLATILIYOR - ALLURE RAPOR AKTİF");
        logger.info("=========================================");

        // Allure sonuç klasörünü temizleme işareti
        System.setProperty("allure.results.directory", "target/allure-results");

        // Rapor ön ayarları
        System.setProperty("allure.link.issue.pattern", "https://github.com/lazKorsan/draftCucumber/issues/{}");
        System.setProperty("allure.link.tms.pattern", "https://your-testmanagement.com/{}");
    }

    @AfterClass
    public static void tearDown() {
        logger.info("=========================================");
        logger.info("🟢 TESTLER TAMAMLANDI - ALLURE RAPORU HAZIRLANIYOR");
        logger.info("=========================================");
        logger.info("📊 Raporu görmek için: mvn allure:serve");
        logger.info("📁 Rapor klasörü: target/allure-results");
    }
}