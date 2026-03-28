package com.Queue.Management.system.Queue.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResponseDto {

    private int status;
    private String message;
    private Object data;

    public static ResponseDto success(String message, Object data) {
        return new ResponseDto(200, message, data);
    }

    public static ResponseDto error(String message) {
        return new ResponseDto(500, message, null);
    }
}

