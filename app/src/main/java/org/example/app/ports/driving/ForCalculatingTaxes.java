package org.example.app.ports.driving;

import java.math.BigDecimal;

public interface ForCalculatingTaxes {
    BigDecimal taxOn(BigDecimal amount);
}
