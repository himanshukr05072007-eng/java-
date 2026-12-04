import java.util.Scanner ;
public class arrays {

    public static void main() {
        // int arr[] = new int[5];
        // //init
        // int brr[] = {1,2,3,4,5};

        //int n = 3;

        // for(int index = 0; index < n; index++) {
        //    System.out.println(brr[index]);
        
        // }
        // System.out.println(brr[2]);
        // System.out.println(brr.length);
        // System.out.println(brr[0]);

        // int n = brr.length;

        // for(int val: brr) {
        //     System.out.println(val);
        // }

        // int arr[] = new int[5];

        // Scanner sc = new Scanner(System.in);
        // int n = arr.length;
        // sc.nextInt();

        // for(int index = 0; index < n; index++) {
        //    System.out.println(index);
        //     arr[index] = sc.nextInt();
        // }

        //print

        // for(int val: arr) {
        //     System.out.println(val);
        // }
        

       // int arr[] = new int[5];
        // //init
        // int brr[] = {1,2,3,4,5};

        //int n = 3;

        // for(int index = 0; index < n; index++) {
        //    System.out.println(brr[index]);
        
        // }
        // System.out.println(brr[2]);
        // System.out.println(brr.length);
        // System.out.println(brr[0]);

        // int n = brr.length;

        // for(int val: brr) {
        //     System.out.println(val);
        // }


        //print

        // int arr[]= {10,49,39,75,38};
        // int sum = 0;
        // int n = arr.length;


        // for(int i =0; i<n;i++){
        //     int value = arr[i];
        //     sum = sum + value;
        // }

        // //now is ready for print

        // System.out.println(sum);

        // int arr[] = {10,49,39,75,38};
        // int ans =1;
        // int n = arr.length;

        // for(int i =0; i<n;i++){
        //     int value = arr[i];
        //     ans = ans * value;
        // }

        // // now its ready for print

        // System.out.println(ans);


        //find the largest number in the array

        // int arr[] = {10,49,39,75,38};
        // int n = arr.length;
        // int max = arr[0];

        // //compare the max with the other elements of the array
        // for(int i = 0; i < n; i++) {
        //     if(arr[i] > max) {

        //         //update the max
        //         max = arr[i];
                
        //     }
        // }

        int arr[]= {10,49,39,75,38};
        int n = arr.length;
        int min = arr[0];


        for(int i =0;i<n;i++){

            if(arr[i]<min ){

                //update min value

                min = arr[i];
            }
        }
        System.out.println(min);


        
    }
}
