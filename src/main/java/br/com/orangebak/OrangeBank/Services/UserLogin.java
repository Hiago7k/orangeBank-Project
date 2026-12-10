package br.com.orangebak.OrangeBank.Services;

import br.com.orangebak.OrangeBank.Models.Users;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class UserLogin {
    private List<Users> userInfoSave = new ArrayList<>();
    private String email;

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    private String password;
    private Scanner keyboard = new Scanner(System.in);

    public void Login() throws IOException {
        System.out.println("Type your option: ");
        System.out.println("1. Login");
        System.out.println("2. Create a new Account");
        int answerUser = keyboard.nextInt();

        switch (answerUser) {

            case 1:
                System.out.println("=== Type your Credentials ===");

                System.out.println("Your Email: ");
                email = keyboard.next();
                System.out.println("Your Password");
                password = keyboard.next();


               String path = "users.jsonl";
                int contador = 0;
                for (Users user : userInfoSave){
                    if (user.getName().equals(email) && user.getPassword().equals(password)){
                        System.out.printf("Welcome Login ok!%n");
                        return;
                    }else {
                        contador++;
                    }
                }

                if (contador == userInfoSave.size()){
                    System.out.printf("user not registred%n");
                    return;
                }
                break;

            case 2:
                System.out.println("Fill in the fields below.");
                System.out.println("email: ");
                email = keyboard.next();
                System.out.println("password: ");
                password = keyboard.next();
                Users myUsers = new Users(email, password);
                userInfoSave.add(myUsers);

//
//                try {
//
//                }catch (IOException e)


                break;
            default:
                System.out.println("Invalid Options, type another valid number");
                break;
        };
    };
};

