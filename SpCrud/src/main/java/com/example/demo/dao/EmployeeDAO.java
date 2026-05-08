package com.example.demo.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.entity.Employee;

@Repository
public interface EmployeeDAO extends JpaRepository<Employee,Integer> {
 //List<Employee> FindByFirstName(String name);
 //JPQL
// @Query("select e from Employee e where e.firstName= :name")
// List<Employee> FindByFirstName(@Param("name") String name);
  @Modifying
  @Transactional
  @Query("update Employee e set e.firstName=:name where e.id=:id")
  public int updatefirstname(@Param("id") int id,@Param("name") String name);
}
