package com.doxa.apiintegration;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class Main {
    static User[] users;

    public static void main(String[] args) {

        fetchUsers();
        showMenu();

    }

    public static void showMenu(){
        Scanner scan = new Scanner(System.in);

        while(true){
            System.out.println("\n=== API Integration Lab ===");
            System.out.println("1. Show all users");
            System.out.println("2. Find user by ID");
            System.out.println("3. Find users by company");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice = scan.nextInt();
            scan.nextLine();

            switch (choice){
                case 1: printUsers(); break;
                case 2: findUserById(); break;
                case 3: findUsersByCompany(); break;
                case 4: {
                    System.out.println("Exiting...");
                    System.exit(0); break;
                }
                default:  {
                    System.out.println("Invalid option"); break;
                }
            }
        }
    }

    public static void findUserById (){
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter user's ID: ");

        String userId = scan.nextLine();
        int findUserId = Integer.parseInt(userId);

        for (User user : users) {
            if (user.getId() == findUserId) {
              toPrint(user);
                return;
            }
        }
            System.out.println("---User Not Found---" );
    }

    public static void findUsersByCompany (){
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter the company name: ");

        String company = scan.nextLine();
       // ArrayList <User> companyUsers = new ArrayList<User>();

        for (User user : users) {
            if ( company!=null && user.getCompany().getName().toLowerCase().contains(company.toLowerCase())) {
             toPrint(user);
            }
        }
    }

    public static void fetchUsers() {

        String apiUrl = "https://jsonplaceholder.typicode.com/users";


        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(apiUrl))
                .GET()
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                ObjectMapper mapper = new ObjectMapper();
                users = mapper.readValue(response.body(), User[].class);
            }
            else {
                System.out.println("Request failed: " +response.statusCode());
            }
            if(users==null || users.length==0){
                System.out.println("No Data Found, please try again");

            }
        } catch (IOException e) {
            System.out.println("Failed to parse API response: " + e.getMessage());
        } catch (InterruptedException e) {
            System.out.println("Request was interrupted: " + e.getMessage());
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        }
    }

    public static void printUsers() {

        for (User user : users) {
            toPrint(user);
        }
    }

    public static void toPrint(User user){
        System.out.println("============= Users ============== ");
        System.out.println("Name:    " + user.getName());
        System.out.println("Email:   " + user.getEmail());
        System.out.println("Company: " + (user.getCompany() != null ? user.getCompany().getName() : "N/A"));
        System.out.println("------------------------------------");
    }

}



