@authentification
Feature: je souhaite vérifier la page de connexion
En tant que utilisateur je souhaite vérifier la page de connexion

  @authentification-valid
  Scenario: je souhaite vérifier la page de connexion
    Given je me connecte sur l application nopecommerce
    When je saisis l mail "admin@yourstore.com"
    And je saisis le password "admin"
    And je clique sur le bouton login
    Then je me redirige vers la page home
    
    
    
    
    
 
   

  