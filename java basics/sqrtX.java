public class sqrtX {

    public int mySqrt(int x) {
        if (x == 0 || x == 1) return x;

        int low = 1, high = x, ans = 0;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (mid <= x / mid) {
                ans = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return ans;
    }
   
    public static void main(String[] args) {
        sqrtX sol = new sqrtX();

       
        int input1 = 4;
        System.out.println("Input: " + input1 + " | Output: " + sol.mySqrt(input1));

      
        int input2 = 8;
        System.out.println("Input: " + input2 + " | Output: " + sol.mySqrt(input2));
        
        
        int input3 = 2147395599;
        System.out.println("Input: " + input3 + " | Output: " + sol.mySqrt(input3));
    }
}