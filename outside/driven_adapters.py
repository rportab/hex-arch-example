from app.ports import ForGettingTaxRates


class FixedTaxRateRepository(ForGettingTaxRates):
    def tax_rate(self, amount: float) -> float:
        return .15