package com.teamsa.piggybank.cash.dto;

import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.springframework.jmx.export.naming.IdentityNamingStrategy;

/* JADX INFO: compiled from: CashExchangeDto.kt */
/* JADX INFO: loaded from: piggybank-0.0.1-SNAPSHOT.jar:BOOT-INF/classes/com/teamsa/piggybank/cash/dto/CashExchangeDto.class */
@Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/teamsa/piggybank/cash/dto/CashExchangeDto;", "", "srcCurrency", "", "dstCurrency", "amount", "Ljava/math/BigDecimal;", "(Ljava/lang/String;Ljava/lang/String;Ljava/math/BigDecimal;)V", "getAmount", "()Ljava/math/BigDecimal;", "getDstCurrency", "()Ljava/lang/String;", "getSrcCurrency", "component1", "component2", "component3", "copy", "equals", "", "other", IdentityNamingStrategy.HASH_CODE_KEY, "", "toString", "piggybank"})
public final /* data */ class CashExchangeDto {

    @NotNull
    private final String srcCurrency;

    @NotNull
    private final String dstCurrency;

    @NotNull
    private final BigDecimal amount;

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
        return this.amount;
    }

    @NotNull
    public final CashExchangeDto copy(@NotNull String srcCurrency, @NotNull String dstCurrency, @NotNull BigDecimal amount) {
        Intrinsics.checkNotNullParameter(srcCurrency, "srcCurrency");
        Intrinsics.checkNotNullParameter(dstCurrency, "dstCurrency");
        Intrinsics.checkNotNullParameter(amount, "amount");
        return new CashExchangeDto(srcCurrency, dstCurrency, amount);
    }

    public static /* synthetic */ CashExchangeDto copy$default(CashExchangeDto cashExchangeDto, String str, String str2, BigDecimal bigDecimal, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cashExchangeDto.srcCurrency;
        }
        if ((i & 2) != 0) {
            str2 = cashExchangeDto.dstCurrency;
        }
        if ((i & 4) != 0) {
            bigDecimal = cashExchangeDto.amount;
        }
        return cashExchangeDto.copy(str, str2, bigDecimal);
    }

    @NotNull
    public String toString() {
        return "CashExchangeDto(srcCurrency=" + this.srcCurrency + ", dstCurrency=" + this.dstCurrency + ", amount=" + this.amount + ")";
    }

    public int hashCode() {
        int result = this.srcCurrency.hashCode();
        return (((result * 31) + this.dstCurrency.hashCode()) * 31) + this.amount.hashCode();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CashExchangeDto)) {
            return false;
        }
        CashExchangeDto cashExchangeDto = (CashExchangeDto) other;
        return Intrinsics.areEqual(this.srcCurrency, cashExchangeDto.srcCurrency) && Intrinsics.areEqual(this.dstCurrency, cashExchangeDto.dstCurrency) && Intrinsics.areEqual(this.amount, cashExchangeDto.amount);
    }

    public CashExchangeDto(@NotNull String srcCurrency, @NotNull String dstCurrency, @NotNull BigDecimal amount) {
        Intrinsics.checkNotNullParameter(srcCurrency, "srcCurrency");
        Intrinsics.checkNotNullParameter(dstCurrency, "dstCurrency");
        Intrinsics.checkNotNullParameter(amount, "amount");
        this.srcCurrency = srcCurrency;
        this.dstCurrency = dstCurrency;
        this.amount = amount;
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
    public final BigDecimal getAmount() {
        return this.amount;
    }
}