package exercicio3;
import java.text.DecimalFormat;
import java.util.Scanner;

public class desconto {
    public static void main(String[] args) {
        
System.out.println("Calculadora de descontos ");

Scanner leitoScanner = new Scanner(System.in);

int loop = 0;

 DecimalFormat df = new DecimalFormat("#.##"); 

 do {
    System.out.println("escolha um produto e veremos se tem desconto");
System.out.println("""
        Produtos
        1- Maça
        2- Pera
        3- Banana
        4- Melancia
        5- Pitaia
        6- Sair
        """);

int escolha = leitoScanner.nextInt();


switch (escolha) {
    case 1:

    double precoMaca = 5.30;
System.out.println("a Maça custa " + df.format(precoMaca) + "$");
System.out.println("para saber se tem desconto, me diga se você e programa em JAVA");
System.out.println("responda com S/N");
String respostaString = leitoScanner.next();

if (respostaString.equalsIgnoreCase("S")) {
    System.out.println("Você tem desconto de 20%");
    double percentual = 20;
    double valorDoDesconto = precoMaca * (percentual / 100);
    double precoComDesconto = precoMaca - valorDoDesconto;
    System.out.println(df.format(precoComDesconto));
} else if (respostaString.equalsIgnoreCase("N")) {
    System.out.println("voce n tem desconto");
}
    
        break;

        case 2:
            double precoPera = 10.60;
            System.out.println("a Pera custa " + df.format(precoPera) + "$");
            System.out.println("para saber se tem desconto, me diga se você e programa em PHP");
            System.out.println("responda com S/N");
            respostaString = leitoScanner.next();

            if (respostaString.equalsIgnoreCase("S") ) {
                System.out.println("Você tem desconto de 30%");
              double  percentual = 30;
                double valorDoDesconto = precoPera * (percentual / 100);
                double precoComDesconto = precoPera - valorDoDesconto;
                System.out.println(df.format(precoComDesconto));
            } else if (respostaString.equalsIgnoreCase("N")) {
                System.out.println("vc n tem desconto");
                
            }
        break;

        case 3:
            double precoBanana = 15.20;
             System.out.println("a Pera custa " + df.format(precoBanana) + "$");
            System.out.println("para saber se tem desconto, me diga se você e programa em MySQL");
            System.out.println("responda com S/N");
            respostaString = leitoScanner.next();

             if (respostaString.equalsIgnoreCase("S") ) {
                System.out.println("Você tem desconto de 40%");
              double  percentual = 40;
                double valorDoDesconto = precoBanana * (percentual / 100);
                double precoComDesconto = precoBanana - valorDoDesconto;
                System.out.println(df.format(precoComDesconto));
            } else if (respostaString.equalsIgnoreCase("N")) {
                System.out.println("vc n tem desconto");
                
            }
            break;

            case 4:
                 double precoMelancia = 25.80;
             System.out.println("a Pera custa " + df.format(precoMelancia) + "$");
            System.out.println("para saber se tem desconto, me diga se você e programa em C");
            System.out.println("responda com S/N");
            respostaString = leitoScanner.next();

             if (respostaString.equalsIgnoreCase("S") ) {
                System.out.println("Você tem desconto de 40%");
              double  percentual = 40;
                double valorDoDesconto = precoMelancia * (percentual / 100);
                double precoComDesconto = precoMelancia - valorDoDesconto;
                System.out.println(df.format(precoComDesconto));
            } else if (respostaString.equalsIgnoreCase("N")) {
                System.out.println("vc n tem desconto");
                
            }
            break;

            case 5:
                 double precoPitaia = 15.20;
             System.out.println("a Pera custa " + df.format(precoPitaia) + "$");
            System.out.println("para saber se tem desconto, me diga se você e programa em PHITON");
            System.out.println("responda com S/N");
            respostaString = leitoScanner.next();

             if (respostaString.equalsIgnoreCase("S") ) {
                System.out.println("Você tem desconto de 100%");
              double  percentual = 100;
                double valorDoDesconto = precoPitaia * (percentual / 100);
                double precoComDesconto = precoPitaia - valorDoDesconto;
                System.out.println(df.format(precoComDesconto));
            } else if (respostaString.equalsIgnoreCase("N")) {
                System.out.println("vc paga o dobrro");
                
            }
            break;

            case 6:
                System.out.println("encerrar");
                loop = 6;
}

} while (loop != 6);

leitoScanner.close();

    }
}
