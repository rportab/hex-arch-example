import unittest
from unittest.mock import Mock

from app.ports import ForGettingTaxRates
from app.use_cases import tax_on


class MyTestCase(unittest.TestCase):
    def test_app(self):
        tax_rate_adapter_mock = Mock(spec=ForGettingTaxRates)
        tax_rate = .15
        amount = 100
        tax_rate_adapter_mock.tax_rate.return_value = tax_rate

        result = tax_on(amount, tax_rate_adapter_mock)

        self.assertEqual(amount * tax_rate, result)


if __name__ == '__main__':
    unittest.main()
