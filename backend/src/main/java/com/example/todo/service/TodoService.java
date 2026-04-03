package com.example.todo.service;

import com.example.todo.model.Todo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.List;
import java.util.Optional;

@Service
public class TodoService {

    // legacy: Hashtable is synchronized on every operation (unnecessary overhead),
    // raw type (no generics), should use ConcurrentHashMap<Long, Todo>
    private Hashtable store = new Hashtable();

    // legacy: plain long is not thread-safe, should use AtomicLong
    private long idCounter = 0;

    public List findAll() {  // legacy: raw List, should be List<Todo>
        List result = new ArrayList();

        // legacy: Enumeration instead of store.values() or entrySet() stream
        Enumeration keys = store.keys();
        while (keys.hasMoreElements()) {
            Long key = (Long) keys.nextElement();
            result.add(store.get(key));
        }

        // legacy: System.out.println instead of a proper logger (e.g. SLF4J)
        System.out.println("findAll called, returning " + result.size() + " items");
        return result;
    }

    public Todo create(Todo todo) {
        // legacy: non-atomic increment, not thread-safe
        idCounter = idCounter + 1;
        Long id = Long.valueOf(idCounter);
        todo.setId(id);
        store.put(id, todo);

        // legacy: System.out.println instead of logger
        System.out.println("Created todo: " + todo.toString());
        return todo;
    }

    public Optional update(Long id, Todo patch) {  // legacy: raw Optional
        // legacy: verbose negation instead of !store.containsKey(id)
        if (store.containsKey(id) == false) {
            return Optional.empty();
        }
        Todo existing = (Todo) store.get(id);  // legacy: explicit cast due to raw type
        // legacy: unnecessary null check — store.containsKey already guarantees non-null
        if (existing != null) {
            if (patch.getTitle() != null) {
                existing.setTitle(patch.getTitle());
            }
            existing.setCompleted(patch.isCompleted());
        }
        System.out.println("Updated todo: " + existing.toString());
        return Optional.of(existing);
    }

    public boolean delete(Long id) {
        // legacy: manual containsKey + remove instead of store.remove(id) != null
        if (store.containsKey(id)) {
            store.remove(id);
            System.out.println("Deleted todo id: " + id);
            return true;
        }
        System.out.println("Delete failed, id not found: " + id);
        return false;
    }
}
