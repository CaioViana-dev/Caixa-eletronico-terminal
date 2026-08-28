package CaixaEletronico;

import java.util.ArrayList;
import java.util.List;

public class Conta {


    Double saldo = 1000.00;
    
    List<String> historico = new ArrayList<>();



    //Realizar depósito
    public void Depositar(Double valor){
           
        saldo += valor;

        historico.add("Depósito: " + valor);

    }




    //Realizar saque
    public void Sacar(Double valor){


        if (valor > saldo){

            System.out.println("Não há saldo suficiente para o saque!");
        }

        else if(valor <= 0 ){
         System.out.println("O valor digitado é menor ou igual a zero!");

        }
        else{
        saldo -= valor;

        historico.add("Saque: " + valor);
        }
    }



    //Exibir saldo
    
     public void ExibirSaldo(){

        System.out.println("Seu saldo é: R$" + saldo + " Reais!");
     }
    

     

     
     //Exibir histórico

     public void ExibirHistorico(){

        if (historico.isEmpty()){

            System.out.println("Não há transações registradas!");
        }
        else{
          
            for(int i = 0; i < historico.size(); i++){

            System.out.println(historico.get(i));

            }


        }
        

     }




}
