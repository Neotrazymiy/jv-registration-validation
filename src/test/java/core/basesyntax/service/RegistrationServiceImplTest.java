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
        user.setAge(19);
        user.setLogin("qweqweqwe@gmail.com");
        user.setPassword("qweqweqwe");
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
    void register_OldLogin_Exception() {
        storageDao.add(user);
        RuntimeException exception = assertThrows(ValidException.class,
                () -> registrationService.register(user));
        assertEquals("This login already exists - " + user.getLogin(), exception.getMessage());
    }

    @Test
    void register_LoginNull_Exception() {
        user.setLogin(null);
        RuntimeException exception = assertThrows(ValidException.class, () -> {
            registrationService.register(user);
        });
        assertEquals("User value can't be null", exception.getMessage());
    }

    @Test
    void register_loginEmpty_Exception() {
        user.setLogin("");
        RuntimeException exception = assertThrows(ValidException.class, () -> {
            registrationService.register(user);
        });
        assertEquals("Login should be more 5 symbols, but was - " + user.getLogin().length(),
                exception.getMessage());
    }

    @Test
    void register_loginLessSixSymbol_Exception() {
        user.setLogin("qweqw");
        RuntimeException exception = assertThrows(ValidException.class, () -> {
            registrationService.register(user);
        });
        assertEquals("Login should be more 5 symbols, but was - " + user.getLogin().length(),
                exception.getMessage());
    }

    @Test
    void register_PasswordNull_Exception() {
        user.setPassword(null);
        RuntimeException exception = assertThrows(ValidException.class, () -> {
            registrationService.register(user);
        });
        assertEquals("User value can't be null", exception.getMessage());
    }

    @Test
    void register_PasswordEmpty_Exception() {
        user.setPassword("");
        RuntimeException exception = assertThrows(ValidException.class, () -> {
            registrationService.register(user);
        });
        assertEquals("Password should be more 5 symbols, but was - " + user.getPassword().length(),
                exception.getMessage());
    }

    @Test
    void register_PasswordLessSixSymbol_Exception() {
        user.setPassword("qweqw");
        RuntimeException exception = assertThrows(ValidException.class, () -> {
            registrationService.register(user);
        });
        assertEquals("Password should be more 5 symbols, but was - " + user.getPassword().length(),
                exception.getMessage());
    }

    @Test
    void register_AgeNull_Exception() {
        user.setAge(null);
        RuntimeException exception = assertThrows(ValidException.class, () -> {
            registrationService.register(user);
        });
        assertEquals("User value can't be null", exception.getMessage());
    }

    @Test
    void register_AgeLessSixValue_Exception() {
        user.setAge(5);
        RuntimeException exception = assertThrows(ValidException.class, () -> {
            registrationService.register(user);
        });
        assertEquals("Age should be more 17, but was - " + user.getAge(), exception.getMessage());
    }
}
