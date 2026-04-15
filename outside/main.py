from app.use_cases import tax_on
from outside.driven_adapters import FixedTaxRateRepository

tax_rate_repo = FixedTaxRateRepository()
print(tax_on(100, tax_rate_repo))