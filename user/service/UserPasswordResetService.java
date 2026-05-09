package com.teamsa.piggybank.user.service;

import com.teamsa.piggybank.user.UserConstants;
import com.teamsa.piggybank.user.domain.User;
import com.teamsa.piggybank.user.repository.UserRepository;
import com.teamsa.piggybank.util.PasswordHashKt;
import io.lettuce.core.RedisURI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.random.RandomKt;
import kotlin.ranges.IntRange;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.stereotype.Service;

/* JADX INFO: compiled from: UserPasswordResetService.kt */
/* JADX INFO: loaded from: piggybank-0.0.1-SNAPSHOT.jar:BOOT-INF/classes/com/teamsa/piggybank/user/service/UserPasswordResetService.class */
@Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0014\b\u0017\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0006H\u0016J\u0010\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u001aH\u0016J \u0010&\u001a\b\u0012\u0004\u0012\u00020\u001a0'2\u0006\u0010\"\u001a\u00020\u00062\b\b\u0002\u0010(\u001a\u00020!H\u0016J\u0010\u0010)\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u0006H\u0016J\u001e\u0010+\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00062\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00060'H\u0016J \u0010-\u001a\u00020$2\u0006\u0010.\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u00062\u0006\u00100\u001a\u00020\u0006H\u0016J\u0010\u00101\u001a\u00020!2\u0006\u00102\u001a\u00020\u0006H\u0016J\u0010\u00103\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u0006H\u0016J\u0010\u00104\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u0006H\u0016J\u0010\u00105\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u0006H\u0016J\u0010\u00106\u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0006H\u0016J\u0010\u00107\u001a\u00020!2\u0006\u0010.\u001a\u00020\u0006H\u0016J\u0018\u00108\u001a\u00020$2\u0006\u0010\"\u001a\u00020\u00062\u0006\u00109\u001a\u00020\u001aH\u0016J\u0010\u0010:\u001a\u00020$2\u0006\u0010\"\u001a\u00020\u0006H\u0016R\u0014\u0010\n\u001a\u00020\u0006X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u0006X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0014\u0010\u000f\u001a\u00020\u0006X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0014\u0010\u0011\u001a\u00020\u0012X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u0006X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\fR\u0014\u0010\u0017\u001a\u00020\u0006X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\fR\u0014\u0010\u0019\u001a\u00020\u001aX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR*\u0010\u001d\u001a\u001e\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u00060\u0006\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u00010\u00010\u001eX\u0092\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/teamsa/piggybank/user/service/UserPasswordResetService;", "", "userRepository", "Lcom/teamsa/piggybank/user/repository/UserRepository;", "redisTemplate", "Lorg/springframework/data/redis/core/RedisTemplate;", "", "userService", "Lcom/teamsa/piggybank/user/service/UserService;", "(Lcom/teamsa/piggybank/user/repository/UserRepository;Lorg/springframework/data/redis/core/RedisTemplate;Lcom/teamsa/piggybank/user/service/UserService;)V", "CHALLENGE_INDEX_PREFIX", "getCHALLENGE_INDEX_PREFIX", "()Ljava/lang/String;", "CHALLENGE_TOKEN_PREFIX", "getCHALLENGE_TOKEN_PREFIX", "CONFIG_PREFIX", "getCONFIG_PREFIX", "KEY_EXPIRATION_TIME", "", "getKEY_EXPIRATION_TIME", "()J", "LOCK_PREFIX", "getLOCK_PREFIX", "PASS_TOKEN_PREFIX", "getPASS_TOKEN_PREFIX", "RATE_LIMIT", "", "getRATE_LIMIT", "()I", RedisURI.URI_SCHEME_REDIS, "Lorg/springframework/data/redis/core/ValueOperations;", "kotlin.jvm.PlatformType", "canLock", "", "challengeToken", "checkRateLimit", "", "count", "createChallenge", "", "mode", "createChallengeToken", "username", "doChallenge", "answer", "doChangePassword", "passResetToken", "firstPassword", "secondPassword", "findUser", "userName", "getRateLimit", "getUserId", "getUsername", "isExistChallengeToken", "isExistPassResetToken", "setRateLimit", "rateLimitCount", "setUnLock", "piggybank"})
@Service
@SourceDebugExtension({"SMAP\nUserPasswordResetService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserPasswordResetService.kt\ncom/teamsa/piggybank/user/service/UserPasswordResetService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,198:1\n1549#2:199\n1620#2,3:200\n1549#2:203\n1620#2,3:204\n*S KotlinDebug\n*F\n+ 1 UserPasswordResetService.kt\ncom/teamsa/piggybank/user/service/UserPasswordResetService\n*L\n52#1:199\n52#1:200,3\n80#1:203\n80#1:204,3\n*E\n"})
public class UserPasswordResetService {

