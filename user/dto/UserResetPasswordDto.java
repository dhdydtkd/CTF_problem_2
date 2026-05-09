package com.teamsa.piggybank.user.dto;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.springframework.jmx.export.naming.IdentityNamingStrategy;

/* JADX INFO: compiled from: UserResetPasswordDto.kt */
/* JADX INFO: loaded from: piggybank-0.0.1-SNAPSHOT.jar:BOOT-INF/classes/com/teamsa/piggybank/user/dto/UserResetPasswordDto.class */
@Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/teamsa/piggybank/user/dto/UserResetPasswordDto;", "", "passResetToken", "", "firstPassword", "secondPassword", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFirstPassword", "()Ljava/lang/String;", "getPassResetToken", "getSecondPassword", "component1", "component2", "component3", "copy", "equals", "", "other", IdentityNamingStrategy.HASH_CODE_KEY, "", "toString", "piggybank"})
public final /* data */ class UserResetPasswordDto {

    @NotNull
    private final String passResetToken;

    @NotNull
    private final String firstPassword;

    @NotNull
    private final String secondPassword;

    @NotNull
    public final String component1() {
        return this.passResetToken;
    }

    @NotNull
    public final String component2() {
        return this.firstPassword;
    }

    @NotNull
    public final String component3() {
        return this.secondPassword;
    }

    @NotNull
    public final UserResetPasswordDto copy(@NotNull String passResetToken, @NotNull String firstPassword, @NotNull String secondPassword) {
        Intrinsics.checkNotNullParameter(passResetToken, "passResetToken");
        Intrinsics.checkNotNullParameter(firstPassword, "firstPassword");
        Intrinsics.checkNotNullParameter(secondPassword, "secondPassword");
        return new UserResetPasswordDto(passResetToken, firstPassword, secondPassword);
    }

    public static /* synthetic */ UserResetPasswordDto copy$default(UserResetPasswordDto userResetPasswordDto, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = userResetPasswordDto.passResetToken;
        }
        if ((i & 2) != 0) {
            str2 = userResetPasswordDto.firstPassword;
        }
        if ((i & 4) != 0) {
            str3 = userResetPasswordDto.secondPassword;
        }
        return userResetPasswordDto.copy(str, str2, str3);
    }

    @NotNull
    public String toString() {
        return "UserResetPasswordDto(passResetToken=" + this.passResetToken + ", firstPassword=" + this.firstPassword + ", secondPassword=" + this.secondPassword + ")";
    }

    public int hashCode() {
        int result = this.passResetToken.hashCode();
        return (((result * 31) + this.firstPassword.hashCode()) * 31) + this.secondPassword.hashCode();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserResetPasswordDto)) {
            return false;
        }
        UserResetPasswordDto userResetPasswordDto = (UserResetPasswordDto) other;
        return Intrinsics.areEqual(this.passResetToken, userResetPasswordDto.passResetToken) && Intrinsics.areEqual(this.firstPassword, userResetPasswordDto.firstPassword) && Intrinsics.areEqual(this.secondPassword, userResetPasswordDto.secondPassword);
    }

    public UserResetPasswordDto(@NotNull String passResetToken, @NotNull String firstPassword, @NotNull String secondPassword) {
        Intrinsics.checkNotNullParameter(passResetToken, "passResetToken");
        Intrinsics.checkNotNullParameter(firstPassword, "firstPassword");
        Intrinsics.checkNotNullParameter(secondPassword, "secondPassword");
        this.passResetToken = passResetToken;
        this.firstPassword = firstPassword;
        this.secondPassword = secondPassword;
    }

    @NotNull
    public final String getPassResetToken() {
        return this.passResetToken;
    }

    @NotNull
    public final String getFirstPassword() {
        return this.firstPassword;
    }

    @NotNull
    public final String getSecondPassword() {
        return this.secondPassword;
    }
}