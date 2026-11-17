package day12;

public class Sum {
    public int getSum(int a, int b) {
        while (b != 0) {
            int nextbit = (a & b) << 1;
            a = a ^ b;
            b = nextbit;
        }
        return a;
    }
        
    }
