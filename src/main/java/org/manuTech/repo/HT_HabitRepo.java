package org.manuTech.repo;

import java.util.List;

import org.manuTech.entity.HT_Habit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface HT_HabitRepo extends JpaRepository<HT_Habit, Integer> {

    @Query ("SELECT h FROM HT_Habit h WHERE h.user.id = :userID")
    List<HT_Habit> findByUserID(Integer userID);

}
