package com.teamsa.piggybank.cash.dto;

import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.springframework.jmx.export.naming.IdentityNamingStrategy;

/* JADX INFO: compiled from: CashInfoDto.kt */
/* JADX INFO: loaded from: piggybank-0.0.1-SNAPSHOT.jar:BOOT-INF/classes/com/teamsa/piggybank/cash/dto/CashInfoDto.class */
@Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/teamsa/piggybank/cash/dto/CashInfoDto;", "", "accNumber", "", "balance", "Ljava/math/BigDecimal;", "(Ljava/lang/String;Ljava/math/BigDecimal;)V", "getAccNumber", "()Ljava/lang/String;", "getBalance", "()Ljava/math/BigDecimal;", "component1", "component2", "copy", "equals", "", "other", IdentityNamingStrategy.HASH_CODE_KEY, "", "toString", "piggybank"})
public final /* data */ class CashInfoDto {

    @NotNull
    private final String accNumber;

    @NotNull
    private final BigDecimal balance;

    @NotNull
    public final String component1() {
        return this.accNumber;
    }

    @NotNull
    public final BigDecimal component2() {
        return this.balance;
    }

    @NotNull
    public final CashInfoDto copy(@NotNull String accNumber, @NotNull BigDecimal balance) {
        Intrinsics.checkNotNullParameter(accNumber, "accNumber");
        Intrinsics.checkNotNullParameter(balance, "balance");
        return new CashInfoDto(accNumber, balance);
    }

    public static /* synthetic */ CashInfoDto copy$default(CashInfoDto cashInfoDto, String str, BigDecimal bigDecimal, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cashInfoDto.accNumber;
        }
        if ((i & 2) != 0) {
            bigDecimal = cashInfoDto.balance;
        }
        return cashInfoDto.copy(str, bigDecimal);
    }

    @NotNull
    public String toString() {
        return "CashInfoDto(accNumber=" + this.accNumber + ", balance=" + this.balance + ")";
    }

    public int hashCode() {
        int result = this.accNumber.hashCode();
        return (result * 31) + this.balance.hashCode();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CashInfoDto)) {
            return false;
        }
        CashInfoDto cashInfoDto = (CashInfoDto) other;
        return Intrinsics.areEqual(this.accNumber, cashInfoDto.accNumber) && Intrinsics.areEqual(this.balance, cashInfoDto.balance);
    }

    public CashInfoDto(@NotNull String accNumber, @NotNull BigDecimal balance) {
        Intrinsics.checkNotNullParameter(accNumber, "accNumber");
        Intrinsics.checkNotNullParameter(balance, "balance");
        this.accNumber = accNumber;
        this.balance = balance;
    }

    @NotNull
    public final String getAccNumber() {
        return this.accNumber;
    }

    @NotNull
    public final BigDecimal getBalance() {
        return this.balance;
    }
}