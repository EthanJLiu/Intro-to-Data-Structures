public class MathFunction {
    public static void main(String[] args) {
        int x = multiplyRecursive(4);
        System.out.println(x);
        int y = sqrtIterative(36, 6, 6);
        System.out.println(y);
    }

    //a. Exponential Method
    public static int multiplyRecursive(int x) {
        return multiplyRecursiveHelper(x, x, 2);
    }
    private static int multiplyRecursiveHelper(int exponent, int base, int y) {
        if (exponent == 0)
            return y;
        else 
            //multiplies out x^x until it reaches the base case which returns y
            return base * multiplyRecursiveHelper(exponent-1, base, y);
    }

    //b. Square root method
    public static int sqrtIterative(int x, int low, int high) {
        if(low > high || x < 0 || low < 0 || high < 0) {
            return -1;
        }
        int lowerbound = low;
        int upperbound = high;
        while(lowerbound <= upperbound) {
            //p only defined in the while loop, so it updates with each change in upper/lower bound
            int p = lowerbound + (upperbound-lowerbound) / 2 ;
            if (p*p == x)
                return p;
            else if (p*p > x) {
                upperbound = p -1;
            } else {
                lowerbound = p + 1;
            }
        }
        return -1;
    }
}


