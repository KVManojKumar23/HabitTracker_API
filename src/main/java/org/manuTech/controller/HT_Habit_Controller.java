package org.manuTech.controller;

import org.manuTech.dto.HT_HabitDTO;
import org.manuTech.dto.Response;
import org.manuTech.services.HT_HabitServices;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController @RequestMapping ("/habit")
public class HT_Habit_Controller {

    private final HT_HabitServices habitServices;

    public HT_Habit_Controller(HT_HabitServices habitServices) {
        this.habitServices = habitServices;
    }

    @PostMapping ("/create")
    public ResponseEntity<Response> createHabit(@RequestBody HT_HabitDTO habitDTO) {
        Response response = habitServices.createHabit(habitDTO);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PutMapping ("/update")
    public ResponseEntity<Response> updateHabit(@RequestBody HT_HabitDTO habitDTO) {
        Response response = habitServices.updateHabit(habitDTO);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping ("/getAll/user")
    public ResponseEntity<Response> getAllHabits(@RequestParam Integer userId) {
        Response response = habitServices.getAllHabits(userId);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping ("/get")
    public ResponseEntity<Response> getHabit(@RequestParam Integer habitId) {
        Response response = habitServices.getHabit(habitId);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping ("/delete")
    public ResponseEntity<Response> deleteHabit(@RequestParam Integer habitId) {
        Response response = habitServices.deleteHabit(habitId);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

}
