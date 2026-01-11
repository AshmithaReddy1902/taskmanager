package com.ashmitha.taskmanager;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TaskService {

	private final TaskRepository taskRepository;

	public TaskService(TaskRepository taskRepository) {
		this.taskRepository = taskRepository;
	}

	public Task createTask(Task task) {
		if (task.getStatus() == null || task.getStatus().isBlank()) {
			task.setStatus("TODO");
		}
		task.setCreatedAt(LocalDateTime.now());
		return taskRepository.save(task);
	}

	public List<Task> getAllTasks() {
		return taskRepository.findAll();
	}

	public Task getTaskById(Long id) {
		return taskRepository.findById(id).orElseThrow(() -> new RuntimeException("Task not found with id: " + id));
	}

	public Task updateTask(Long id, Task task) {
		Task existing = getTaskById(id);
		existing.setTitle(task.getTitle());
		existing.setDescription(task.getDescription());
		existing.setStatus(task.getStatus());
		return taskRepository.save(existing);
	}

	public void deleteTask(Long id) {
		if (!taskRepository.existsById(id)) {
			throw new RuntimeException("Task not found with id: " + id);
		}
		taskRepository.deleteById(id);
	}
}
