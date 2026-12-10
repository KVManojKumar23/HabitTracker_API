package org.manuTech.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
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

@Entity @Table (name = "ht_habit")
@Data @Builder @NoArgsConstructor @AllArgsConstructor 
public class HT_Habit {

    public enum Frequency {
        DAILY, WEEKLY
    }

    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private String description;

    @Enumerated (EnumType.STRING)
    @Column (name = "frequency")
    private Frequency frequency;

    @Builder.Default
    @Column (name = "created_at", nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @ManyToOne (targetEntity = HT_User.class)
    @JoinColumn (name = "user_id", nullable = false)
    private HT_User user;

}
