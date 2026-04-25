# API Integration Lab

A Java project demonstrating how I consume external REST APIs, parse JSON responses, and handle integration-related errors.

## Tools Used
- Java
- Maven
- Jackson
- HTTP Client

## What This Project Shows
- Calling a public REST API from Java
- Parsing JSON into Java objects
- Handling API response errors
- Working with nested data structures
- Managing integration issues caused by unexpected fields in API responses

## Key Features
- Fetches user data from a public API
- Converts JSON responses into Java model classes
- Displays selected fields such as name, email, and company
- Handles parsing and request exceptions gracefully

## Example Learning Outcome
While building this project, I encountered a real parsing issue caused by an unexpected API field (`username`). I resolved it by updating the Java model to ignore unknown JSON properties, which mirrors a common real-world integration scenario.
