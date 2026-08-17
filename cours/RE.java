import java.util.Scanner;
import java.util.Random;
public class RE {
public static void main(String[] args){
    int price;
    int quantite;
    String l3omla;
    String produit;
    double totale;

    Scanner sa= new Scanner(System.in);
        System.out.print("entre le bnom de produit ");
       produit= sa.nextLine();

       System.out.print("le qantutite deproduit");
       quantite=sa.nextInt();

       System.out.print("entre le pricede proudit");
       price= sa.nextInt();

       System.out.print(" dh wla $");
       l3omla= sa.next();
          totale= price*quantite;
       
       System.out.println("___________________________________________________");
       System.out.println("produit li khditi :"+" "+produit);
       System.out.println("quantite li khditi hiya :"+" "+ quantite);
       System.out.println(" l3omla li khtariti hiya)"+ l3omla);

       System.out.println("__________________________________________________");
       System.out.println("idan lmjmo3 dyal hadchi  howa : "+" "+ totale+l3omla);
    


    Random tes= new Random();
    
String[] alwan= {"zre9","hmar","khel","abyad"};

int index= tes.nextInt(alwan.length);
   System.out.println("lon dyalk  howa "+" "+alwan[index]);
   String[] names= {"abdo", "sami", "sara","samar"};
 int indexx= tes.nextInt(names.length);
System.out.println("olissm ll3ahcwai li  ghyji m3ak howa "+" "+ names[indexx]); 

System.out.println("ila jaw fik  3 dlar9am bhal bhal maghatkhlss walo");
int ra9m1= tes.nextInt(9)+2;
int ra9m2 = tes.nextInt(9)+2;
int ra9m3 = tes.nextInt(9)+2;
int ra9m4 = tes.nextInt(9)+2;
System.out.println(ra9m1+"|"+ra9m2+"|"+ra9m3+"|"+ra9m4);
if(ra9m1==ra9m2&&ra9m2== ra9m3&&ra9m3==ra9m4)
System.out.println("mabrouk makhatkhlsss walo");
else{
   System.out.println(   "9frtiha lmokh khatkhlsss");
}




System.out.println("il ajbti lmode pass shhih ndiro m3ak lmzn onkhhlsso fblasstk");
int password= tes.nextInt(10);

int nombre=0;
int tkhmin;
do{System.out.println("dkhl lkod ");
 tkhmin= sa.nextInt();
nombre++;
if(tkhmin>password){
       System.out.println("lkod dyalk kbir");
    ;
}else if(tkhmin<password)
{    System.out.println("tkhmin<password");
}else{
    System.out.println("lcod shih"+ tkhmin);

}
     


    
}while (tkhmin !=password);
    System.out.print(tkhmin+" "+nombre+" " +password);


    String[]name={"sara","abdo","youssef"};
    for(name:names)

  sa.close();
}};