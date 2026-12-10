package org.manuTech.repo;

import org.manuTech.entity.HT_User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HT_UserRepo extends JpaRepository<HT_User, Integer> {

    public HT_User findByUsername(String username);
    public boolean existsByUsername(String username);

}
