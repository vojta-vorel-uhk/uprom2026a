package uprom;

import java.util.Arrays;

public class Cviko11_UlohaT6
{
    public static void main(String[] args)
    {
    }
    public static int[] swap(int[] p, int a, int b)
    {
        int[] result = new int[p.length];
        for(int i=0; i<p.length;i++)
        {
            result[i] = p[i];
        }
        int temp = result[a];
        result[a] = result[b];
        result[b] = temp;
        return result;
    }
    public static int[] swap2(int[] p, int a, int b)
    {
        int[] result = new int[p.length];
        for(int i=0; i<p.length;i++)
        {
            if(i==a)
                result[i] = p[b];
            else if(i==b)
                result[i] = p[a];
            else
                result[i] = p[i];
        }
        return result;
    }

}
