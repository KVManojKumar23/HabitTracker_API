package org.manuTech.services;

import java.util.List;

import org.manuTech.dto.HT_HabitDTO;
import org.manuTech.dto.HT_UserDTO;
import org.manuTech.dto.Response;
import org.manuTech.entity.HT_Habit;
import org.manuTech.entity.HT_User;
import org.manuTech.repo.HT_HabitRepo;
import org.manuTech.repo.HT_UserRepo;
import org.manuTech.services.IServices.IHT_HabitServices;
import org.springframework.stereotype.Service;

@Service
public class HT_HabitServices implements IHT_HabitServices {

    private HT_UserRepo userRepo;
    private HT_HabitRepo habitRepo;

    public HT_HabitServices(HT_UserRepo userRepo, HT_HabitRepo habitRepo) {
        this.userRepo = userRepo;
        this.habitRepo = habitRepo;
    }

    private HT_UserDTO convertToDto(HT_User user) {
        return HT_UserDTO.builder()
                .id(user.getId())
                .username(user.getUsername())
                .build();
    }

    private HT_HabitDTO convertToDto(HT_Habit habit) {
        return HT_HabitDTO.builder()
                .id(habit.getId())
                .name(habit.getName())
                .description(habit.getDescription())
                .user(convertToDto(habit.getUser()))
                .build();
    }

    @Override
    public Response createHabit(HT_HabitDTO habitDTO) {
        if (habitDTO == null) {
            return Response.builder()
                    .error(true)
                    .message("Sent NULL Values")
                    .build();
        } else {
            HT_User user = userRepo.findById(habitDTO.getUser().getId()).orElse(null);
            if (user == null) {
                return Response.builder()
                        .error(true)
                        .message("User Not Found")
                        .build();
            }
            HT_Habit habit = new HT_Habit();
            habit.setName(habitDTO.getName());
            habit.setDescription(habitDTO.getDescription());
            habit.setFrequency(habitDTO.getFrequency());
            habit.setUser(user);
            habitRepo.save(habit);
            return Response.builder()
                    .success(true)
                    .message("Habit Created Successfully")
                    .data(convertToDto(habit))
                    .build();
        }
    }

    @Override
    public Response updateHabit(HT_HabitDTO habitDTO) {
        HT_Habit habit = habitRepo.findById(habitDTO.getId()).orElse(null);
        if (habit == null) {
            return Response.builder()
                    .error(true)
                    .message("Habit Not Found")
                    .build();
        } else {
            habit.setName(habitDTO.getName());
            habit.setDescription(habitDTO.getDescription());
            habit.setFrequency(habitDTO.getFrequency());
            habitRepo.save(habit);
            return Response.builder()
                    .success(true)
                    .message("Habit Updated Successfully")
                    .data(convertToDto(habit))
                    .build();
        }
    }

    @Override
    public Response getHabit(Integer id) {
        HT_Habit habit = habitRepo.findById(id).orElse(null);
        if (habit == null) {
            return Response.builder()
                    .error(true)
                    .message("Habit Not Found")
                    .build();
        } else {
            return Response.builder()
                    .success(true)
                    .message("Habit Fetched Successfully")
                    .data(convertToDto(habit))
                    .build();
        }
    }

    @Override
    public Response getAllHabits(Integer userId) {
        List<HT_Habit> habits = habitRepo.findByUserID(userId);
        if (habits.isEmpty()) {
            return Response.builder()
                    .error(true)
                    .message("No Habits Found")
                    .build();
        } else {
            return Response.builder()
                    .success(true)
                    .message("Habits Fetched Successfully")
                    .data(habits)
                    .build();
        }
    }

    @Override
    public Response deleteHabit(Integer id) {
        HT_Habit habit = habitRepo.findById(id).orElse(null);
        if (habit == null) {
            return Response.builder()
                    .error(true)
                    .message("Habit Not Found")
                    .build();
        } else {
            habitRepo.delete(habit);
            return Response.builder()
                    .success(true)
                    .message("Habit Deleted Successfully")
                    .build();
        }
    }
}
