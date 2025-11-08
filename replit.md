# Shopping Cart System

## Overview
A command-line Java Shopping Cart System that provides complete e-commerce cart functionality with an interactive menu interface. Built with clean object-oriented design principles.

## Project Structure
```
src/
├── Product.java          # Product model with details (ID, name, price, description)
├── CartItem.java         # Cart entry model (product + quantity + subtotal)
├── ShoppingCart.java     # Shopping cart operations and business logic
└── ShoppingCartSystem.java # Main class with interactive menu
```

## Features
1. **Show Product List** - Display all available products with ID, name, price, and description
2. **Add Item to Cart** - Add products with specified quantity (updates if already exists)
3. **Remove Item from Cart** - Remove products from cart by Product ID
4. **View Cart** - Display current cart contents with itemized details
5. **Update Cart Item Quantity** - Modify quantity of existing cart items
6. **Calculate Total Bill** - Show detailed bill summary with subtotals and grand total
7. **Clear Cart** - Remove all items from the cart

## Technical Details
- **Language**: Java (JDK 11+)
- **Architecture**: Object-Oriented Programming with separate concerns
- **Data Structures**: ArrayList for dynamic collections
- **Input Handling**: Scanner with validation
- **Error Handling**: Comprehensive validation and user-friendly error messages

## Classes
- **Product**: Immutable product representation
- **CartItem**: Cart entry with product reference and quantity management
- **ShoppingCart**: Core cart operations (add, remove, update, view, clear, calculate)
- **ShoppingCartSystem**: Main application with menu-driven interface

## Recent Changes
- Initial project setup (Nov 8, 2025)
- Implemented all 7 core features
- Added 10 sample products to catalog
- Created interactive console menu system
