package com.abhinavcodes.todo.repo;

import com.abhinavcodes.todo.entity.todoTask;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Component;

@Component
public interface TodoListRepository extends MongoRepository<todoTask, ObjectId> {
}
