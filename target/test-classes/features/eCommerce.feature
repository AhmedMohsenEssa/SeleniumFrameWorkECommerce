Feature: End to end Ecommerce validation
Scenario Outline: Ecommerce products delivery
Given I login to the application "<username>","<password>"
When I add items to Cart and checkout
When Validate the total price limit
Then select the country submit and verify Thankyou


Examples:
| username           | password |
| rahulshettyacademy | learning | 