package CaixaEletronico;
import java.util.Scanner;


public class Menu {

    Scanner scanner = new Scanner(System.in);


    public int ExibirMenu(){

        int recolherEscolha;

        while (true){
        System.out.println("========================================== \nSeja bem-vindo(a)! Selecione uma opção! \n1. Depositar \n2. Sacar \n3. Verificar saldo \n4. exibir histórico de operações  \n5. Salvar e sair \n==========================================");
        
        if (scanner.hasNextInt()){
        recolherEscolha = scanner.nextInt();

        return recolherEscolha;
        }
        else {

            System.out.println("Opção inválida!");
            scanner.next();
        }
    }
        
    }


    //Realizar depósito
    public double Depositar(){

        Double deposito;

        while(true){

         System.out.println("Digite o valor do depósito:");
         

         //Checagem de valor

         if (scanner.hasNextDouble()){
            
            deposito = scanner.nextDouble();

            return deposito;
            
            
         }

         else {

            System.out.println("Valor inválido!");

            scanner.next();

            
         }

         

    }

    }


    //Realizar saque

    public Double Sacar(){


        while(true){
        
            System.out.println("Informe o valor a ser sacado:");



            if (scanner.hasNextDouble()){ //Checa validade do valor
                
                Double saque = scanner.nextDouble();

                return saque;
            }
            
            else {

                System.out.println("valor inválido!");
                scanner.next();
            }


        }
    }
     






}
