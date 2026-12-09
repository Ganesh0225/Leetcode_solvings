class Solution {
    public int romanToInt(String s) {
        int sum=0;
        for(int i=0;i<s.length()-1;i++){
            char ch=s.charAt(i);
            char next=s.charAt(i+1);
            if(match(ch)>=match(next)) sum+=match(ch);
            else sum-=match(ch);
        }
        sum+=match(s.charAt(s.length()-1));
        return sum;
    }
    private int match(char ch){
        return switch (ch) {
            case 'I' -> 1;
            case 'V' -> 5;
            case 'X' -> 10;
            case 'L' -> 50;
            case 'C' -> 100;
            case 'D' -> 500;
            case 'M' -> 1000;
            default -> 0;
        };
        // int I=1;
        // int V=5;
        // int X=10;
        // int L=50;
        // int C=100;
        // int D=500;
        // int M=1000;
        // if(ch=='I') return I;
        // else if(ch=='V') return V;
        // else if(ch=='X') return X;
        // else if(ch=='L') return L;
        // else if(ch=='C') return C;
        // else if(ch=='D') return D;
        // else return M;
    }
}