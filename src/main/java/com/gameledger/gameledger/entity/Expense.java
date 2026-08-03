package com.gameledger.gameledger.entity;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
@Data
public class Expense {
    private long id;
    private long userId;
    private String gameName;
    private String platform;
    private String category;
    private BigDecimal amount;
    private LocalDate consumeDate;
    private LocalDateTime createTime;
    private String remark;
}
