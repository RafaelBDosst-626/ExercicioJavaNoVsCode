package exercicio4;

import java.text.DecimalFormat;
import java.util.Scanner;

public class conversorDistancia {
    public static void main(String[] args) {

        
        Scanner leitor = new Scanner(System.in);
        System.out.println("Bem vindo ao conversor de distancias");



        int loop = 0;
                DecimalFormat df = new DecimalFormat("#.####"); 
      

                        do {
                             System.out.println("""
                           Aqui vamos converter
                        1-   metros para centimetros,
                        2-   centimetros para metros,
                        3-   quilômetros para metros,
                        4-   metros para quilômetros
                        5-   e metros para milhas
                        6-   encerrar.
                """);
                        int escolhas = leitor.nextInt(); 

switch (escolhas) {
            case 1:
                System.out.println("digite a distancia que quer converter para centimetros");
                double metros = leitor.nextInt();
                double metrosParaCentimetros = metros * 100;

                System.out.println("convertendo-> " + metros + " M");
                System.out.println("convertemos, a distancia em CM seria " + df.format(metrosParaCentimetros) + " CM");

                break;

                case 2:

                System.out.println(" CM para M");
                System.out.println("Digite uma distancia em CM ");

                double centimetros = leitor.nextInt();
                double centimetrosParaMetros = centimetros / 100;

                System.out.println("convertendo-> " + centimetros + " CM");
                System.out.println("Convertemos, a distancia em M seria " + df.format(centimetrosParaMetros) + " M");

              
                break;

                case 3:

                System.out.println("Agora faremos de quilometros para metros");
                System.out.println("DIgite uma distancia em Q");

                double quilometros = leitor.nextInt();
                double quilometrosParaMetros = quilometros * 1000;

                System.out.println("convertendo -> " + quilometros + " Q");
                System.out.println("convertemos, a distancia em Q seria " + df.format(quilometrosParaMetros) + " M");

              
                break;

                case 4:

                System.out.println("Agora faremos o codigo reverso M para Q");
                System.out.println("digite uma distancia em M");
                metros = leitor.nextInt();
               double metrosParaQuilometros = metros / 1000;

                System.out.println("convertendo-> " + metros + " M");
                System.out.println( " distancia convertida de M para Q seria " + df.format(metrosParaQuilometros) + " M" );

                
                break;

                case 5:

                System.out.println("convertemos Metros para Milhas");
                System.out.println("Digite a distancia em Metros");

                metros = leitor.nextInt();
                double metrosParaMilhas = metros / 1609;

                System.out.println("convertendo-> " + metros + " M" );
                System.out.println("convertido a distancia aproximada e " + df.format(metrosParaMilhas));

                break;

                case 6:
                    System.out.println("Encerrar");
                    loop = 6;
                    break;
                }

                        } while ( loop != 6 );

                        leitor.close();
                  
    }

    
}
