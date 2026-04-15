from data.repo import tax_rate


def tax_on(amount: float) -> float:
    return amount * tax_rate(amount)