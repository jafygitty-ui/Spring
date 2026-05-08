package com.example.CrudWithHtml.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.CrudWithHtml.Model.Task;

@Repository
public interface HtmlRepository extends JpaRepository<Task, Long> {
  // Additional methods go here if needed
}
