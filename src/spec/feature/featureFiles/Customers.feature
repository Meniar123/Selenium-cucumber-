@customers
Feature: Gestion du Customers
 En tant qu utilisateur je souhaite chercher un Customer
 
 Background: 
  Given Je me connecte sur l application nopecommerce
  When Je saisis l mail "admin@yourstore.com"
  And Je saisis le password "admin"
  And Je clique sur le bouton login

  @chercher_customers
  Scenario: je souhaite chercher un Customers
   
    When Je clique la liste Customers 
    And Je clique sur le bouton customers 
    And Je saisis l email "minyar.lamine2@gmail.com"
    And Je saisis FirstName "Meniar"
    And Je saisis LastName "Lamine"
    And Je selectionne date birthday Month
    And Je selectionne date birthday Day
    And Je selectionne date Debut enregistrement 
    And Je selectionne date Fin enregistrement
    And Je selectionne les options "Administrators" et "Guests" dans Custompers roles 
    Then le customer affiche dans les resultats 
  