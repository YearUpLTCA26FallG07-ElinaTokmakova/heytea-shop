# heytea shop
This is a console-based application inspired by existing tea shop heytea.
You can order custom and pre-defined items, check out, and save receipt.
Made as a capstone project during Learn To Code Academy.

# What you can do in this app
- Order signature teas (4 options), where you only pick the size, sugar and ice
- Order a custom tea: you can pick size, base tea, milk, cloud foam, any regular topping (up to 3), sugar and ice
- Order bottled drinks and ice cream
- View your cart
- Check out
- Save a receipt in the `receipts` folder
- Cancel the order

# How custom pricing works
- Price is based on tea size
- Milk and foam (premium topping) cost extra, based on tea size
- Extra milk and extra foam cost extra as well, based on tea size
- Regular toppings are free
- Any other customizations are free
- For signature teas - price changes only based on size, you cannot customize toppings, but you can customize ice and sugar amount

# How to run it
You need Java 17 or newer.
1. Open the project in IntelliJ.
2. Run `HeyTeaApplication`.

## Example receipt
 
```
                heytea
    106 Lafayette St, New York, NY 10013
            (917) 388-2011
----------------------------------------------
Receipt #: 20261203-234935
2026-12-03  23:49:35
----------------------------------------------
Coconut Mango Boom
  Medium                                 $4.75
  Coconut Milk                           $1.25
  Sago Pearls
  Mango Puree
  Coconut Milk Jelly
  Regular Sugar (Recommended)
  Less Ice
Custom Tea
  Large                                  $5.50
  Coconut Milk                           $1.50
  Original Cloud Foam                    $3.00
  Extra foam                             $1.00
  Brown Sugar Boba
  Crystal Boba
  Regular Sugar (Recommended)
  Regular Ice
Water                                    $2.00
----------------------------------------------
TOTAL                                   $19.00
CASH PAID                               $19.00
----------------------------------------------
 
            Thank you for visiting!
```
# Project structure
- `HeyTeaApplication` starts the app
- package `user_interface` stores `UserInterface`(all the screens) and `Console`(input prompts for different variable types).
- package `models` has `Order`(holds all selected items) and `Receipt` (prints them as a file)
- `models/menu_items/` has the things you can order: `Tea`, `SignatureTea`, `BottledDrink`, `IceCream`
- `models/tea_options/` has the enums for signature tea options, sizes, bases, milks, toppings, sugar and ice

The class diagrams are in the repo: `uml-diagram-start.png` is my first plan and `uml-diagram-final.png` is the finished version.
`pricing-document.pdf` has all the pricing logic.

# Limitations
- You can't remove items from the cart.
- No payment options.

# Author
Elina Tokmakova
