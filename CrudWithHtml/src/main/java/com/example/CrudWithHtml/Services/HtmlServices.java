package com.example.CrudWithHtml.Services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.CrudWithHtml.Model.Task;
import com.example.CrudWithHtml.Repository.HtmlRepository;
@Service
public class HtmlServices {

private final HtmlRepository HtmlRepo;

  public HtmlServices(HtmlRepository Htmlrepository) {
    this.HtmlRepo = Htmlrepository;
  }

  public List<Task> getAllHtmls() {
    return HtmlRepo.findAll();
  }
  public Task getHtml(Long id) {
    return HtmlRepo.findById(id).orElse(null);
  }
  public Task createHtml(Task Html) {
    return HtmlRepo.save(Html);
  }
  public Task updateHtml(Long id, Task Html) {
    Html.setId(id);
    return HtmlRepo.save(Html);
  }
  public void deleteHtml(Long id) {
    HtmlRepo.deleteById(id);
  }
}