package model.dao;

import java.util.List;

import model.entitites.Department;

public interface DepartmentDao {

    void insert(Department obj);
    void update(Department obj);
    void deletById(Integer id);
    Department findById(Integer id);
    List<Department> findByAll();
}
