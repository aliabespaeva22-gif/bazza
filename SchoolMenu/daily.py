WEEK = {
    "monday": ["Sorpa", "Kompot"],
    "tuesday": ["Palau", "Kompot"],
}


def daily_menu(menu, day):
    names = WEEK.get(day.lower(), [])
    return [dish for dish in menu if dish["name"] in names]
