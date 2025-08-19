1) Print 1 to 100 without using any numerical value

public class PrintNumbers {
    public static void main(String[] args) {
        final int one = 'A'/'A';
        final int hundred = 'd';
        for(int i=one;i<=hundred;i++){
            System.out.println(i);
        }
    }
}


2) Factorial with recursion and without recursion

public class Factorial {
    static int factRec(final int n){
        if(n==0) return 1;
        return n*factRec(n-1);
    }
    static int factIter(final int n){
        int res=1;
        for(int i=1;i<=n;i++) res*=i;
        return res;
    }
    public static void main(String[] args) {
        final int n=5;
        System.out.println(factRec(n));
        System.out.println(factIter(n));
    }
}


3) Remove all occurrences of a given character from input String

public class RemoveChar {
    public static void main(String[] args) {
        final String s="programming";
        final char c='m';
        final String result=s.replaceAll(String.valueOf(c),"");
        System.out.println(result);
    }
}


4) Count number of words in a String

public class WordCount {
    public static void main(String[] args) {
        final String s="Java is powerful and simple";
        final String[] words=s.trim().split("\\s+");
        System.out.println(words.length);
    }
}


5) Swap First and Last Element of an array

public class SwapArray {
    public static void main(String[] args) {
        final int[] arr={1,2,3,4,5};
        final int temp=arr[0];
        arr[0]=arr[arr.length-1];
        arr[arr.length-1]=temp;
        for(final int i:arr) System.out.print(i+" ");
    }
}