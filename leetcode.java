import java.util.*;
public class leetcode {
    public static void main(String[] args) {
        StringBuilder str =new StringBuilder("azxxzy");
        int a=str.length();
        for(int i=0;i<a;i++){
            for(int j=i+1;i<a;j++){
                if(str[i]==str[j]){
                    System.out.println(str[i]+" ");
                    break;
                }
            }
        }
    }
}
