import java.util.Scanner;
public class searching_technique{
    public static void binary_search(int[] arr,int t){
        int l=0;
        int h=arr.length-1;
        while(l<=h){
            int mid=(l+h)/2;
            if(arr[mid]==t) {
                System.out.print("The Element is Persent at the index of :"+mid);
                break;
            }
            else if(t<arr[mid]) h=mid-1;
            else l=mid+1;
        }
        System.out.println("The element is found at tha -1 index");
    }
    public static void linear_search(int[] arr,int t){
         boolean found=false;
            for(int i=0;i<arr.length;i++){
                if(arr[i]==t) {
                    System.out.print("Element is found at the index of "+i);
                    found=true;
                    break;
                }
          }
        if(!found){
            System.out.print("Element is found at the index of -1");
    }
}
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
         System.out.println("1.Binary Search");
        System.out.println("2.Linear Seaech");
        System.out.print("choose the searching technique:");
        int choice=sc.nextInt();
        switch(choice){
            case 1:
                System.out.println("You Choose the Binary search");
                System.out.print("Enter The size of array:");
                int n=sc.nextInt();
                int[] arr=new int[n];
                System.out.println("Enter the sorted Array:");
                for(int i=0;i<n;i++){
                    System.out.print("Enter The "+(i+1)+" Element :");
                    arr[i]=sc.nextInt();
                }
                System.out.print("Enter The Element too find :");
                int s=sc.nextInt();
                binary_search(arr,s);
            break;
            case 2:
                System.out.println("You Choose the Linear  search");
                System.out.print("Enter The size of array:");
                  int l=sc.nextInt();
                int[] brr=new int[l];
                System.out.println("Enter the  Array:");
                for(int i=0;i<l;i++){
                    System.out.print("Enter The "+(i+1)+" Element :");
                    brr[i]=sc.nextInt();
                }
                 System.out.print("Enter The Element too find :");
                int t=sc.nextInt();
                linear_search(brr,t);
            break;
            default:
                System.out.println("Invalid choise!!!");
        }
}
}
