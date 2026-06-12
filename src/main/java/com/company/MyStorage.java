package com.company;

import java.util.UUID;

public interface MyStorage<T> {

    T get(UUID id);

    UUID post (T obj);

    boolean put (UUID id, T obj);

    T delete(UUID id );
}
