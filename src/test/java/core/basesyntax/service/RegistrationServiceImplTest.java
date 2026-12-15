package core.basesyntax.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import core.basesyntax.dao.StorageDaoImpl;
import core.basesyntax.db.Storage;
import core.basesyntax.exception.ValidException;
import core.basesyntax.model.User;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class RegistrationServiceImplTest {

    private static final String VALID_LOGIN = "qweqweqwe@gmail.com";
    private static final String VALID_PASSWORD = "qweqweqwe";
    private static final Integer VALID_AGE = 19;
    private static RegistrationServiceImpl registrationService;
    private static StorageDaoImpl storageDao;
    private User user;

    @BeforeAll
    static void beforeAll() {
        registrationService = new RegistrationServiceImpl();
        storageDao = new StorageDaoImpl();
    }

    @BeforeEach
    void setUp() {
        Storage.people.clear();
        user = new User();
        user.setAge(VALID_AGE);
        user.setLogin(VALID_LOGIN);
        user.setPassword(VALID_PASSWORD);
    }

    @Test
    void register_isValid_Ok() {
        User user = registrationService.register(this.user);
        assertNotNull(user);
        assertEquals(user, this.user);
        assertEquals(1, Storage.people.size());
        assertTrue(Storage.people.contains(user));
    }

    @Test
    void register_OldLogin_NotOk() {
        storageDao.add(user);
        notOkResult("This login already exists - " + user.getLogin());
    }

    @Test
    void register_LoginNull_NotOk() {
        user.setLogin(null);
        notOkResult("User value can't be null");
    }

    @Test
    void register_loginEmpty_NotOk() {
        user.setLogin("");
        notOkResult("Login should be more 5 symbols, but was - " + user.getLogin().length());
    }

    @Test
    void register_loginLessSixSymbol_NotOk() {
        user.setLogin("qweqw");
        notOkResult("Login should be more 5 symbols, but was - " + user.getLogin().length());
    }

    @Test
    void register_LoginSixSymbols_Ok() {
        user.setLogin("qweqwe");
        User newUser = registrationService.register(user);
        assertNotNull(newUser);
        assertEquals("qweqwe", user.getLogin());
        assertTrue(Storage.people.contains(newUser));
    }

    @Test
    void register_PasswordNull_NotOk() {
        user.setPassword(null);
        notOkResult("User value can't be null");
    }

    @Test
    void register_PasswordEmpty_NotOk() {
        user.setPassword("");
        notOkResult("Password should be more 5 symbols, but was - " + user.getPassword().length());
    }

    @Test
    void register_PasswordLessSixSymbol_NotOk() {
        user.setPassword("qweqw");
        notOkResult("Password should be more 5 symbols, but was - " + user.getPassword().length());
    }

    @Test
    void register_PasswordThreeSymbols_NotOk() {
        user.setPassword("qwe");
        notOkResult("Password should be more 5 symbols, but was - " + user.getPassword().length());
    }

    @Test
    void register_AgeNull_NotOk() {
        user.setAge(null);
        notOkResult("User value can't be null");
    }

    @Test
    void register_PasswordSixSymbols_Ok() {
        user.setPassword("qweqwe");
        User newUser = registrationService.register(user);
        assertNotNull(newUser);
        assertEquals("qweqwe", user.getPassword());
        assertTrue(Storage.people.contains(newUser));
    }

    @Test
    void register_PasswordEightSymbols_Ok() {
        user.setPassword("qweqweqw");
        User newUser = registrationService.register(user);
        assertNotNull(newUser);
        assertEquals("qweqweqw", user.getPassword());
        assertTrue(Storage.people.contains(newUser));
    }

    @Test
    void register_AgeLessSixValue_NotOk() {
        user.setAge(5);
        notOkResult("Age should be more 17, but was - " + user.getAge());
    }

    @Test
    void register_AgeNegativeValue_NotOk() {
        user.setAge(-1);
        notOkResult("Age should be more 17, but was - " + user.getAge());
    }

    @Test
    void register_SuitableAge_Ok() {
        user.setAge(18);
        User newUser = registrationService.register(user);
        assertNotNull(newUser);
        assertEquals(18, newUser.getAge());
        assertTrue(Storage.people.contains(newUser));
    }

    private void notOkResult(String message) {
        int sizeBefore = Storage.people.size();
        RuntimeException exception = assertThrows(ValidException.class,
                () -> registrationService.register(user));
        assertEquals(message, exception.getMessage());
        assertEquals(sizeBefore, Storage.people.size());
    }
}
