package com.diegonunez.franchise.exception;

public class FranchiseNotFoundException extends RuntimeException{

    public FranchiseNotFoundException(String message){
        super(message);
    }
}
