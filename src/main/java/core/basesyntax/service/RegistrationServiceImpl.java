package core.basesyntax.service;

import core.basesyntax.dao.StorageDao;
import core.basesyntax.dao.StorageDaoImpl;
import core.basesyntax.exception.ValidException;
import core.basesyntax.model.User;

public class RegistrationServiceImpl implements RegistrationService {
    private final StorageDao storageDao = new StorageDaoImpl();

    @Override
    public User register(User user) {
        if (user == null || user.getLogin() == null || user.getPassword() == null
                || user.getAge() == null) {
            throw new ValidException("User value can't be null");
        }
        if (storageDao.get(user.getLogin()) == null) {
            if (user.getLogin().length() >= 6) {
                if (user.getPassword().length() >= 6) {
                    if (user.getAge() >= 18) {
                        return storageDao.add(user);
                    } else {
                        throw new ValidException(
                                "Age should be more 17, but was - " + user.getAge());
                    }
                } else {
                    throw new ValidException(
                            "Password should be more 5 symbols, but was - " + user.getPassword()
                                    .length());
                }
            } else {
                throw new ValidException(
                        "Login should be more 5 symbols, but was - " + user.getLogin().length());
            }
        } else {
            throw new ValidException("This login already exists - " + user.getLogin());
        }
    }
}
