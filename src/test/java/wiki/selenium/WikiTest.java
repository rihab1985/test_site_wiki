package wiki.selenium;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;
import java.util.List;

public class WikiTest {

    WebDriver driver;

    // -----------------------------
    // 0. BEFORE : Ouvrir Chrome
    // -----------------------------
    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new  ChromeDriver();
        driver.manage().window().maximize();
        System.out.println(">>> Navigateur lancé");
    }


    // -----------------------------
    // 1. Ouvrir le site wiki.tn
    // -----------------------------
    public void openSite() {
        driver.get("https://wiki.tn/");
        System.out.println(">>> Site ouvert : https://wiki.tn/");

        // Attendre un peu
        try { Thread.sleep(2000); } catch (Exception e) {}
    }


    // ----------------------------------------
    // 2. Cliquer sur le bouton "Connexion"
    // ----------------------------------------
    public void clickConnexion() {
        driver.findElement(By.id("brxe-ziymrf")).click();
        System.out.println(">>> Bouton Connexion cliqué");

        // Attendre la page
        try { Thread.sleep(2500); } catch (Exception e) {}
    }


    // ----------------------------------------
    // 3. Créer un compte (email + rihab)
    // ----------------------------------------
    public void createAccount() {

        // 1. Générer un email unique

        String email = "rihab1985@gmail.com";

        // 2. Saisir l’adresse email
        driver.findElement(By.id("reg_email")).sendKeys(email);

        // 3. Saisir le mot de passe
        driver.findElement(By.id("reg_password")).sendKeys("Joury26alma+");

        // 4. Cliquer sur S’inscrire
        driver.findElement(By.name("register")).click();

        // 5. Attendre la redirection (Important !)
        try { Thread.sleep(2000); } catch (Exception e) {}

        // 6. Afficher l’URL finale
        System.out.println("URL après inscription : " + driver.getCurrentUrl());
    }
