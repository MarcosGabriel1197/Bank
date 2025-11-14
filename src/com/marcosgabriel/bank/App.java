package com.marcosgabriel.bank;
import java.util.List;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Bank Santander = new Bank("0001");

       while(true) {
           System.out.println("O que você deseja fazer? C=criar uma conta, E=sair do programa. ");
           String op = scanner.nextLine();

            if(op.equals("C")) {
                System.out.println("Digite seu nome: ");
                String name = scanner.nextLine();
                Account account = Santander.generateAccount(name);
                Santander.insertAccount(account);
                operateAccount(account);
            } else if (op.equals("E")){
                break;
            } else {
                System.out.println("Comando inválido");
            }

            List<Account> accountList = Santander.getAccounts();
            for(Account cc : accountList) {
                System.out.println(cc);
            }
            Santander.outputTotal();
       }

    }

    static void operateAccount(Account account) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("O que você deseja? D=deposito S=saque E=sair da conta ");
            String op = scanner.nextLine();

            if (op.equals("D")) {
                System.out.println("Qual valor deseja depositar: ");
                double value = scanner.nextDouble();
                account.deposit(value);
            }
            else if (op.equals("S")) {
                System.out.println("Qual valor deseja sacar: ");
                double value = scanner.nextDouble();
                if (!account.withDraw(value)) {
                    System.out.println("Não deu certo o saque. ");
                }
            }
            else if(op.equals("E")) {
                break;
            } else {
                System.out.println("Comando inválido");
            }
            scanner = new Scanner(System.in);
        }
    }
}
