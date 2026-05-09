package com.teamsa.piggybank.user.dto;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.springframework.jmx.export.naming.IdentityNamingStrategy;
import org.thymeleaf.spring6.processor.SpringInputPasswordFieldTagProcessor;

/* JADX INFO: compiled from: UserLoginDto.kt */
/* JADX INFO: loaded from: piggybank-0.0.1-SNAPSHOT.jar:BOOT-INF/classes/com/teamsa/piggybank/user/dto/UserLoginDto.class */
@Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/teamsa/piggybank/user/dto/UserLoginDto;", "", "username", "", SpringInputPasswordFieldTagProcessor.PASSWORD_INPUT_TYPE_ATTR_VALUE, "next", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getNext", "()Ljava/lang/String;", "getPassword", "getUsername", "component1", "component2", "component3", "copy", "equals", "", "other", IdentityNamingStrategy.HASH_CODE_KEY, "", "toString", "piggybank"})
public final /* data */ class UserLoginDto {

    @NotNull
    private final String username;

    @NotNull
    private final String password;

    @Nullable
    private final String next;

    @NotNull
    public final String component1() {
        return this.username;
    }

    @NotNull
    public final String component2() {
        return this.password;
    }

    @Nullable
    public final String component3() {
        return this.next;
    }

    @NotNull
    public final UserLoginDto copy(@NotNull String username, @NotNull String password, @Nullable String next) {
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(password, "password");
        return new UserLoginDto(username, password, next);
    }

    public static /* synthetic */ UserLoginDto copy$default(UserLoginDto userLoginDto, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = userLoginDto.username;
        }
        if ((i & 2) != 0) {
            str2 = userLoginDto.password;
        }
        if ((i & 4) != 0) {
            str3 = userLoginDto.next;
        }
        return userLoginDto.copy(str, str2, str3);
    }

    @NotNull
    public String toString() {
        return "UserLoginDto(username=" + this.username + ", password=" + this.password + ", next=" + this.next + ")";
    }

    public int hashCode() {
        int result = this.username.hashCode();
        return (((result * 31) + this.password.hashCode()) * 31) + (this.next == null ? 0 : this.next.hashCode());
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserLoginDto)) {
            return false;
        }
        UserLoginDto userLoginDto = (UserLoginDto) other;
        return Intrinsics.areEqual(this.username, userLoginDto.username) && Intrinsics.areEqual(this.password, userLoginDto.password) && Intrinsics.areEqual(this.next, userLoginDto.next);
    }

    public UserLoginDto(@NotNull String username, @NotNull String password, @Nullable String next) {
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(password, "password");
        this.username = username;
        this.password = password;
        this.next = next;
    }

    @NotNull
    public final String getUsername() {
        return this.username;
    }

    @NotNull
    public final String getPassword() {
        return this.password;
    }

    @Nullable
    public final String getNext() {
        return this.next;
    }
}