from app.ports import ForGettingTaxRates


def tax_on(amount: float, tax_rate_repository: ForGettingTaxRates) -> float:
    return amount * tax_rate_repository.tax_rate(amount)