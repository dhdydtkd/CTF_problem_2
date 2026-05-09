package com.teamsa.piggybank.cash.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Cash.kt */
/* JADX INFO: loaded from: piggybank-0.0.1-SNAPSHOT.jar:BOOT-INF/classes/com/teamsa/piggybank/cash/domain/KrwcashLog.class */
@Table(name = "krw_cash_log")
@Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\b\u0017\u0018\u00002\u00020\u0001BU\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eR\u0016\u0010\u0005\u001a\u00020\u00068\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0007\u001a\u00020\u00038\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\f\u001a\u00020\r8\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0004\u001a\u00020\u00038\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0016\u0010\t\u001a\u00020\u00038\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0016\u0010\u0002\u001a\u00020\u00038\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0016\u0010\b\u001a\u00020\u00038\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0016\u0010\n\u001a\u00020\u000b8\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/teamsa/piggybank/cash/domain/KrwcashLog;", "", "senderAccNumber", "", "receiverAccNumber", "amount", "Ljava/math/BigDecimal;", "category", "senderId", "receiverId", "transactionDate", "Ljava/time/LocalDateTime;", "id", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/math/BigDecimal;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDateTime;J)V", "getAmount", "()Ljava/math/BigDecimal;", "getCategory", "()Ljava/lang/String;", "getId", "()J", "getReceiverAccNumber", "getReceiverId", "getSenderAccNumber", "getSenderId", "getTransactionDate", "()Ljava/time/LocalDateTime;", "piggybank"})
@Entity
public class KrwcashLog {

    @Column(name = "senderAccNumber")
    @NotNull
    private final String senderAccNumber;

    @Column(name = "receiverAccNumber")
    @NotNull
    private final String receiverAccNumber;

    @Column(name = "amount")
    @NotNull
    private final BigDecimal amount;

    @Column(name = "category")
    @NotNull
    private final String category;

    @Column(name = "senderId", nullable = false)
    @NotNull
    private final String senderId;

    @Column(name = "receiverId", nullable = false)
    @NotNull
    private final String receiverId;

    @Column(name = "transactionDate", nullable = false)
    @NotNull
    private final LocalDateTime transactionDate;

    @Id
    @GeneratedValue
    private final long id;

    public KrwcashLog() {
        this(null, null, null, null, null, null, null, 0L, 255, null);
    }

    public KrwcashLog(@NotNull String senderAccNumber, @NotNull String receiverAccNumber, @NotNull BigDecimal amount, @NotNull String category, @NotNull String senderId, @NotNull String receiverId, @NotNull LocalDateTime transactionDate, long id) {
        Intrinsics.checkNotNullParameter(senderAccNumber, "senderAccNumber");
        Intrinsics.checkNotNullParameter(receiverAccNumber, "receiverAccNumber");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(senderId, "senderId");
        Intrinsics.checkNotNullParameter(receiverId, "receiverId");
        Intrinsics.checkNotNullParameter(transactionDate, "transactionDate");
        this.senderAccNumber = senderAccNumber;
        this.receiverAccNumber = receiverAccNumber;
        this.amount = amount;
        this.category = category;
        this.senderId = senderId;
        this.receiverId = receiverId;
        this.transactionDate = transactionDate;
        this.id = id;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ KrwcashLog(String str, String str2, BigDecimal bigDecimal, String str3, String str4, String str5, LocalDateTime localDateTime, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        str = (i & 1) != 0 ? "" : str;
        str2 = (i & 2) != 0 ? "" : str2;
        if ((i & 4) != 0) {
            BigDecimal ZERO = BigDecimal.ZERO;
            Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
            bigDecimal = ZERO;
        }
        str3 = (i & 8) != 0 ? "" : str3;
        if ((i & 16) != 0) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            str4 = string;
        }
        if ((i & 32) != 0) {
            String string2 = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            str5 = string2;
        }
        if ((i & 64) != 0) {
            LocalDateTime localDateTimeNow = LocalDateTime.now();
            Intrinsics.checkNotNullExpressionValue(localDateTimeNow, "now(...)");
            localDateTime = localDateTimeNow;
        }
        this(str, str2, bigDecimal, str3, str4, str5, localDateTime, (i & 128) != 0 ? 0L : j);
    }

    @NotNull
    public String getSenderAccNumber() {
        return this.senderAccNumber;
    }

    @NotNull
    public String getReceiverAccNumber() {
        return this.receiverAccNumber;
    }

    @NotNull
    public BigDecimal getAmount() {
        return this.amount;
    }

    @NotNull
    public String getCategory() {
        return this.category;
    }

    @NotNull
    public String getSenderId() {
        return this.senderId;
    }

    @NotNull
    public String getReceiverId() {
        return this.receiverId;
    }

    @NotNull
    public LocalDateTime getTransactionDate() {
        return this.transactionDate;
    }

    public long getId() {
        return this.id;
    }
}