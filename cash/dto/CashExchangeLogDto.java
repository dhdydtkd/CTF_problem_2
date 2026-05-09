package com.teamsa.piggybank.cash.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.springframework.jmx.export.naming.IdentityNamingStrategy;

/* JADX INFO: compiled from: CashExchangeLogDto.kt */
/* JADX INFO: loaded from: piggybank-0.0.1-SNAPSHOT.jar:BOOT-INF/classes/com/teamsa/piggybank/cash/dto/CashExchangeLogDto.class */
@Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u000bHÆ\u0003JO\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010¨\u0006%"}, d2 = {"Lcom/teamsa/piggybank/cash/dto/CashExchangeLogDto;", "", "srcCurrency", "", "dstCurrency", "srcPrice", "Ljava/math/BigDecimal;", "dstPrice", "amount", "subjectId", "exchangeDate", "Ljava/time/LocalDateTime;", "(Ljava/lang/String;Ljava/lang/String;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/lang/String;Ljava/time/LocalDateTime;)V", "getAmount", "()Ljava/math/BigDecimal;", "getDstCurrency", "()Ljava/lang/String;", "getDstPrice", "getExchangeDate", "()Ljava/time/LocalDateTime;", "getSrcCurrency", "getSrcPrice", "getSubjectId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", IdentityNamingStrategy.HASH_CODE_KEY, "", "toString", "piggybank"})
public final /* data */ class CashExchangeLogDto {

    @NotNull
    private final String srcCurrency;

    @NotNull
    private final String dstCurrency;

    @NotNull
    private final BigDecimal srcPrice;

    @NotNull
    private final BigDecimal dstPrice;

    @NotNull
    private final BigDecimal amount;

    @NotNull
    private final String subjectId;

    @NotNull
    private final LocalDateTime exchangeDate;

    @NotNull
    public final String component1() {
        return this.srcCurrency;
    }

    @NotNull
    public final String component2() {
        return this.dstCurrency;
    }

    @NotNull
    public final BigDecimal component3() {
        return this.srcPrice;
    }

    @NotNull
    public final BigDecimal component4() {
        return this.dstPrice;
    }

    @NotNull
    public final BigDecimal component5() {
        return this.amount;
    }

    @NotNull
    public final String component6() {
        return this.subjectId;
    }

    @NotNull
    public final LocalDateTime component7() {
        return this.exchangeDate;
    }

    @NotNull
    public final CashExchangeLogDto copy(@NotNull String srcCurrency, @NotNull String dstCurrency, @NotNull BigDecimal srcPrice, @NotNull BigDecimal dstPrice, @NotNull BigDecimal amount, @NotNull String subjectId, @NotNull LocalDateTime exchangeDate) {
        Intrinsics.checkNotNullParameter(srcCurrency, "srcCurrency");
        Intrinsics.checkNotNullParameter(dstCurrency, "dstCurrency");
        Intrinsics.checkNotNullParameter(srcPrice, "srcPrice");
        Intrinsics.checkNotNullParameter(dstPrice, "dstPrice");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(subjectId, "subjectId");
        Intrinsics.checkNotNullParameter(exchangeDate, "exchangeDate");
        return new CashExchangeLogDto(srcCurrency, dstCurrency, srcPrice, dstPrice, amount, subjectId, exchangeDate);
    }

    public static /* synthetic */ CashExchangeLogDto copy$default(CashExchangeLogDto cashExchangeLogDto, String str, String str2, BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3, String str3, LocalDateTime localDateTime, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cashExchangeLogDto.srcCurrency;
        }
        if ((i & 2) != 0) {
            str2 = cashExchangeLogDto.dstCurrency;
        }
        if ((i & 4) != 0) {
            bigDecimal = cashExchangeLogDto.srcPrice;
        }
        if ((i & 8) != 0) {
            bigDecimal2 = cashExchangeLogDto.dstPrice;
        }
        if ((i & 16) != 0) {
            bigDecimal3 = cashExchangeLogDto.amount;
        }
        if ((i & 32) != 0) {
            str3 = cashExchangeLogDto.subjectId;
        }
        if ((i & 64) != 0) {
            localDateTime = cashExchangeLogDto.exchangeDate;
        }
        return cashExchangeLogDto.copy(str, str2, bigDecimal, bigDecimal2, bigDecimal3, str3, localDateTime);
    }

    @NotNull
    public String toString() {
        return "CashExchangeLogDto(srcCurrency=" + this.srcCurrency + ", dstCurrency=" + this.dstCurrency + ", srcPrice=" + this.srcPrice + ", dstPrice=" + this.dstPrice + ", amount=" + this.amount + ", subjectId=" + this.subjectId + ", exchangeDate=" + this.exchangeDate + ")";
    }

    public int hashCode() {
        int result = this.srcCurrency.hashCode();
        return (((((((((((result * 31) + this.dstCurrency.hashCode()) * 31) + this.srcPrice.hashCode()) * 31) + this.dstPrice.hashCode()) * 31) + this.amount.hashCode()) * 31) + this.subjectId.hashCode()) * 31) + this.exchangeDate.hashCode();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CashExchangeLogDto)) {
            return false;
        }
        CashExchangeLogDto cashExchangeLogDto = (CashExchangeLogDto) other;
        return Intrinsics.areEqual(this.srcCurrency, cashExchangeLogDto.srcCurrency) && Intrinsics.areEqual(this.dstCurrency, cashExchangeLogDto.dstCurrency) && Intrinsics.areEqual(this.srcPrice, cashExchangeLogDto.srcPrice) && Intrinsics.areEqual(this.dstPrice, cashExchangeLogDto.dstPrice) && Intrinsics.areEqual(this.amount, cashExchangeLogDto.amount) && Intrinsics.areEqual(this.subjectId, cashExchangeLogDto.subjectId) && Intrinsics.areEqual(this.exchangeDate, cashExchangeLogDto.exchangeDate);
    }

    public CashExchangeLogDto(@NotNull String srcCurrency, @NotNull String dstCurrency, @NotNull BigDecimal srcPrice, @NotNull BigDecimal dstPrice, @NotNull BigDecimal amount, @NotNull String subjectId, @NotNull LocalDateTime exchangeDate) {
        Intrinsics.checkNotNullParameter(srcCurrency, "srcCurrency");
        Intrinsics.checkNotNullParameter(dstCurrency, "dstCurrency");
        Intrinsics.checkNotNullParameter(srcPrice, "srcPrice");
        Intrinsics.checkNotNullParameter(dstPrice, "dstPrice");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(subjectId, "subjectId");
        Intrinsics.checkNotNullParameter(exchangeDate, "exchangeDate");
        this.srcCurrency = srcCurrency;
        this.dstCurrency = dstCurrency;
        this.srcPrice = srcPrice;
        this.dstPrice = dstPrice;
        this.amount = amount;
        this.subjectId = subjectId;
        this.exchangeDate = exchangeDate;
    }

    @NotNull
    public final String getSrcCurrency() {
        return this.srcCurrency;
    }

    @NotNull
    public final String getDstCurrency() {
        return this.dstCurrency;
    }

    @NotNull
    public final BigDecimal getSrcPrice() {
        return this.srcPrice;
    }

    @NotNull
    public final BigDecimal getDstPrice() {
        return this.dstPrice;
    }

    @NotNull
    public final BigDecimal getAmount() {
        return this.amount;
    }

    @NotNull
    public final String getSubjectId() {
        return this.subjectId;
    }

    @NotNull
    public final LocalDateTime getExchangeDate() {
        return this.exchangeDate;
    }
}