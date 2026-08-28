package CaixaEletronico;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class PersistenciaHistorico{


    //Salvar histórico de transações

   public void SalvarHistorico(List<String> historico){

    try{

    BufferedWriter writer = new BufferedWriter(new FileWriter("Historico.txt"));

    for (String escreverHistorico : historico){
    writer.write(escreverHistorico);
    writer.newLine();

    }
    writer.close();
        }

        catch(IOException e){
           
         System.out.println("Falha ao salvar o histórico!\nO erro encontrado foi: " + e.getMessage()  );
        
        }

    
   }


   //Importar histórico de transações
   public void ImportarHistorico(List<String> historico){

        try{

            String lerHistorico;
            BufferedReader reader = new BufferedReader(new FileReader("Historico.txt"));

            while ((lerHistorico = reader.readLine()) != null){
                historico.add(lerHistorico);

            }
                reader.close();


        } catch (IOException e){

            System.out.println("Falha ao importar o histórico! \nO código de erro foi:" + e.getMessage());

        }

   }


   //Salvar saldo 
   
   public void SalvarSaldo(double saldo){

    try{
    BufferedWriter writer = new BufferedWriter(new FileWriter("Saldo.txt"));
    writer.write(String.valueOf(saldo));
    writer.close();

    }catch(IOException e) {

        System.out.println("Falha ao salvar o saldo! \nErro ocorrido: " + e.getMessage());
    }
    

   }



   //Importar saldo

   public double ImportarSaldo(){


    String linha;
    double saldo;

   try{

       BufferedReader reader = new BufferedReader(new FileReader("Saldo.txt"));

        linha = reader.readLine();        
        saldo = Double.parseDouble(linha);     
        reader.close();
        return saldo;
       

   } catch (IOException e){

    System.out.println("Não foi possível importar o saldo! \nO erro encontrado foi:" + e.getMessage());
    return 1000.0;
   }
}

}
