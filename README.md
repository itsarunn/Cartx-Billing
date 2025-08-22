# CartX Billing

**CartX Billing** is a simple Java console-based billing software for shopping cart management. It allows users to add items, remove items, preview bills, and process payments in a simple and intuitive way.

---

## Features

- Add items with **name, quantity, and price**
- Remove items from the cart
- Preview bill with **itemized details and total amount**
- Supports multiple payment modes: **Cash, Debit/Credit Card, UPI**
- Console-based, easy-to-use interface

---

## How to Run

1. Clone or download this repository.
2. Open terminal/command prompt in the project folder.
3. Compile the Java file:

## Sample output:
-------------------------------------------------
       Welcome to CARTX Billing Software       
1 for Adding items
2 for Remove items
3 for Bill preview 
4 for Payment
5 for Exit
-------------------------------------------------
Click any option that you want to perform:

## Adding multiple items to cart:
Adding Apple, Mango, Grapes, Onion, Tomato, Carrot

  1
  Enter the item:
  apple
  Enter the quantity:
  2
  Enter the price:
  205

  1
  Enter the item:
  mango
  Enter the quantity:
  1
  Enter the price:
  199

  1
  Enter the item:
  grapes
  Enter the quantity:
  1
  Enter the price:
  195

  1
  Enter the item:
  onion
  Enter the quantity:
  3
  Enter the price:
  50

  1
  Enter the item:
  tomato
  Enter the quantity:
  2
  Enter the price:
  35

  1
  Enter the item:
  carrot
  Enter the quantity:
  1
  Enter the price:
  30

## Removing an Item
 2
 Enter the item to remove:
 grapes
 ✅ grapes removed from cart.

## Remove an item not in the cart (beans):
 2
 Enter the item to remove:
 beans
 ❌ Item not available in cart.

## Bill Preview (After Removing Grapes):
 3(enter option in console)
            Billing Preview            
---------------------------------------
Item            Price      Quantity
---------------------------------------
apple           205.0      2    
mango           199.0      1    
onion           50.0       3    
tomato          35.0       2    
carrot          30.0       1    
---------------------------------------
The total purchase amount is: ₹.859.0
---------------------------------------

## Payment
 4(enter option in console)
 Available payment Mode: Cash, Debit/Credit card, UPI
 Enter the Payment Mode: cash
 Cash Received

## Exit:
 5(enter option in console)
 Thanks for shopping :)
 Visit Again!!


