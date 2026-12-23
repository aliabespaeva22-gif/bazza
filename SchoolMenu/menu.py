def add_dish(menu, name, ingredients, price, category):
    if price < 0:
        raise ValueError("Price cannot be negative")
    menu.append({"name": name, "ingredients": ingredients, "price": price, "category": category.lower()})


MENU = []
add_dish(MENU, "Sorpa", ["meat", "potato"], 450, "Soup")
add_dish(MENU, "Palau", ["rice", "meat", "carrot"], 700, "Main")
add_dish(MENU, "Kompot", ["apple", "water"], 150, "Drink")
