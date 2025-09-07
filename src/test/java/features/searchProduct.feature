Feature: Search and place order for product
  

  @tag1
  Scenario: Search Experience for product search in both home and Offers page
  
  Given User is on Greenkart Landing page
  When user searched with Shortname "Tom" and extracted actual name of product
  Then user searched for same shortname "Tom" in offers page to check if product exist
  
  
