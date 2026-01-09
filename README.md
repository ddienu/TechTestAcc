# **Franchise Management API**

## **Description**

This project is a RESTful API built with Spring Boot to manage franchises, their branches, and the products offered by each branch.
It was developed as part of a backend technical assessment, following clean architecture principles, REST best practices, and proper domain modeling.

## **Domain Model:**

    Franchise
    
    Branch
    
    Product

**Each product belongs to one branch, and each branch belongs to one franchise.**

## **Technologies Used**

* Java 17

* Spring Boot

* Spring Data JPA

* Spring Validation

* MySQL

* Hibernate

* MapStruct

* Maven

## **Architecture**

**The project follows a layered architecture:**

* Controllers for request handling

* Services for business logic
 
* Repositories for data access
 
* DTOs to decouple persistence from API contracts
 
* MapStruct for object mapping
 
* Global exception handling using @RestControllerAdvice

## **Main Features**

* Create and retrieve franchises

* Assign branches to franchises
 
* Add products to branches
 
* Update product stock
 
* Retrieve products by branch
 
* Retrieve the product with the highest stock per branch for a given franchise

## **Validation and Error Handling**

Request validation using Jakarta Validation

Centralized exception handling

Proper HTTP status codes (200, 201, 400, 404)

Database Initialization (DEV Profile)

When running with the DEV profile, the application automatically seeds:

    Franchises
    
    Branches per franchise
    
    Products per branch

**This allows immediate testing without manual setup.**

## Running the Application

**Prerequisites**

Java 17+

Maven

MySQL

## **Run Project**
**Terminal:**

    mvn "-Dspring-boot.run.profiles=dev" spring-boot:run

## **Run Unit Tests**
**Terminal:**
    
    mvn test

**HTML Report:**
**Terminal:**

    mvn surefire-report:report

## **API Documentation**

You can check full API Postman documentation in the follow link [here](https://documenter.getpostman.com/view/21831129/2sBXVeGYPs).

## **Notes**

* Sensitive configuration files are excluded from version control.
* Reactive programming was intentionally not used since the persistence layer is based on Spring Data JPA and a relational database, which operates with blocking Input/Output.
* Change the name of the application-dev-example.properties to application-dev.properties and configure your local datasource. 

## Author

Diego Núñez

Backend Developer