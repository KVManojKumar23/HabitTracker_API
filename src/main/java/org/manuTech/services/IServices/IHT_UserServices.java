package org.manuTech.services.IServices;

import org.manuTech.dto.HT_UserDTO;
import org.manuTech.dto.Response;

public interface IHT_UserServices {

    public Response register(HT_UserDTO userDTO);
    public Response login(HT_UserDTO userDTO);
    public Response updateUser(HT_UserDTO userDTO);
    public Response deleteUser(Integer id);

}