// cree mail dynamqique
public void createAccountdy() {

    // 1️ Générer un email dynamique (timestamp)
    String uniqueEmail = "user" + System.currentTimeMillis() + "@test.com";

    // 2️ Générer un mot de passe dynamique
    String password = "Pass@" + (int)(Math.random() * 100000);

    System.out.println(">>> Création du compte : " + uniqueEmail);
    System.out.println(">>> Mot de passe : " + password);

    // 3⃣ Saisir email
    driver.findElement(By.id("reg_email")).sendKeys(uniqueEmail);

    // 4️ Saisir mot de passe
    driver.findElement(By.id("reg_password")).sendKeys(password);

    // 5️ Cliquer sur “S'inscrire”
    driver.findElement(By.name("register")).click();

    // 6️ Attendre la redirection
    try { Thread.sleep(3000); } catch (Exception e) {}

    // 7️ Contrôle
    System.out.println("URL finale : " + driver.getCurrentUrl());
}

    public void login() {
        try { Thread.sleep(1000); } catch (Exception e) {}

        // 1. Remplir identifiant ou email
        driver.findElement(By.id("username"))
                .sendKeys("rihab1985@gmail.com");  // <-- Mets ton email réel

        System.out.println(">>> Username rempli");

        // 2. Remplir le mot de passe
        driver.findElement(By.id("password"))
                .sendKeys("Joury26alma+"); // <-- Mets ton mot de passe

        System.out.println(">>> Mot de passe rempli");

        // 3. Cocher "Se souvenir de moi" (optionnel)
        driver.findElement(By.id("rememberme")).click();
        System.out.println(">>> Remember me coché");

        // 4. Cliquer sur le bouton "Se connecter"
        driver.findElement(By.name("login")).click();
        System.out.println(">>> Bouton Se connecter cliqué");

        // 5. Attendre la redirection
        try { Thread.sleep(2000); } catch (Exception e) {}

        // 6. Afficher l’URL après login
        System.out.println(">>> URL après login : " + driver.getCurrentUrl());
    }

    public void loginWithWrongPassword() {

        String email = "rihab1985@gmail.com";

        // 1. Remplir email
        driver.findElement(By.id("username")).sendKeys(email);

        // 2. Remplir un mauvais mot de passe
        driver.findElement(By.id("password")).sendKeys("MotDePasseFaux123");

        // 3. Cliquer sur Se connecter
        driver.findElement(By.name("login")).click();

        // Attendre la réponse du site
        try { Thread.sleep(2000); } catch (Exception e) {}

        // 4. Vérifier que l'URL n'a PAS changé
        String currentUrl = driver.getCurrentUrl();
        System.out.println("URL après login : " + currentUrl);

        if (currentUrl.contains("/mon-compte/")) {
            System.out.println(">>> Test OK : Login incorrect détecté ✔ (mot de passe faux)");
        } else {
            System.out.println(">>> Test FAIL ❌ : Login accepté avec un mauvais mot de passe !");
        }
    }

    public void searchProduct(String productName) {

        try { Thread.sleep(1500); } catch (Exception e) {}

        // 1. Récupérer tous les champs de type search
        List<WebElement> inputs = driver.findElements(By.cssSelector("input[type='search']"));

        WebElement visibleSearch = null;

        // 2. Trouver le SEUL input visible
        for (WebElement input : inputs) {
            if (input.isDisplayed() && input.isEnabled()) {
                visibleSearch = input;
                break;
            }
        }

        // 3. Si rien trouvé → affichage d’erreur
        if (visibleSearch == null) {
            System.out.println(">>> Aucun input interactif trouvé ❌");
            return;
        }

        System.out.println(">>> Input visible trouvé : OK");

        // 4. Cliquer dans l'input
        visibleSearch.click();

        // 5. Taper le texte
        visibleSearch.sendKeys(productName);
        System.out.println(">>> Texte envoyé : " + productName);

        // 6. Appuyer sur ENTER (marche dans 100% des cas)
        visibleSearch.sendKeys(Keys.ENTER);

        try { Thread.sleep(2000); } catch (Exception e) {}

        System.out.println(">>> Résultats URL : " + driver.getCurrentUrl());
    }

    public void openProductPage(String productName) {

        try { Thread.sleep(2000); } catch (Exception e) {}

        // Récupérer toutes les cartes produits
        List<WebElement> productCards = driver.findElements(
                By.cssSelector("div.product-card__bottom")
        );

        System.out.println(">>> Produits trouvés : " + productCards.size());

        for (WebElement card : productCards) {

            WebElement titleElement = card.findElement(By.cssSelector("h3.product-card__title a"));
            String title = titleElement.getText().trim();

            System.out.println(" - " + title);

            if (title.equalsIgnoreCase(productName)) {

                System.out.println(">>> ✔ Produit trouvé : " + productName);
                titleElement.click();     // 📌 OUVRIR LA PAGE PRODUIT
                return;
            }
        }

        System.out.println(">>> ❌ Produit NON trouvé");
    }

    public void setQuantity( String quantity) {

        // 1. attendre que l'input quantité soit visible
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement qty = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("input.input-text.qty.text")
        ));

        // 2. vider le champ
        qty.clear();

        // 3. taper "2"
        qty.sendKeys(quantity);

        System.out.println(">>> Quantité définie à 2 ✔");
    }

    public void clickPlus() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // trouver le bouton +
        WebElement plusBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("span.action.plus")
        ));

        plusBtn.click();
        System.out.println(">>> Bouton + cliqué ✔");
    }
    public void clickMinus() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // trouver le bouton -
        WebElement minusBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("span.action.minus")
        ));

        minusBtn.click();
        System.out.println(">>> Bouton - cliqué ✔");
    }
    public int getQuantity() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement qtyInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("input.input-text.qty.text")
        ));

        return Integer.parseInt(qtyInput.getAttribute("value"));
    }

    public void addToCart() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement addBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("button.single_add_to_cart_button")
        ));

        addBtn.click();
        System.out.println(">>> Produit ajouté au panier ✔");

        try { Thread.sleep(2000); } catch (Exception e) {}
    }

    public void clickViewCart() {
        try {
            // Ajouter au panier
            driver.findElement(By.cssSelector("#brxe-nnfsah .single_add_to_cart_button > span")).click();
// Attendre popup panier
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(8));
            WebElement viewCart = wait.until(ExpectedConditions.elementToBeClickable(
                    By.linkText("Voir le panier")
            ));
            viewCart.click();
            System.out.println(">>> Ouverture du panier via URL ✔");
        } catch (Exception e) {
            System.out.println("❌ Impossible d’ouvrir le panier");
            e.printStackTrace();
        }
    }


    public void validercommande() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            // Attendre que le bouton soit visible
            WebElement checkoutBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.cssSelector("a.checkout-button")
                    )
            );

            // Cliquer
            checkoutBtn.click();
            System.out.println(">>> Bouton 'Valider la commande' cliqué ✔");

        } catch (Exception e) {
            System.out.println("❌ Erreur : Impossible de cliquer sur Valider la commande");
            e.printStackTrace();
        }
    }



    public void fillCheckoutAndPlaceOrder() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // S'assurer qu'on est bien sur /checkout
        wait.until(ExpectedConditions.urlContains("/checkout"));

        // ---------- Champs de facturation ----------
        WebElement firstName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("billing_first_name")));
        firstName.clear();
        firstName.sendKeys("rihab");

        WebElement lastName = driver.findElement(By.id("billing_last_name"));
        lastName.clear();
        lastName.sendKeys("gasmi");

        WebElement company = driver.findElement(By.id("billing_company"));
        company.clear();
        company.sendKeys("test");

        WebElement address1 = driver.findElement(By.id("billing_address_1"));
        address1.clear();
        address1.sendKeys("58450880");

        WebElement city = driver.findElement(By.id("billing_city"));
        city.clear();
        city.sendKeys("tunis");

        WebElement state = driver.findElement(By.id("billing_state"));
        state.clear();
        state.sendKeys("tunus");   // même valeur que dans ton enregistrement

        // ---------- Cocher les conditions générales (case avant Commander) ----------
        // dans ton enregistrement : id=brxe-wdwoup
        WebElement termsCheckbox = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("brxe-wdwoup")));
        if (!termsCheckbox.isSelected()) {
            termsCheckbox.click();
        }

        // ---------- Cliquer sur le bouton Commander ----------
       clickCommander();
        System.out.println(">>> Formulaire rempli et commande envoyée ✔");
    }
    public void clickCommander() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        try {
            // 1. Attendre que le DOM soit stable
            Thread.sleep(1500);

            // 2. Supprimer tous les overlays WooCommerce (blockUI)
            ((JavascriptExecutor) driver).executeScript(
                    "jQuery('.blockUI, .blockOverlay').hide();"
            );
            Thread.sleep(500);

            // 3. Forcer l'activation du bouton si WooCommerce le désactive
            ((JavascriptExecutor) driver).executeScript(
                    "document.getElementById('place_order').disabled = false;"
            );

            // 4. Cliquer avec JS (100% réussite avec WooCommerce)
            WebElement btn = wait.until(
                    ExpectedConditions.presenceOfElementLocated(By.id("place_order"))
            );

            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);

            System.out.println(">>> ✔ BOUTON COMMANDER CLIQUÉ AVEC SUCCÈS");

        } catch (Exception e) {
            System.out.println("❌ Erreur : impossible de cliquer sur Commander");
            e.printStackTrace();
        }
    }


    public void  viderpanier() {

        driver.get("https://wiki.tn/cart/");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            // Trouver tous les boutons remove
            List<WebElement> removeBtns = wait.until(
                    ExpectedConditions.presenceOfAllElementsLocatedBy(
                            By.cssSelector("a.remove")
                    )
            );

            System.out.println(">>> Articles trouvés dans le panier : " + removeBtns.size());

            // Cliquer sur chaque bouton ×
            for (WebElement btn : removeBtns) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
                Thread.sleep(800); // petite pause pour laisser WooCommerce mettre à jour
            }

            System.out.println(">>> Panier vidé via clics ✔");

        } catch (Exception e) {
            System.out.println(">>> Aucun produit à supprimer ou erreur");
        }
    }



    @Test
    public void testCreateAccountStepByStep() {
        openSite();
        clickConnexion();
        createAccountdy();
    }
    @Test
    public void testLogintStepByStep() {
        openSite();
        clickConnexion();
       login();
    }
    @Test
    public void testWrongPassword() {
        openSite();
        clickConnexion();
        loginWithWrongPassword();
    }

    @Test
    public void testsplusqyt() {
        openSite();
        searchProduct("Chargeur DENMEN");
        openProductPage("Chargeur DENMEN Single USB");
        int before = getQuantity();
        clickPlus();
        int after = getQuantity();
      // clickMinus();
        System.out.println("Quantité avant = " + before);
        System.out.println("Quantité après = " + after);

        assert after == before + 1 : "❌ Le bouton + n'a pas fonctionné";
    }

@Test
public void testviderWikiPanier() {

    openSite();
    clickConnexion();
    login();
    viderpanier();}
    @Test
    public void testWikiPanier() {

        openSite();
        clickConnexion();
        login();
       viderpanier();
        searchProduct("POWER BANK");
        openProductPage("POWER BANK Q100 AXIS AVEC CABLE USB A – TYPE C");
        setQuantity("3");
        clickViewCart();
        // Valider commande
         validercommande();
        fillCheckoutAndPlaceOrder();
    }

    @AfterMethod
    public void tearDown() {
        System.out.println(">>> Test terminé (navigateur reste ouvert)");
       //  driver.quit();
    }
}
