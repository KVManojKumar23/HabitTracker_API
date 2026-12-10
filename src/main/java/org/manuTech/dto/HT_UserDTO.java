package org.manuTech.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @Builder @AllArgsConstructor @NoArgsConstructor 
public class HT_UserDTO {

    private Integer id;
    private String username;
    private String password;
    private LocalDateTime createdAt;

}
