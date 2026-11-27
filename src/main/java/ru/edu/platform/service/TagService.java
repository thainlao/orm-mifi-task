package ru.edu.platform.service;

import org.springframework.stereotype.Service;
import ru.edu.platform.model.*;
import ru.edu.platform.repository.*;
import ru.edu.platform.dto.*;
import java.util.*;
@Service
public class TagService extends CrudService<Tag, TagDto.Input, TagDto.View> {
    public TagService(TagRepository repository, Lookup lookup) {
        super(repository, lookup, Tag::new, "Tag");
    }
    @Override protected TagDto.View view(Tag entity) { return TagDto.View.from(entity); }
    @Override protected void apply(Tag e, TagDto.Input input) {
        e.setName(input.name());
    }
}