    @NotNull
    private final UserRepository userRepository;

    @NotNull
    private final RedisTemplate<String, Object> redisTemplate;

    @NotNull
    private final UserService userService;

    @NotNull
    private final ValueOperations<String, Object> redis;

    @NotNull
    private final String CONFIG_PREFIX;

    @NotNull
    private final String LOCK_PREFIX;

    @NotNull
    private final String CHALLENGE_TOKEN_PREFIX;

    @NotNull
    private final String CHALLENGE_INDEX_PREFIX;

    @NotNull
    private final String PASS_TOKEN_PREFIX;
    private final long KEY_EXPIRATION_TIME;
    private final int RATE_LIMIT;

    public UserPasswordResetService(@NotNull UserRepository userRepository, @NotNull RedisTemplate<String, Object> redisTemplate, @NotNull UserService userService) {
        Intrinsics.checkNotNullParameter(userRepository, "userRepository");
        Intrinsics.checkNotNullParameter(redisTemplate, "redisTemplate");
        Intrinsics.checkNotNullParameter(userService, "userService");
        this.userRepository = userRepository;
        this.redisTemplate = redisTemplate;
        this.userService = userService;
        ValueOperations<String, Object> valueOperationsOpsForValue = this.redisTemplate.opsForValue();
        Intrinsics.checkNotNullExpressionValue(valueOperationsOpsForValue, "opsForValue(...)");
        this.redis = valueOperationsOpsForValue;
        this.CONFIG_PREFIX = "CONFIG";
        this.LOCK_PREFIX = "LOCK";
        this.CHALLENGE_TOKEN_PREFIX = "CHALLENGE:TOKEN";
        this.CHALLENGE_INDEX_PREFIX = "CHALLENGE:INDEX";
        this.PASS_TOKEN_PREFIX = "PASS:TOKEN";
        this.KEY_EXPIRATION_TIME = 30L;
        this.RATE_LIMIT = 8;
    }

    @NotNull
    public String getCONFIG_PREFIX() {
        return this.CONFIG_PREFIX;
    }

    @NotNull
    public String getLOCK_PREFIX() {
        return this.LOCK_PREFIX;
    }

    @NotNull
    public String getCHALLENGE_TOKEN_PREFIX() {
        return this.CHALLENGE_TOKEN_PREFIX;
    }

    @NotNull
    public String getCHALLENGE_INDEX_PREFIX() {
        return this.CHALLENGE_INDEX_PREFIX;
    }

    @NotNull
    public String getPASS_TOKEN_PREFIX() {
        return this.PASS_TOKEN_PREFIX;
    }

    public long getKEY_EXPIRATION_TIME() {
        return this.KEY_EXPIRATION_TIME;
    }

    public int getRATE_LIMIT() {
        return this.RATE_LIMIT;
    }

    @NotNull
    public String createChallengeToken(@NotNull String username) {
        Intrinsics.checkNotNullParameter(username, "username");
        String challengeToken = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(challengeToken, "toString(...)");
        String challengeKey = getCHALLENGE_TOKEN_PREFIX() + ":" + challengeToken;
        this.redis.set(challengeKey, username);
        this.redisTemplate.expire(challengeKey, getKEY_EXPIRATION_TIME(), TimeUnit.MINUTES);
        return challengeToken;
    }

