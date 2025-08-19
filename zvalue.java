import java.util.*;
public class zvalue{
    public static void main(String[] args) {
        int temp = 0;
        int x1 = 0;
        int x2 = 0;
        for(int i=0;i<=4;i++){
            for(int j=0;j<=4;j++){
            int z=(3*i)+(2*j);
            if(i+j<=4){
                if(z>temp){
                    temp=z;
                    x1=i;
                    x2=j;
                }
            }
            
        }
    }
    System.out.println("z :"+temp);
    System.out.println("x1 :"+x1);
    System.out.println("x2 :"+x2);
    }
}