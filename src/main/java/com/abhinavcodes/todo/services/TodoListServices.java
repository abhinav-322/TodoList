package com.abhinavcodes.todo.services;

import com.abhinavcodes.todo.entity.todoTask;
import com.abhinavcodes.todo.repo.TodoListRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class TodoListServices {
    @Autowired
    private TodoListRepository repo;

    public void saveTask(todoTask t){
        repo.save(t);
        return;
    }

    public List<todoTask> deleteTaskById(ObjectId id){
        repo.deleteById(id);
        return repo.findAll();
    }

    public List<todoTask> getAllTasks(){
        return repo.findAll();
    }

    public List<todoTask> updateOneTask(todoTask updatedtask, ObjectId id){
        todoTask temp = repo.findById(id).orElse(null);
        if(temp!=null){
            if(updatedtask.getTitle()!=null)
                temp.setTitle(updatedtask.getTitle());

            if(updatedtask.getTask()!=null){
                temp.setTask(updatedtask.getTask());
            }
            repo.save(temp);
        }
        return repo.findAll();
    }

    public Optional<todoTask> getOneTaskById(ObjectId id){
        return repo.findById(id);
    }

    public Boolean deleteAll(){
        repo.deleteAll();
        return true;
    }

}
