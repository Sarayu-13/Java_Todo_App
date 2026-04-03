package com.example.todo.util;

import com.example.todo.model.Todo;

import java.util.Collections;
import java.util.Comparator;
import java.util.Enumeration;
import java.util.Vector;

public class TodoUtils {

    // legacy: Vector is synchronized on every method (unnecessary), should use ArrayList
    public static Vector filterCompleted(Vector todos) {  // raw Vector
        Vector result = new Vector();
        // legacy: old-style index loop instead of enhanced for or stream
        for (int i = 0; i < todos.size(); i++) {
            Todo todo = (Todo) todos.get(i);  // explicit cast due to raw type
            if (todo.isCompleted() == true) {  // legacy: unnecessary == true
                result.add(todo);
            }
        }
        return result;
    }

    // legacy: anonymous Comparator class instead of lambda or Comparator.comparing()
    public static void sortById(Vector todos) {
        Collections.sort(todos, new Comparator() {
            public int compare(Object o1, Object o2) {
                Todo t1 = (Todo) o1;
                Todo t2 = (Todo) o2;
                return t1.getId().compareTo(t2.getId());
            }
        });
    }

    // legacy: Enumeration instead of Iterator or stream
    public static void printAll(Vector todos) {
        Enumeration e = todos.elements();
        while (e.hasMoreElements()) {
            Todo todo = (Todo) e.nextElement();
            // legacy: String concatenation in loop instead of StringBuilder
            String line = "";
            line = line + "[" + todo.getId() + "] ";
            line = line + todo.getTitle();
            line = line + " - done: " + todo.isCompleted();
            System.out.println(line);  // legacy: System.out.println instead of logger
        }
    }
}
