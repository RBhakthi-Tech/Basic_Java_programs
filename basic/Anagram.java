package basic;

import java.util.*;

public class Anagram {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    char[] a=sc.nextLine() .toCharArray();
    char[] b=sc. nextLine().toCharArray();
    Arrays.sort(a);
Arrays.sort(b);
if(Arrays.equals(a,b)){
    System.out.println("is a anagram");
}
else{
    System.out.println("not a anagram");
}
   
}
}
