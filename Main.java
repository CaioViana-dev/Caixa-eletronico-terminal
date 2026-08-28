package CaixaEletronico;

public class Main {

    public static void main(String[] args) {


        //Variáveis, objetos e afins

        PersistenciaHistorico persistencia = new PersistenciaHistorico();
        Conta conta = new Conta();
        Menu menu = new Menu();
        int selecionar;
        boolean continuar = true;


        //Importação do histório

        conta.saldo = persistencia.ImportarSaldo();
        persistencia.ImportarHistorico(conta.historico);
    
        //Exibição do menu 

        while (continuar == true){

            selecionar = menu.ExibirMenu();

            switch(selecionar){
                

                case 1 -> conta.Depositar(menu.Depositar()); 
                case 2 -> conta.Sacar(menu.Sacar()); 
                case 3 -> conta.ExibirSaldo();
                case 4 -> conta.ExibirHistorico(); 
                case 5 ->{    

                persistencia.SalvarSaldo(conta.saldo);
                persistencia.SalvarHistorico(conta.historico);
                 continuar = false;
                 break;
                 
                }
                default -> System.out.println("Opção inválida!");

        
            }
            
        }
    
        
        
    }

}
