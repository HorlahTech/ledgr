package com.awolumate.ledgr.application.config;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data 
@AllArgsConstructor 
@NoArgsConstructor 
public class Result<T> {

     private T data;
     private Resultstatus status;
     private String message;

     public static <T> Result<T> ok(T value) {
        return new Result<>(value, Resultstatus.SUCCESS, "Success");
    }

    public static <T> Result<T> failure(String error) {
        return new Result<>(null, Resultstatus.ERROR, error);
    }

    }
