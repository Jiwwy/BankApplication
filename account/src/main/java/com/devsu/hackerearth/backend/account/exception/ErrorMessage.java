package com.devsu.hackerearth.backend.account.exception;


import java.util.Date;

import lombok.Builder;
import lombok.Data;


@Data
@Builder
public class ErrorMessage {

    private int status;
    private Date date;
    private String msj;
    private String description;
}
