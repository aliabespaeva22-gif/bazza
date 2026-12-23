def filter_by_category(menu, category):
    return [dish for dish in menu if dish["category"] == category.lower()]
