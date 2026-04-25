# JAVA API Integration Lab

A Java project demonstrating how I consume external REST APIs, parse JSON responses, and handle integration-related errors.

## Tech Stack
- Java 21
- REST API (JSONPlaceholder)
- Maven
- Jackson (JSON parsing)

## Features
- Fetches user data from a public REST API
- Parses JSON responses using Jackson
- Handles API errors and invalid responses
- Provides search functionality:
  - Find user by ID
  - Find users by company
- Console-based UI for interaction


## What This Project Shows
- Calling a public REST API from Java
- Parsing JSON into Java objects
- Handling API response errors
- Working with nested data structures
- Writing clean, structured Java code


## Example Learning Outcome
While building this project, I encountered a real parsing issue caused by an unexpected API field (`username`). I resolved it by updating the Java model to ignore unknown JSON properties, which mirrors a common real-world integration scenario.

## How to Run

bash
mvn clean install
java -cp target/api-integration-lab.jar com.doxa.apiintegration.Main
