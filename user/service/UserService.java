package com.teamsa.piggybank.user.service;

import com.teamsa.piggybank.user.UserConstants;
import com.teamsa.piggybank.user.domain.LoginLog;
import com.teamsa.piggybank.user.domain.User;
import com.teamsa.piggybank.user.repository.LoginLogRepository;
import com.teamsa.piggybank.user.repository.UserRepository;
import com.teamsa.piggybank.util.PasswordHashKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.thymeleaf.spring6.processor.SpringInputGeneralFieldTagProcessor;
import org.thymeleaf.spring6.processor.SpringInputPasswordFieldTagProcessor;

/* JADX INFO: compiled from: UserService.kt */
/* JADX INFO: loaded from: piggybank-0.0.1-SNAPSHOT.jar:BOOT-INF/classes/com/teamsa/piggybank/user/service/UserService.class */
@Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\nH\u0016J\b\u0010\u000f\u001a\u00020\bH\u0016J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\nH\u0016J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\nH\u0016JL\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u00152\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\nH\u0017J\u0018\u0010\u001b\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\nH\u0016J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\nH\u0016J\u0010\u0010\u001f\u001a\u00020\u001d2\u0006\u0010\u000e\u001a\u00020\nH\u0016J\u0010\u0010 \u001a\u00020\u001d2\u0006\u0010\u000e\u001a\u00020\nH\u0016J\u0018\u0010!\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\nH\u0016J\u0018\u0010\"\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010#\u001a\u00020\nH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/teamsa/piggybank/user/service/UserService;", "", "userRepository", "Lcom/teamsa/piggybank/user/repository/UserRepository;", "loginLogRepository", "Lcom/teamsa/piggybank/user/repository/LoginLogRepository;", "(Lcom/teamsa/piggybank/user/repository/UserRepository;Lcom/teamsa/piggybank/user/repository/LoginLogRepository;)V", "checkRealnameAndRegnumber", "", "realName", "", "regNumber", "", "checkUserExist", "username", "checkUserLimitCount", "checkUserNonExist", "checkValidRegNumber", "createSecureCode", "uuid", "createUser", "Lkotlin/Pair;", SpringInputPasswordFieldTagProcessor.PASSWORD_INPUT_TYPE_ATTR_VALUE, SpringInputGeneralFieldTagProcessor.EMAIL_INPUT_TYPE_ATTR_VALUE, "countryCode", "", "memo", "doLogin", "findUserById", "Lcom/teamsa/piggybank/user/domain/User;", "id", "findUserByUsername", "findUserByUsernameOrThrow", "saveLoginLog", "updateSecureCode", "secureCode", "piggybank"})
@Service
public class UserService {

    @NotNull
    private final UserRepository userRepository;

    @NotNull
    private final LoginLogRepository loginLogRepository;

    public UserService(@NotNull UserRepository userRepository, @NotNull LoginLogRepository loginLogRepository) {
        Intrinsics.checkNotNullParameter(userRepository, "userRepository");
        Intrinsics.checkNotNullParameter(loginLogRepository, "loginLogRepository");
        this.userRepository = userRepository;
        this.loginLogRepository = loginLogRepository;
    }

    @Transactional
    @NotNull
    public Pair<String, String> createUser(@NotNull String username, @NotNull String password, @NotNull String email, @NotNull String realName, long regNumber, int countryCode, @NotNull String memo) throws UserServiceException {
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(realName, "realName");
        Intrinsics.checkNotNullParameter(memo, "memo");
        if (Intrinsics.areEqual(username, "") || Intrinsics.areEqual(password, "") || Intrinsics.areEqual(email, "") || Intrinsics.areEqual(realName, "")) {
            throw new UserServiceException("값이 누락되었습니다.");
        }
        if (username.length() < 4 || username.length() > 42) {
            throw new UserServiceException("유저명 길이를 확인해 주세요.");
        }
        if (password.length() < 8 || password.length() > 64) {
            throw new UserServiceException("비밀번호 길이를 확인해주세요.");
        }
        if (username.equals(password)) {
            throw new UserServiceException("유저명과 비밀번호를 동일하게 설정하지 마세요.");
        }
        if (email.length() < 10 || email.length() > 60) {
            throw new UserServiceException("이메일 길이를 확인해주세요.");
        }
        if (realName.length() < 2 || realName.length() > 20) {
            throw new UserServiceException("실제이름 길이를 확인해주세요.");
        }
        if (String.valueOf(regNumber).length() != 15) {
            throw new UserServiceException("주민번호 길이를 확인해주세요.");
        }
        if (memo.length() < 0 || memo.length() > 70) {
            throw new UserServiceException("메모 길이를 확인해주세요.");
        }
        checkUserLimitCount();
        checkUserNonExist(username);
        checkRealnameAndRegnumber(realName, regNumber);
        checkValidRegNumber(regNumber);
        String hashedPassword = PasswordHashKt.sha256(password);
        Object objSave = this.userRepository.save(new User(username, hashedPassword, email, realName, memo, regNumber, countryCode, null, 128, null));
        Intrinsics.checkNotNullExpressionValue(objSave, "save(...)");
        User newUser = (User) objSave;
        String newSecureCode = createSecureCode(newUser.getId());
        updateSecureCode(newUser.getId(), newSecureCode);
        return new Pair<>(newSecureCode, newUser.getId());
    }

