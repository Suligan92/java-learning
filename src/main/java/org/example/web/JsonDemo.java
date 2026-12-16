package org.example.web;

import org.example.tasks.Task;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;

public class JsonDemo {

    public static void main(String[] args) {
        JsonMapper mapper = JsonMapper.builder().build();

        Task a = new Task(1, "Pere");
        Task b = new Task(2, "Mere");
        b.markDone();
        List<Task> tasks = List.of(a, b);

        List<TaskDto> dtos = tasks.stream().map(JsonDemo::toDto).toList();
        System.out.println(mapper.writeValueAsString(dtos));
    }

    static TaskDto toDto(Task task) {
        return new TaskDto(task.getId(), task.getTitle(), task.isDone());
    }
}