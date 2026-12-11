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
        keyboard.nextLine();

        switch (answerUser) {

            case 1:
                System.out.println("=== Type your Credentials ===");

                System.out.println("Your Email: ");
                email = keyboard.nextLine();
                System.out.println("Your Password");
                password = keyboard.nextLine();

                String path = "C:\\Projetos\\OrangeBank\\users.jsonl";

                try (BufferedReader bf = new BufferedReader(new FileReader(path))){

                    String line = bf.readLine();

                    while (line != null){
                        if (line.endsWith(email) && line.endsWith(password)){
                            System.out.printf("Access Allowed%n");
                        }
                         line = bf.readLine();
                        return;
                    }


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
        }
    }
}

