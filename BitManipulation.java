// import java.util.*;
public class BitManipulation{

    // fn to check whether a number is even or odd by binary representation.
    public static void oddOrEven(int n){
        int bitmask =1;
        if((n&bitmask) == 0){
            System.out.println("Even Number");
        }
        else{
            System.out.println("Odd Number");
        }
    }

    // fn to get the bit at ith index .
    public static int getIthBit(int n , int i){
        int bitmask = 1<<i;
        if((n & bitmask) ==0){
            return 0;
        }
        else{
            return 1;
        }
    }

    // fn to set the bit at ith index no matter whether the bit is 0 or 1.
    public static int setIthBit(int n , int i){
        int bitmask = 1<<i;
        return n | bitmask;
    }

    // fn to clear or convert ith bit into 0. 
    public static int clearIthBit(int n , int i){
        int bitmask = ~(1<<i);
        return n & bitmask;
    }

    // fn to update ith bit by giving a newBit , if newBit is 0 (clearBit) , if 1 (setBit).
    public static int updateIthBit(int n , int i , int newBit){
        // ****** Method-1 ***** , when we can directly use clear & set fn.

        // if(newBit == 0){
        //     return clearIthBit(n, i);
        // }
        // else{
        //     return setIthBit(n, i);
        // }

        // ****** Method-2 ******* , diving deeply in technical logic , when we can't directly use clear & set fn.

        n = clearIthBit(n, i);
        int BitMask = newBit << i;
        return n | BitMask;
    }

    // fn to clear bits in range between i and j.
    public static int clearBitsInRange(int n , int i , int j)
    {
        int a = ((~0)>>j+1);
        int b = (1>>i)-1;
        int bitmask = a|b;
        return n & bitmask;
    }

    // fn to check that number is in power of two or not.
    public static boolean isPowerOfTwo(int n){
        return (n & (n-1)) == 0;
    }

    // fn to count the number of set bits.
    public static int countSetBits(int n){
        int count =0;
        while(n>0){
            if((n&1) != 0){ // checking our LSB (Least significant bit).
                count++;
            }
            n=n>>1;
        }
        return count;
    }

    // fn to find fast exponentiation.
    public static int fastExp(int a , int n){
        int ans =1;
        while(n>0){
            if((n&1) != 0){
                ans = ans*a;
            }
            a = a*a;
            n = n>>1;
        }
        return ans;
    }
    public static void main(String args[])
    {
        // oddOrEven(6);
        // System.out.println(getIthBit(10, 3));
        // System.out.println(setIthBit(10, 3));
        // System.out.println(clearIthBit(10, 3));
        // System.out.println(updateIthBit(8,3,1));
        // System.out.println(clearBitsInRange(10,2,4));
        // System.out.println(isPowerOfTwo(32));
        // System.out.println(countSetBits(10));
        // System.out.println(fastExp(3, 5));
    }
}