import tkinter as tk
from tkinter import messagebox, ttk

from daily import daily_menu
from filters import filter_by_category
from menu import MENU, add_dish

CATEGORIES = {"Барлығы": None, "Сорпа": "soup", "Негізгі тағам": "main", "Сусын": "drink"}
DAYS = {"Барлық күн": None, "Дүйсенбі": "monday", "Сейсенбі": "tuesday"}
NEW_CATEGORIES = list(CATEGORIES)[1:]


def refresh(event=None):
    dishes = MENU
    day = DAYS[day_box.get()]
    category = CATEGORIES[category_box.get()]
    if day:
        dishes = daily_menu(dishes, day)
    if category:
        dishes = filter_by_category(dishes, category)

    table.delete(*table.get_children())
    for dish in dishes:
        row = (dish["name"], ", ".join(dish["ingredients"]), dish["price"])
        table.insert("", "end", values=row)


def add():
    name = name_entry.get().strip()
    ingredients = [item.strip() for item in ingredients_entry.get().split(",") if item.strip()]
    if not name or not ingredients:
        messagebox.showerror("Қате", "Атауы мен құрамын енгізіңіз")
        return
    try:
        price = int(price_entry.get())
    except ValueError:
        messagebox.showerror("Қате", "Баға бүтін сан болуы керек")
        return
    try:
        add_dish(MENU, name, ingredients, price, CATEGORIES[new_category_box.get()])
    except ValueError:
        messagebox.showerror("Қате", "Баға теріс болмауы керек")
        return

    for entry in (name_entry, ingredients_entry, price_entry):
        entry.delete(0, "end")
    refresh()


root = tk.Tk()
root.title("Мектеп асханасының мәзірі")

filters_frame = tk.LabelFrame(root, text="Сүзгі", padx=10, pady=8)
filters_frame.pack(fill="x", padx=10, pady=8)

tk.Label(filters_frame, text="Күн:").pack(side="left")
day_box = ttk.Combobox(filters_frame, values=list(DAYS), state="readonly", width=14)
day_box.current(0)
day_box.pack(side="left", padx=(5, 20))

tk.Label(filters_frame, text="Санат:").pack(side="left")
category_box = ttk.Combobox(filters_frame, values=list(CATEGORIES), state="readonly", width=16)
category_box.current(0)
category_box.pack(side="left", padx=5)

day_box.bind("<<ComboboxSelected>>", refresh)
category_box.bind("<<ComboboxSelected>>", refresh)

table = ttk.Treeview(root, columns=("name", "ingredients", "price"), show="headings", height=8)
for column, title, width in (("name", "Тағам", 140), ("ingredients", "Құрамы", 280), ("price", "Бағасы, тг", 90)):
    table.heading(column, text=title)
    table.column(column, width=width)
table.pack(fill="both", expand=True, padx=10)

form = tk.LabelFrame(root, text="Жаңа тағам қосу", padx=10, pady=8)
form.pack(fill="x", padx=10, pady=8)

entries = []
for row, title in enumerate(("Атауы:", "Құрамы (үтір арқылы):", "Бағасы:")):
    tk.Label(form, text=title).grid(row=row, column=0, sticky="w")
    entry = tk.Entry(form, width=35)
    entry.grid(row=row, column=1, sticky="w", padx=5, pady=2)
    entries.append(entry)
name_entry, ingredients_entry, price_entry = entries

tk.Label(form, text="Санат:").grid(row=3, column=0, sticky="w")
new_category_box = ttk.Combobox(form, values=NEW_CATEGORIES, state="readonly", width=16)
new_category_box.current(0)
new_category_box.grid(row=3, column=1, sticky="w", padx=5, pady=2)

tk.Button(form, text="Қосу", command=add, width=12).grid(row=4, column=1, sticky="w", padx=5, pady=4)

refresh()
root.mainloop()
