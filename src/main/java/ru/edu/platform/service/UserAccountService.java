package ru.edu.platform.service;

import org.springframework.stereotype.Service;
import ru.edu.platform.model.*;
import ru.edu.platform.repository.*;
import ru.edu.platform.dto.*;
import java.util.*;
@Service
public class UserAccountService extends CrudService<UserAccount, UserAccountDto.Input, UserAccountDto.View> {
    public UserAccountService(UserAccountRepository repository, Lookup lookup) {
        super(repository, lookup, UserAccount::new, "UserAccount");
    }
    @Override protected UserAccountDto.View view(UserAccount entity) { return UserAccountDto.View.from(entity); }
    @Override protected void apply(UserAccount e, UserAccountDto.Input input) {
        e.setEmail(input.email() .trim().toLowerCase(Locale.ROOT));
        e.setName(input.name());
        if (e.getId() != null && e.getRole() != input.role()) { throw DomainException.conflict("Role cannot be changed"); }
        e.setRole(input.role());
    }
}
