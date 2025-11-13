import java.util.Locale;
import java.util.Scanner;

public class CalculadoraIMC {
    
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        float peso,altura,imc;

        Locale.setDefault(Locale.forLanguageTag("pt-BR"));

        System.out.println("Bem-vindo a calculadora IMC");
        System.out.println("Digte seu peso : ");
        peso = in.nextFloat();
        System.out.println("Digite sua altura em Metros : ");
        altura = in.nextFloat();

        imc = peso/(altura*altura);

        if(imc <18.5){
            System.out.println("Magreza");
        }else if (imc <24.9){
            System.out.println("Normal");
        }else if(imc <29.9){
            System.out.println("Sobrepeso");
        }else if(imc <39.9){
            System.out.println("Obesidade");
        }else{
            System.out.println("Obesidade grave");
        }
        System.out.println("Seu IMC : "+imc);
    }
}