    @NotNull
    public String doLogin(@NotNull String username, @NotNull String password) throws UserServiceException {
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(password, "password");
        if (username.length() < 4 || username.length() > 42) {
            throw new UserServiceException("유저명 길이를 확인해주세요.");
        }
        if (password.length() < 8) {
            throw new UserServiceException("비밀번호 길이를 확인해주세요.");
        }
        checkUserExist(username);
        String hashedPassword = PasswordHashKt.sha256(password);
        User user = findUserByUsername(username);
        if (!Intrinsics.areEqual(user.getPassword(), hashedPassword)) {
            throw new UserServiceException("올바르지 않은 비밀번호입니다.");
        }
        saveLoginLog(user.getUsername(), user.getId());
        return user.getId();
    }

    public void checkUserLimitCount() throws UserServiceException {
        long userCount = this.userRepository.count();
        if (userCount >= 50) {
            throw new UserServiceException("더이상 계정을 생성할 수 없습니다.");
        }
    }

    public void checkUserExist(@NotNull String username) throws UserServiceException {
        Intrinsics.checkNotNullParameter(username, "username");
        if (!this.userRepository.existsByUsername(username)) {
            throw new UserServiceException("존재하지 않는 유저입니다.");
        }
    }

    public void checkUserNonExist(@NotNull String username) throws UserServiceException {
        Intrinsics.checkNotNullParameter(username, "username");
        if (this.userRepository.existsByUsername(username)) {
            throw new UserServiceException("이미 존재하는 유저입니다.");
        }
    }

    public void checkRealnameAndRegnumber(@NotNull String realName, long regNumber) throws UserServiceException {
        Intrinsics.checkNotNullParameter(realName, "realName");
        if (this.userRepository.existsByRealNameAndRegNumber(realName, regNumber)) {
            throw new UserServiceException("이미 가입한 유저입니다.");
        }
    }

    public void checkValidRegNumber(long regNumber) throws UserServiceException {
        try {
            String strSubstring = String.valueOf(regNumber).substring(2, 4);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            int birthMonth = Integer.parseInt(strSubstring);
            String strSubstring2 = String.valueOf(regNumber).substring(4, 6);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            int birthDay = Integer.parseInt(strSubstring2);
            if (birthMonth < 1 || birthMonth > 12) {
                throw new UserServiceException("유효하지 않은 주민번호입니다.");
            }
            if (birthDay < 1 || birthDay > 31) {
                throw new UserServiceException("유효하지 않은 주민번호입니다.");
            }
        } catch (UserServiceException e) {
            throw new UserServiceException("유효하지 않은 주민번호입니다.");
        }
    }

    public void updateSecureCode(@NotNull String id, @NotNull String secureCode) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(secureCode, "secureCode");
        User user = findUserById(id);
        user.updateSecureCode(secureCode);
        this.userRepository.save(user);
    }

    @NotNull
    public String createSecureCode(@NotNull String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        List shuffledList = CollectionsKt.shuffled(UserConstants.INSTANCE.getSECURE_CODE_LIST());
        return CollectionsKt.joinToString$default(shuffledList, ",", null, null, 0, null, null, 62, null);
    }

    public void saveLoginLog(@NotNull String username, @NotNull String uuid) {
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.loginLogRepository.save(new LoginLog(username, null, uuid, 0, 10, null));
    }

    @NotNull
    public User findUserById(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        User userFindUserById = this.userRepository.findUserById(id);
        if (userFindUserById == null) {
            throw new UserServiceException("유저 정보를 찾을 수 없습니다.");
        }
        return userFindUserById;
    }

    @NotNull
    public User findUserByUsername(@NotNull String username) throws UserServiceException {
        Intrinsics.checkNotNullParameter(username, "username");
        User userFindUserByUsername = this.userRepository.findUserByUsername(username);
        if (userFindUserByUsername == null) {
            throw new UserServiceException("유저 정보를 찾을 수 없습니다.");
        }
        return userFindUserByUsername;
    }

    @NotNull
    public User findUserByUsernameOrThrow(@NotNull String username) throws UserServiceException {
        Intrinsics.checkNotNullParameter(username, "username");
        User userFindUserByUsername = this.userRepository.findUserByUsername(username);
        if (userFindUserByUsername == null) {
            throw new UserServiceException("계정을 가져오는 데에 실패했습니다.");
        }
        return userFindUserByUsername;
    }
}