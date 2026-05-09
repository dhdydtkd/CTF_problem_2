package com.teamsa.piggybank.util;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: PasswordHash.kt */
/* JADX INFO: loaded from: piggybank-0.0.1-SNAPSHOT.jar:BOOT-INF/classes/com/teamsa/piggybank/util/PasswordHashKt.class */
@Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0002\u001a\n\u0010\u0004\u001a\u00020\u0001*\u00020\u0001¨\u0006\u0005"}, d2 = {"hashString", "", "input", "algorithm", "sha256", "piggybank"})
@SourceDebugExtension({"SMAP\nPasswordHash.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PasswordHash.kt\ncom/teamsa/piggybank/util/PasswordHashKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,14:1\n12734#2,3:15\n*S KotlinDebug\n*F\n+ 1 PasswordHash.kt\ncom/teamsa/piggybank/util/PasswordHashKt\n*L\n13#1:15,3\n*E\n"})
public final class PasswordHashKt {
    @NotNull
    public static final String sha256(@NotNull String $this$sha256) {
        Intrinsics.checkNotNullParameter($this$sha256, "<this>");
        return hashString($this$sha256, "SHA-256");
    }

    private static final String hashString(String input, String algorithm) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        byte[] bytes = input.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] $this$fold$iv = messageDigest.digest(bytes);
        Intrinsics.checkNotNullExpressionValue($this$fold$iv, "digest(...)");
        String str = "";
        for (byte element$iv : $this$fold$iv) {
            String str2 = str;
            Object[] objArr = {Byte.valueOf(element$iv)};
            String str3 = String.format("%02x", Arrays.copyOf(objArr, objArr.length));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            str = str2 + str3;
        }
        return str;
    }
}