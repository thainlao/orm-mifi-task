package ru.edu.platform.service;

import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;
import ru.edu.platform.model.BaseEntity;
import java.util.function.Supplier;
public abstract class CrudService<E extends BaseEntity, I, V> {
    protected final JpaRepository<E, Long> repository;
    protected final Lookup lookup;
    private final Supplier<E> factory;
    private final String name;
    protected CrudService(JpaRepository<E, Long> repository, Lookup lookup, Supplier<E> factory, String name) {
        this.repository = repository; this.lookup = lookup; this.factory = factory; this.name = name;
    }
    protected abstract void apply(E entity, I input);
    protected abstract V view(E entity);
    @Transactional(readOnly = true)
    public V get(Long id) { return view(lookup.require(repository, id, name)); }
    @Transactional(readOnly = true)
    public Page<V> list(int page, int size) { return repository.findAll(PageRequest.of(page, size, Sort.by("id"))).map(this::view); }
    @Transactional
    public V create(I input) { E entity = factory.get(); apply(entity, input); return view(repository.saveAndFlush(entity)); }
    @Transactional
    public V update(Long id, I input) { E entity = lookup.require(repository, id, name); apply(entity, input); return view(repository.saveAndFlush(entity)); }
    @Transactional
    public void delete(Long id) { repository.delete(lookup.require(repository, id, name)); repository.flush(); }
}
