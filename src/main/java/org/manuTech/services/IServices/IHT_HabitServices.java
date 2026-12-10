package org.manuTech.services.IServices;

import org.manuTech.dto.HT_HabitDTO;
import org.manuTech.dto.Response;

public interface IHT_HabitServices {

    public Response createHabit(HT_HabitDTO habitDTO);

    public Response updateHabit(HT_HabitDTO habitDTO);

    public Response getHabit(Integer id);

    public Response getAllHabits(Integer userId);

    public Response deleteHabit(Integer id);

}
