from abc import abstractmethod, ABC


class ForGettingTaxRates(ABC):
    @abstractmethod
    def tax_rate(self, amount: float) -> float:
        pass