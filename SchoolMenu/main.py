from daily import daily_menu
from filters import filter_by_category
from menu import MENU, add_dish


def show(title, dishes):
    print(title)
    for dish in dishes:
        print(" ", dish["name"], dish["ingredients"], dish["price"], "tg")


show("Category: soup", filter_by_category(MENU, "soup"))
show("Day: monday", daily_menu(MENU, "monday"))
show("Day: tuesday", daily_menu(MENU, "tuesday"))

try:
    add_dish(MENU, "Test", [], -100, "Main")
except ValueError as error:
    print("Error:", error)
