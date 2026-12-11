package org.manuTech.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "ht_strikes")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class HT_Strikes {

    private Integer id;

    @ManyToOne(targetEntity = HT_User.class)
    @JoinColumn(name = "user_id", nullable = false)
    private HT_User user;

    private int bestStrikes;
    private int loggestStrikes;
}
