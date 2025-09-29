public class Palindrome {

    public static boolean checkPalindrome(int arr[]){
        int i = 0;
        int j = arr.length-1;

        while(i <= j){
            if(arr[i] != arr[j]){
                return false;
            }else{
                i++;
                j--;
            }
        }
        return true;
    }
    public static void main(String args[]){
        int arr[] = {1,2,2,1};
        int arr1[] = {-1,2,3,3,2,-1};
        int arr2[] = {1};
        System.out.println(checkPalindrome(arr));
        System.out.println(checkPalindrome(arr1)); 
        System.out.println(checkPalindrome(arr2));
    }
}
