
Feature: Shopping cart

  Background:
    Given the shopping cart is empty

  @smoke @regression
  Scenario: Add one item
    When I add 1 "Pen" to the cart
    Then the cart should contain 1 "Pen"

  @regression
  Scenario: Add the same item twice
    When I add 1 "Pen" to the cart
    And I add 1 "Pen" to the cart
    Then the cart should contain 2 "Pen"

  @regression
  Scenario: Remove an item
    When I add 1 "Notebook" to the cart
    And I remove "Notebook" from the cart
    Then the cart should contain 0 "Notebook"

  @smoke
  Scenario: Empty cart total is zero
    Then the cart total should be 0

  @regression
  Scenario: Calculate mixed product subtotal
    When I add 1 "Pen" to the cart
    And I add 1 "Notebook" to the cart
    Then the cart subtotal should be 7

  @regression
  Scenario: Charge shipping below fifty dollars
    When I add 1 "Backpack" to the cart
    Then the shipping cost should be 5

  @regression
  Scenario: Free shipping at fifty dollars
    When I add 1 "Backpack" to the cart
    And I add 5 "Pen" to the cart
    Then the shipping cost should be 0

  @negative
  Scenario: Reject zero quantity
    When I try to add 0 "Pen" to the cart
    Then the error message should be "Quantity must be at least 1"

  @negative
  Scenario: Reject quantity above ten
    When I try to add 11 "Pen" to the cart
    Then the error message should be "Maximum quantity is 10"

  @negative
  Scenario: Reject removing an absent item
    When I try to remove "Pen" from the cart
    Then the error message should be "Item not found"

  @smoke
  Scenario: Use custom product parameter type
    When I add 2 Pen to cart
    Then cart contains 2 Pen

  @regression
  Scenario Outline: Apply discount coupons and calculate shipping
    And I add these products:
      | Product    | Quantity    |
      | <product1> | <quantity1> |
      | <product2> | <quantity2> |
      | <product3> | <quantity3> |
    When I apply coupon "<coupon>"
    Then the discounted subtotal should be <discounted>
    And the shipping cost should be <shipping>
    And the coupon error should be "<error>"

    Examples:
      | product1   | quantity1 | product2   | quantity2 | product3 | quantity3 | coupon  | discounted | shipping | error                                      |
      | Backpack   | 1         | Pen        | 5         | Pen      | 0         | SAVE10  | 45         | 5        | NONE                                       |
      | Backpack   | 1         | Notebook   | 9         | Pen      | 7         | SAVE20  | 99         | 0        | SAVE20 requires subtotal of at least $100 |
      | Backpack   | 1         | Headphones | 1         | Pen      | 0         | SAVE20  | 80         | 0        | NONE                                       |
      | Headphones | 1         | Pen        | 0         | Notebook | 0         | BADCODE | 60         | 0        | Invalid code                               |
      | Backpack   | 1         | Pen        | 5         | Notebook | 0         | NONE    | 50         | 0        | NONE                                       |
      | Headphones | 1         | Pen        | 0         | Notebook | 0         | SAVE10  | 54         | 0        | NONE                                       |