    public static /* synthetic */ List createChallenge$default(UserPasswordResetService userPasswordResetService, String str, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createChallenge");
        }
        if ((i & 2) != 0) {
            z = true;
        }
        return userPasswordResetService.createChallenge(str, z);
    }

    @NotNull
    public List<Integer> createChallenge(@NotNull String challengeToken, boolean mode) throws UserServiceException {
        List<Integer> listSorted;
        Intrinsics.checkNotNullParameter(challengeToken, "challengeToken");
        if (Intrinsics.areEqual(challengeToken, "") || !isExistChallengeToken(challengeToken)) {
            throw new UserServiceException("올바르지 않은 challenge token 값입니다.");
        }
        String key = getCHALLENGE_INDEX_PREFIX() + ":" + challengeToken;
        Object prevChallenge = this.redis.get(key);
        if (!mode || prevChallenge == null) {
            CollectionsKt.emptyList();
            do {
                listSorted = CollectionsKt.sorted(CollectionsKt.toList(SequencesKt.toSet(SequencesKt.take(SequencesKt.distinct(SequencesKt.generateSequence(new Function0<Integer>() { // from class: com.teamsa.piggybank.user.service.UserPasswordResetService.createChallenge.2
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    @Nullable
                    public final Integer invoke() {
                        return Integer.valueOf(RandomKt.nextInt(Random.INSTANCE, new IntRange(1, UserConstants.INSTANCE.getSECURE_CODE_LIST().size())));
                    }
                })), UserConstants.INSTANCE.getSECURE_CODE_INDEX()))));
            } while (listSorted.size() != UserConstants.INSTANCE.getSECURE_CODE_INDEX());
            String value = CollectionsKt.joinToString$default(listSorted, ",", null, null, 0, null, null, 62, null);
            this.redis.set(key, value);
            this.redisTemplate.expire(key, getKEY_EXPIRATION_TIME(), TimeUnit.MINUTES);
            return listSorted;
        }
        Iterable $this$map$iv = StringsKt.split$default((CharSequence) prevChallenge.toString(), new String[]{","}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            destination$iv$iv.add(Integer.valueOf(Integer.parseInt(it)));
        }
        return (List) destination$iv$iv;
    }

    @NotNull
    public String doChallenge(@NotNull String challengeToken, @NotNull List<String> answer) throws UserServiceException {
        String string;
        Iterable iterableSplit$default;
        String userName;
        Intrinsics.checkNotNullParameter(challengeToken, "challengeToken");
        Intrinsics.checkNotNullParameter(answer, "answer");
        String passResetToken = "";
        if (Intrinsics.areEqual(challengeToken, "") || !isExistChallengeToken(challengeToken)) {
            throw new UserServiceException("올바르지 않은 challenge token 값 입니다.");
        }
        try {
            if (canLock(challengeToken)) {
                Object obj = this.redis.get(getCHALLENGE_INDEX_PREFIX() + ":" + challengeToken);
                if (obj == null || (string = obj.toString()) == null || (iterableSplit$default = StringsKt.split$default((CharSequence) string, new String[]{","}, false, 0, 6, (Object) null)) == null) {
                    throw new UserServiceException("challenge 코드가 만료되었습니다.");
                }
                Iterable $this$map$iv = iterableSplit$default;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    String it = (String) item$iv$iv;
                    destination$iv$iv.add(Integer.valueOf(Integer.parseInt(it)));
                }
                List challengeIndex = (List) destination$iv$iv;
                Object obj2 = this.redis.get(getCHALLENGE_TOKEN_PREFIX() + ":" + challengeToken);
                if (obj2 == null || (userName = obj2.toString()) == null) {
                    throw new UserServiceException("challenge token이 만료되었습니다.");
                }
                User userInfo = this.userRepository.findUserByUsername(userName);
                if (userInfo == null) {
                    throw new UserServiceException("예상치 못한 에러가 발생 했습니다.");
                }
                List userSecureCode = StringsKt.split$default((CharSequence) userInfo.getSecureCode(), new String[]{","}, false, 0, 6, (Object) null);
                int rateLimitCount = getRateLimit(challengeToken);
                Thread.sleep(8000L);
                checkRateLimit(rateLimitCount);
                Iterator it2 = challengeIndex.iterator();
                int i = 0;
                while (it2.hasNext()) {
                    int index = i;
                    i++;
                    int challIndex = ((Number) it2.next()).intValue();
                    if (!Intrinsics.areEqual(userSecureCode.get(challIndex - 1), answer.get(index))) {
                        setRateLimit(challengeToken, rateLimitCount + 1);
                        throw new UserServiceException("올바르지 않은 secure code 입니다. 실패 횟수: " + (rateLimitCount + 1));
                    }
                }
                String string2 = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                passResetToken = string2;
                String passKey = getPASS_TOKEN_PREFIX() + ":" + passResetToken;
                setUnLock(challengeToken);
                this.redis.set(passKey, userName);
                this.redisTemplate.expire(passKey, getKEY_EXPIRATION_TIME(), TimeUnit.MINUTES);
                this.redisTemplate.delete(getCHALLENGE_TOKEN_PREFIX() + ":" + challengeToken);
                this.redisTemplate.delete(getCHALLENGE_INDEX_PREFIX() + ":" + challengeToken);
            }
            return passResetToken;
        } catch (UserServiceException e) {
            setUnLock(challengeToken);
            throw new UserServiceException(String.valueOf(e.getMessage()));
        } catch (Exception e2) {
            setUnLock(challengeToken);
            throw new UserServiceException("알 수 없는 에러 입니다.");
        }
    }

    public boolean findUser(@NotNull String userName) {
        Intrinsics.checkNotNullParameter(userName, "userName");
        return this.userRepository.existsByUsername(userName);
    }

    public boolean isExistChallengeToken(@NotNull String challengeToken) {
        Intrinsics.checkNotNullParameter(challengeToken, "challengeToken");
        return this.redis.get(getCHALLENGE_TOKEN_PREFIX() + ":" + challengeToken) != null;
    }

    public boolean isExistPassResetToken(@NotNull String passResetToken) {
        Intrinsics.checkNotNullParameter(passResetToken, "passResetToken");
        return this.redis.get(getPASS_TOKEN_PREFIX() + ":" + passResetToken) != null;
    }

    public void checkRateLimit(int count) throws UserServiceException {
        if (count >= getRATE_LIMIT()) {
            throw new UserServiceException("더이상 패스워드를 초기화 할 수 없습니다. 관라자에게 문의해 주세요.");
        }
    }

    public int getRateLimit(@NotNull String challengeToken) {
        Intrinsics.checkNotNullParameter(challengeToken, "challengeToken");
        String userName = getUsername(challengeToken);
        String rateLimitKey = getCONFIG_PREFIX() + ":" + userName;
        Object obj = this.redis.get(rateLimitKey);
        if (obj != null) {
            String string = obj.toString();
            if (string != null) {
                return Integer.parseInt(string);
            }
        }
        return 0;
    }

    public void setRateLimit(@NotNull String challengeToken, int rateLimitCount) {
        Intrinsics.checkNotNullParameter(challengeToken, "challengeToken");
        String userName = getUsername(challengeToken);
        String rateLimitKey = getCONFIG_PREFIX() + ":" + userName;
        this.redis.set(rateLimitKey, String.valueOf(rateLimitCount));
    }

    @NotNull
    public String getUsername(@NotNull String challengeToken) {
        Intrinsics.checkNotNullParameter(challengeToken, "challengeToken");
        return String.valueOf(this.redis.get(getCHALLENGE_TOKEN_PREFIX() + ":" + challengeToken));
    }

    @NotNull
    public String getUserId(@NotNull String challengeToken) throws UserServiceException {
        Intrinsics.checkNotNullParameter(challengeToken, "challengeToken");
        String userName = getUsername(challengeToken);
        User user = this.userRepository.findUserByUsername(userName);
        if (user == null) {
            throw new UserServiceException("존재하지 않는 유저 입니다.");
        }
        return user.getId();
    }

    public boolean canLock(@NotNull String challengeToken) throws UserServiceException {
        boolean isLockSet;
        Intrinsics.checkNotNullParameter(challengeToken, "challengeToken");
        String userId = getUserId(challengeToken);
        String lockKey = getCONFIG_PREFIX() + ":" + getLOCK_PREFIX() + ":" + userId;
        do {
            Boolean ifAbsent = this.redis.setIfAbsent(lockKey, "1");
            if (ifAbsent == null) {
                ifAbsent = false;
            }
            isLockSet = ifAbsent.booleanValue();
        } while (!isLockSet);
        return true;
    }

    public void setUnLock(@NotNull String challengeToken) throws UserServiceException {
        Intrinsics.checkNotNullParameter(challengeToken, "challengeToken");
        String userId = getUserId(challengeToken);
        this.redisTemplate.delete(getCONFIG_PREFIX() + ":" + getLOCK_PREFIX() + ":" + userId);
    }

    public void doChangePassword(@NotNull String passResetToken, @NotNull String firstPassword, @NotNull String secondPassword) throws UserServiceException {
        Intrinsics.checkNotNullParameter(passResetToken, "passResetToken");
        Intrinsics.checkNotNullParameter(firstPassword, "firstPassword");
        Intrinsics.checkNotNullParameter(secondPassword, "secondPassword");
        if (!isExistPassResetToken(passResetToken)) {
            throw new UserServiceException("존재하지 않는 pass_reset_token 입니다.");
        }
        if (firstPassword.length() < 8 || firstPassword.length() > 64) {
            throw new UserServiceException("비밀번호 길이를 확인해주세요.");
        }
        if (!Intrinsics.areEqual(firstPassword, secondPassword)) {
            throw new UserServiceException("입력한 비밀번호가 동일하지 않습니다.");
        }
        Object obj = this.redis.get(getPASS_TOKEN_PREFIX() + ":" + passResetToken);
        Intrinsics.checkNotNull(obj);
        String userName = obj.toString();
        User user = this.userRepository.findUserByUsername(userName);
        if (user == null) {
            throw new UserServiceException("예상치 못한 에러가 발생 했습니다.");
        }
        String hashedPassword = PasswordHashKt.sha256(firstPassword);
        user.updatePassword(hashedPassword);
        this.userRepository.save(user);
        this.redisTemplate.delete(getCONFIG_PREFIX() + ":" + userName);
    }
}