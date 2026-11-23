package uprom;

import java.util.Scanner;

public class Cviko09_Uloha06
{
    public static void main(String[] args)
    {
        double[] correctValues = {5.77, 98.596, 87.8, 8.05, 7.882, 70.15};
        double tolerance = 0.001;
        Scanner scanner = new Scanner(System.in);
        double guess = scanner.nextDouble();
        // TODO 2: System.out.println(isHit(...));
    }

    public static boolean isHit(
            double[] values,
            double guess,
            double tolerance){
        for (int i=0; i <values.length; i++){
            double diff =  values[i] - guess;
            if( diff < tolerance && diff >0 ){
                return true;
            }
            if( diff > -tolerance && diff <0 ){
                return true;
            }
        }
        return false;
    }

    public static boolean isHit2(
            double[] values,
            double guess,
            double tolerance){
        for (int i=0; i <values.length; i++){
            double diff =  values[i] - guess;
            if( diff < tolerance && diff > -tolerance ){
                return true;
            }
        }
        return false;
    }


    public static boolean isHit3(
            double[] values,
            double guess,
            double tolerance){
        for (int i=0; i <values.length; i++){
            double diff = Math.abs(values[i] - guess);
            if( diff < tolerance){
                return true;
            }
        }
        return false;
    }
    // TODO 1:
    //  Doplň metodu isHit, která zjistí, zda se uživatel trefil do některé
    //  správné hodnoty (s danou maximální odchylkou)
}
