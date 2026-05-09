package com.teamsa.piggybank.cash.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import java.math.BigDecimal;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.thymeleaf.engine.XMLDeclaration;

/* JADX INFO: compiled from: Cash.kt */
/* JADX INFO: loaded from: piggybank-0.0.1-SNAPSHOT.jar:BOOT-INF/classes/com/teamsa/piggybank/cash/domain/Krwcash.class */
@Table(name = "krw_cash")
@Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0017\u0018\u00002\u00020\u0001BA\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005¢\u0006\u0002\u0010\u000bR\u001e\u0010\t\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0006\u001a\u00020\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0016\u0010\n\u001a\u00020\u00058\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\rR\u001e\u0010\b\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\r\"\u0004\b\u0016\u0010\u000fR\u001e\u0010\u0004\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000fR\u001e\u0010\u0002\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/teamsa/piggybank/cash/domain/Krwcash;", "", XMLDeclaration.ATTRIBUTE_NAME_VERSION, "", "username", "", "balance", "Ljava/math/BigDecimal;", "realName", "accNumber", "id", "(JLjava/lang/String;Ljava/math/BigDecimal;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccNumber", "()Ljava/lang/String;", "setAccNumber", "(Ljava/lang/String;)V", "getBalance", "()Ljava/math/BigDecimal;", "setBalance", "(Ljava/math/BigDecimal;)V", "getId", "getRealName", "setRealName", "getUsername", "setUsername", "getVersion", "()J", "setVersion", "(J)V", "piggybank"})
@Entity
public class Krwcash {

    @Version
    private long version;

    @Column(name = "username", length = 42)
    @NotNull
    private String username;

    @Column(name = "balance")
    @NotNull
    private BigDecimal balance;

    @Column(name = "realName", nullable = false)
    @NotNull
    private String realName;

    @Column(name = "accNumber")
    @NotNull
    private String accNumber;

    @Id
    @Column(name = "id", nullable = false)
    @NotNull
    private final String id;

    public Krwcash() {
        this(0L, null, null, null, null, null, 63, null);
    }

    public Krwcash(long version, @NotNull String username, @NotNull BigDecimal balance, @NotNull String realName, @NotNull String accNumber, @NotNull String id) {
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(balance, "balance");
        Intrinsics.checkNotNullParameter(realName, "realName");
        Intrinsics.checkNotNullParameter(accNumber, "accNumber");
        Intrinsics.checkNotNullParameter(id, "id");
        this.version = version;
        this.username = username;
        this.balance = balance;
        this.realName = realName;
        this.accNumber = accNumber;
        this.id = id;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Krwcash(long j, String str, BigDecimal bigDecimal, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        j = (i & 1) != 0 ? 0L : j;
        str = (i & 2) != 0 ? "" : str;
        if ((i & 4) != 0) {
            BigDecimal ZERO = BigDecimal.ZERO;
            Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
            bigDecimal = ZERO;
        }
        str2 = (i & 8) != 0 ? "" : str2;
        if ((i & 16) != 0) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            str3 = string;
        }
        if ((i & 32) != 0) {
            String string2 = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            str4 = string2;
        }
        this(j, str, bigDecimal, str2, str3, str4);
    }

    public long getVersion() {
        return this.version;
    }

    public void setVersion(long j) {
        this.version = j;
    }

    @NotNull
    public String getUsername() {
        return this.username;
    }

    public void setUsername(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.username = str;
    }

    @NotNull
    public BigDecimal getBalance() {
        return this.balance;
    }

    public void setBalance(@NotNull BigDecimal bigDecimal) {
        Intrinsics.checkNotNullParameter(bigDecimal, "<set-?>");
        this.balance = bigDecimal;
    }

    @NotNull
    public String getRealName() {
        return this.realName;
    }

    public void setRealName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.realName = str;
    }

    @NotNull
    public String getAccNumber() {
        return this.accNumber;
    }

    public void setAccNumber(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accNumber = str;
    }

    @NotNull
    public String getId() {
        return this.id;
    }
}