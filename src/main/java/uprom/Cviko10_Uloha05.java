package uprom;

public class Cviko10_Uloha05
{
    public static void main(String[] args)
    {
        String[] texts = new String[1_000_000];
    }

    // TODO:
    //  Doplň metodu, která vloží nový řetězec na danou pozici v kolekci
    public static void insert(
            String[] texts,
            String text,
            int index) {
        int count = Cviko10_Uloha04.count(texts);
        if(index > count)
            return;
        for(int i=count-1; i>=index; i--){
            texts[i+1] = texts[i];
        }
        texts[index] = text;
    }
}
