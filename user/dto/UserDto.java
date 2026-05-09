package com.teamsa.piggybank.user.dto;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.springframework.jmx.export.naming.IdentityNamingStrategy;
import org.thymeleaf.spring6.processor.SpringInputGeneralFieldTagProcessor;

/* JADX INFO: compiled from: UserDto.kt */
/* JADX INFO: loaded from: piggybank-0.0.1-SNAPSHOT.jar:BOOT-INF/classes/com/teamsa/piggybank/user/dto/UserDto.class */
@Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003JE\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\bHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000e¨\u0006\u001f"}, d2 = {"Lcom/teamsa/piggybank/user/dto/UserDto;", "", "username", "", SpringInputGeneralFieldTagProcessor.EMAIL_INPUT_TYPE_ATTR_VALUE, "id", "realName", "countryCode", "", "memo", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getCountryCode", "()I", "getEmail", "()Ljava/lang/String;", "getId", "getMemo", "getRealName", "getUsername", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", IdentityNamingStrategy.HASH_CODE_KEY, "toString", "piggybank"})
public final /* data */ class UserDto {

    @NotNull
    private final String username;

    @NotNull
    private final String email;

    @NotNull
    private final String id;

    @NotNull
    private final String realName;
    private final int countryCode;

    @NotNull
    private final String memo;

    @NotNull
    public final String component1() {
        return this.username;
    }

    @NotNull
    public final String component2() {
        return this.email;
    }

    @NotNull
    public final String component3() {
        return this.id;
    }

    @NotNull
    public final String component4() {
        return this.realName;
    }

    public final int component5() {
        return this.countryCode;
    }

    @NotNull
    public final String component6() {
        return this.memo;
    }

    @NotNull
    public final UserDto copy(@NotNull String username, @NotNull String email, @NotNull String id, @NotNull String realName, int countryCode, @NotNull String memo) {
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(realName, "realName");
        Intrinsics.checkNotNullParameter(memo, "memo");
        return new UserDto(username, email, id, realName, countryCode, memo);
    }

    public static /* synthetic */ UserDto copy$default(UserDto userDto, String str, String str2, String str3, String str4, int i, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = userDto.username;
        }
        if ((i2 & 2) != 0) {
            str2 = userDto.email;
        }
        if ((i2 & 4) != 0) {
            str3 = userDto.id;
        }
        if ((i2 & 8) != 0) {
            str4 = userDto.realName;
        }
        if ((i2 & 16) != 0) {
            i = userDto.countryCode;
        }
        if ((i2 & 32) != 0) {
            str5 = userDto.memo;
        }
        return userDto.copy(str, str2, str3, str4, i, str5);
    }

    @NotNull
    public String toString() {
        return "UserDto(username=" + this.username + ", email=" + this.email + ", id=" + this.id + ", realName=" + this.realName + ", countryCode=" + this.countryCode + ", memo=" + this.memo + ")";
    }

    public int hashCode() {
        int result = this.username.hashCode();
        return (((((((((result * 31) + this.email.hashCode()) * 31) + this.id.hashCode()) * 31) + this.realName.hashCode()) * 31) + Integer.hashCode(this.countryCode)) * 31) + this.memo.hashCode();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserDto)) {
            return false;
        }
        UserDto userDto = (UserDto) other;
        return Intrinsics.areEqual(this.username, userDto.username) && Intrinsics.areEqual(this.email, userDto.email) && Intrinsics.areEqual(this.id, userDto.id) && Intrinsics.areEqual(this.realName, userDto.realName) && this.countryCode == userDto.countryCode && Intrinsics.areEqual(this.memo, userDto.memo);
    }

    public UserDto(@NotNull String username, @NotNull String email, @NotNull String id, @NotNull String realName, int countryCode, @NotNull String memo) {
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(realName, "realName");
        Intrinsics.checkNotNullParameter(memo, "memo");
        this.username = username;
        this.email = email;
        this.id = id;
        this.realName = realName;
        this.countryCode = countryCode;
        this.memo = memo;
    }

    @NotNull
    public final String getUsername() {
        return this.username;
    }

    @NotNull
    public final String getEmail() {
        return this.email;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getRealName() {
        return this.realName;
    }

    public final int getCountryCode() {
        return this.countryCode;
    }

    @NotNull
    public final String getMemo() {
        return this.memo;
    }
}