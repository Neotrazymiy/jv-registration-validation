package core.basesyntax.service;

import core.basesyntax.dao.StorageDao;
import core.basesyntax.dao.StorageDaoImpl;
import core.basesyntax.exception.ValidException;
import core.basesyntax.model.User;

public class RegistrationServiceImpl implements RegistrationService {

    private static final int MIN_LOGIN = 6;
    private static final int MIN_PASSWORD = 6;
    private static final int MIN_AGE = 18;

    private final StorageDao storageDao = new StorageDaoImpl();

    @Override
    public User register(User user) {
        if (user == null || user.getLogin() == null || user.getPassword() == null
                || user.getAge() == null) {
            throw new ValidException("User value can't be null");
        }
        if (storageDao.get(user.getLogin()) != null) {
            throw new ValidException("This login already exists - " + user.getLogin());
        }
        if (user.getLogin().length() < MIN_LOGIN) {
            throw new ValidException(
                    "Login should be more 5 symbols, but was - " + user.getLogin().length());
        }
        if (user.getPassword().length() < MIN_PASSWORD) {
            throw new ValidException(
                    "Password should be more 5 symbols, but was - " + user.getPassword()
                            .length());
        }
        if (user.getAge() < MIN_AGE) {
            throw new ValidException(
                    "Age should be more 17, but was - " + user.getAge());
        }
        return storageDao.add(user);
    }
}
