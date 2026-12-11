package org.manuTech.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity @Table (name = "ht_habit_logs")
@Data @AllArgsConstructor  @NoArgsConstructor 
@Builder 
public class HT_Habit_logs {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column (name = "is_completed")
    private boolean completed;

    @Builder.Default
    @Column (name = "completed_at", nullable = false)
    private LocalDateTime completedAt = LocalDateTime.now();

    @ManyToOne (targetEntity = HT_Habit.class)
    @JoinColumn (name = "habit_id", nullable = false)
    private HT_Habit habit;

}
