package org.manuTech.dto;

import java.time.LocalDateTime;

public class HT_Habit_logsDTO {

    private Integer id;
    private boolean completed;
    private LocalDateTime completedAt;
    private HT_HabitDTO habit;
    private int currentStrikes;
    private int loggestStrikes;
    private Integer userId;

}
