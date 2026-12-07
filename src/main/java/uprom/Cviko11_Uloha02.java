package uprom;

import java.io.FileNotFoundException;

public class Cviko11_Uloha02
{
    public static void main(String[] args) throws FileNotFoundException
    {
        // TODO (opakování):
        //  Doplň kód, který:
        //   - založí dvě pole typu int[], každé o délce 5
        //   - použije tato pole jako vstup do metody concat (ze třídy Cviko10_Uloha00)
        //     a vypíše délku pole, které se vrátilo jako výstup

        int[] a = {11,22,33,44,1089};
        int[] b = new int[5];
        int[] c = Cviko10_Uloha00.concat(a,b);
        System.out.println(c.length);

    }
}
