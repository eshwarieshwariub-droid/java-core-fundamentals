package com.eshwari.banking.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record Transaction (
    LocalDateTime timestamp,
    String type,
    BigDecimal amount,
    BigDecimal postBalance
){}
