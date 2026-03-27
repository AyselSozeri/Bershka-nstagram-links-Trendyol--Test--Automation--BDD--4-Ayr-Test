Feature: Trendyol Login Testi

  Scenario: Kullanıcı geçerli bilgilerle giriş yapar
    Given Trendyol anasayfasına gidilir
    And "trendyoLogin@TümünüKabulEt" tiklanir
    And "trendyoLogin@loginHeaderButton" tiklanir
    And "trendyoLogin@emailInput" alanına "ayselsozeri3@gmail.com" yazılır
    And "trendyoLogin@passwordInput" alanına "Onestayyls123." yazılır
    And "trendyoLogin@loginSubmitButton" tiklanir
    And "trendyoLogin@searchBoxDiv" tiklanir
    And "trendyoLogin@searchBox" alanına "Penti Çanta" yazılır
    And "trendyoLogin@ÇantaÜrünKartı" tiklanir
    And "trendyoLogin@canta_pictures" tiklanir
    And yeni açılan sekmeye geçilir
    And "trendyoLogin@PopupAnladim" tiklanir
    And "trendyoLogin@SepeteEkle" tiklanir
    And sepete gidilir
    And "trendyoLogin@Sepetegit" tiklanir
    And cantanın sepette oldugunu dogrula
    And "trendyoLogin@DeleteButton" tiklanir
    And Sepetin bos oldugunu dogrula
    And "trendyoLogin@SepetBosMesaji" elementi artık görünmemelidir




    #And sepetteki ürün silinir ve silindiği doğrulanır


















