import java.util.Random;
import java.util.Scanner;

    public class d {
    
        public static void main(String[]args){
Scanner to = new Scanner(System.in);
Random go= new Random();

for(int i=1;i<=10;i++){
    if(i%2==0){
    System.out.println("les nombre paire est:"+i);
}else if(i%2!=0){
    System.out.println("les ombre nom  aire est :"+i);
}
};

//exerccie 2
System.out.println("entre un nombre ");
int nbr= to.nextInt();
for(int i=1;i<=nbr;i++){
    System.out.println(i+nbr);
}
//  exercice 3 
System.out.println("entre un nombre");
int nbr2= to.nextInt()
;
for(int j=0;j<=nbr2;j++){
System.out.println(j*nbr2);
}

//  EXERCCE 4

System.out.println("dkhle chi ra9m");

for(int f=0;f<10;f++){
    int bbr4= go.nextInt(100)+1;
    System.out.println(bbr4 );

}
//exercice5
int pairee=0;
int npaire=0;
int rad;
for(int k=1;k<=20;k++){
     rad= go.nextInt(100)+1;
    if (rad%2==0) {
        pairee++;
        System.out.println("nbr paire"+rad+" "+"l3addd dyal"+pairee);
        
        
    }else {
        npaire++;
        System.out.print("nombre nom paire"+rad+" "+npaire);
    }
}
//ercice 6
int nbrdmohawalat=0;
int cup;
int unbr;
do{
    cup = go.nextInt(100)+1;

System.out.println("entre un  nombre");
 unbr= to.nextInt();
if(cup>unbr){
    System.out.println("rak b3id");

}else if(cup<unbr){
    System.out.println("rak lt7t ");

}else{
    System.out.print("rb7ti"+unbr+cup);
    
}
nbrdmohawalat++;

}while(cup!=unbr){
    System.out.println(nbrdmohawalat);
}

int[] list=new int[6];


int cod;
for(int l=0;l<=list.length;l++){
do{
    cod= go.nextInt(9);
    boolean  existe; 
}
}

}

         
    } 
