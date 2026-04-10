package com.example.TraineeAPI.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.TraineeAPI.entities.Trainee;
import com.example.TraineeAPI.services.ITraineeService;

@RestController
public class TraineeController {

    @Autowired
    private ITraineeService service;

    @GetMapping("/trainees")
    public List<Trainee> getAllTrainees() {
        return service.getAllTrainees();
    }

    @GetMapping("/trainees/{id}")
    public Trainee getTraineeById(@PathVariable int id) {
        Optional<Trainee> trainee = service.getTraineeById(id);

        if (trainee.isPresent()) {
            return trainee.get();
        }
        return null;
    }

//    @GetMapping("/trainees/name/{name}")
//    public Trainee getTraineeByName(@PathVariable String name) {
//        Optional<Trainee> trainee = service.getTraineeByName(name);
//
//        if (trainee.isPresent()) {
//            return trainee.get();
//        }
//        return null;
//    }

    @PostMapping("/trainees")
    public Trainee addTrainee(@RequestBody Trainee trainee) {
        return service.addTrainee(trainee);
    }

    @PutMapping("/trainees")
    public Trainee updateTrainee(@RequestBody Trainee trainee) {
        return service.updateTrainee(trainee);
    }

    @DeleteMapping("/trainees/{id}")
    public String deleteTrainee(@PathVariable int id) {

        boolean status = service.deleteTrainee(id);

        if (status) {
            return "Trainee deleted successfully";
        } else {
            return "Trainee not found";
        }
    }
}