package com.ivan.spring.spingboot.spring_course_springboot.dao;

import com.ivan.spring.spingboot.spring_course_springboot.model.User;

import java.util.List;

public interface UserDao {
    List<User> allUsers();

    void add(User user);

    void delete(Integer id);

    void edit(User user);

    User getById(Integer id);
}
