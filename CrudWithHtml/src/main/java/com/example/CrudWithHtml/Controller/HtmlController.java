package com.example.CrudWithHtml.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.CrudWithHtml.Model.Task;
import com.example.CrudWithHtml.Services.HtmlServices;

@RestController
@RequestMapping("/tasks")
public class HtmlController {

private final HtmlServices htmlservice;

  public HtmlController(HtmlServices htmlservice) {
    this.htmlservice = htmlservice;
  }
  @GetMapping
  public List<Task> getAllTasks() {
    return htmlservice.getAllHtmls();
 
  }
  @GetMapping("/{id}")
  public Task getTask(@PathVariable Long id) {
    return htmlservice.getHtml(id);
  }
  @PostMapping
  public Task createTask(@RequestBody Task task) {
    return htmlservice.createHtml(task);
  }
  @PutMapping("/{id}")
  public Task updateTask(@PathVariable Long id, @RequestBody Task task) {
    return htmlservice.updateHtml(id, task);
  }
  @DeleteMapping("/{id}")
  public void deleteTask(@PathVariable Long id) {
	  htmlservice.deleteHtml(id);
  }
  
}
  