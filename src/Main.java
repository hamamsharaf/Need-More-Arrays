import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int t=in.nextInt();
        while (t-->0){
            int n=in.nextInt();
            int[]arr=new int[n];
            int gropes=1;
           // List<Integer>list=new ArrayList<>();
            for(int i=0;i<n;i++){
                arr[i]=in.nextInt();
              //  list.add(arr[i]);
            }
            for(int i=0;i<n-1;i++){
                if(arr[i]+1>=arr[i+1]){
                    arr[i+1]=arr[i];
                }else gropes++;
            }
            System.out.println(gropes);
        }

    }

    }