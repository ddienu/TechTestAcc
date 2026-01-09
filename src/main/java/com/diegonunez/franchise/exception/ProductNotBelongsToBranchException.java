package com.diegonunez.franchise.exception;

public class ProductNotBelongsToBranchException extends RuntimeException{

    public ProductNotBelongsToBranchException(String message){
        super(message);
    }
}
