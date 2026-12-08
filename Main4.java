import java.util.Scanner;
public class Main4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int arr[]={10,20,30,40,50};
        System.out.println("enter element to search:");
        int search=sc.nextInt();
        boolean found=false;

        for(int i=0;i<arr.length;i++){
            if(arr[i]==search){
                found=true;
                System.out.println("element found in index:"+i);
                break;
            }
            

        }
        if(found==false){
            System.out.println("element not found in index");
        }   
     }
    
}
