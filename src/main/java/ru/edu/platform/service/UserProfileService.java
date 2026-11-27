package ru.edu.platform.service;

import org.springframework.stereotype.Service;
import ru.edu.platform.model.*;
import ru.edu.platform.repository.*;
import ru.edu.platform.dto.*;
import java.util.*;
@Service
public class UserProfileService extends CrudService<UserProfile, UserProfileDto.Input, UserProfileDto.View> {
    private final UserAccountRepository refUserAccount;
    public UserProfileService(UserProfileRepository repository, Lookup lookup, UserAccountRepository refUserAccount) {
        super(repository, lookup, UserProfile::new, "UserProfile");
        this.refUserAccount = refUserAccount;
    }
    @Override protected UserProfileDto.View view(UserProfile entity) { return UserProfileDto.View.from(entity); }
    @Override protected void apply(UserProfile e, UserProfileDto.Input input) {
        if (e.getId() != null && !e.getUser().getId().equals(input.userId())) { throw DomainException.conflict("Parent cannot be changed"); }
        e.setUser(lookup.require(refUserAccount, input.userId(), "UserAccount"));
        e.setBio(input.bio());
        e.setCity(input.city());
    }
}
