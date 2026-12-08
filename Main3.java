public class Main3 {
    public static void main(String[] args) {
        int arr[]={20,37,46,87,76};
        int even=0;
        int odd=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                even++;
            }
            else{
                odd++;

            }
        }
        System.out.println("count of even:"+even);
        System.out.println("count of odd:"+odd);

    }
    
}
