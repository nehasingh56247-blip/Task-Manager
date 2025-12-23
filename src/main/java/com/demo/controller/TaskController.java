package com.demo.controller;

import com.demo.entity.Task;
import com.demo.service.TaskService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    // Redirect root to /tasks
    @GetMapping("/")
    public String rootRedirect() {
        return "redirect:/tasks";
    }

    // List all tasks
    @GetMapping
    public String listTasks(Model model) {
        model.addAttribute("tasks", service.getAllTasks());
        return "task-list";
    }

    // Show create form
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("task", new Task());
        return "task-form";
    }

    // Save task (create or update)
    @PostMapping("/save")
    public String saveTask(@ModelAttribute Task task) {
        service.saveTask(task);
        return "redirect:/tasks";
    }

    // Show edit form (pre-filled)
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        var opt = service.getTaskById(id);
        if (opt.isPresent()) {
            model.addAttribute("task", opt.get());
            return "task-form";
        }
        return "redirect:/tasks";
    }

    // Delete
    @GetMapping("/delete/{id}")
    public String deleteTask(@PathVariable Long id) {
        service.deleteTask(id);
        return "redirect:/tasks";
    }
}
