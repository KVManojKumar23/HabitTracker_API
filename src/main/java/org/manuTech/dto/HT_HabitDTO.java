package org.manuTech.dto;

import java.time.LocalDateTime;

import org.manuTech.entity.HT_Habit.Frequency;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @Builder @AllArgsConstructor @NoArgsConstructor 
public class HT_HabitDTO {

    private Integer id;
    private String name;
    private String description;
    private Frequency frequency;
    private LocalDateTime createdAt;
    private HT_UserDTO user;

}
