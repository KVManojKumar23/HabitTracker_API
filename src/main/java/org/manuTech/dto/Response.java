package org.manuTech.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@Builder 
@AllArgsConstructor 
@NoArgsConstructor 
public class Response {

    private String message;
    private boolean success;
    private boolean error;
    private boolean warning;
    private Object data;

}
