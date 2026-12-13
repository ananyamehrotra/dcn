import java.util.*;
class hamming1{
        static int parityCount(int x){
                int r=0;
                while((1<<r)<x+r+1)r++;
                return r;
        }
        static boolean isPowerOfTwo(int x){
                return (x&(x-1))==0;
        }
        static int[] encode(String data){
                int m=data.length();
                int r=parityCount(m);
                int n=m+r;
                int[] code=new int[n+1];

                int d=0;
                for(int pos=1;pos<=n;pos++)
                        if(!isPowerOfTwo(pos))code[pos]=data.charAt(d++)-'0';
                for(int i=0;i<r;i++){
                        int p=1<<i;
                        int parity=0;
                        for(int pos=1;pos<=n;pos++)
                                if((pos&p)!=0&&pos!=p)parity^=code[pos];
                        code[p]=parity;
                }
                return code;
        }
        static int syndrome(int[] code, int n){
                int syn=0;
                for(int p=1;p<=n;p<<=1){
                        int parity=0;
                        for(int pos=1;pos<=n;pos++){
                                if((pos&p)!=0)parity^=code[pos];
                        }
                        if(parity!=0)syn+=p;
                }
                return syn;
        }
        static String toStr(int[] code){
                StringBuilder sb=new StringBuilder();
                for(int i=1;i<code.length;i++)sb.append(code[i]);
                return sb.toString();
        }
        public static void main(String[] args){
                Scanner sc=new Scanner(System.in);
        System.out.print("Enter the data bits (binary): ");
 String data = sc.next();
        if (!data.matches("[01]+")) {
            System.out.println("Invalid input: enter only 0s and 1s.");
            return;
        }

        // ---------- Sender ----------
        int[] code = encode(data);
        int n = code.length - 1;
        System.out.println("Data bits          : " + data.length());
        System.out.println("Parity bits needed : " + parityCount(data.length()));
        System.out.println("Hamming codeword   : " + toStr(code));

        // ---------- Receiver ----------
        System.out.print("\nEnter the received codeword (" + n + " bits) or 'same': ");
        String rec = sc.next();
        if (rec.equalsIgnoreCase("same")) rec = toStr(code);
        if (!rec.matches("[01]+") || rec.length() != n) {
            System.out.println("Invalid received codeword: it must be " + n + " bits.");
            return;
        }

        int[] received = new int[n + 1];
        for (int i = 1; i <= n; i++) received[i] = rec.charAt(i - 1) - '0';

        int syn = syndrome(received, n);
        if (syn == 0) {
            System.out.println("Syndrome = 0. No error detected.");
        } else {
            System.out.println("Syndrome = " + syn + ". Error detected at bit position " + syn + ".");
            received[syn] ^= 1;                // flip the erroneous bit
            System.out.println("Corrected codeword : " + toStr(received));
        }

        // extract the data bits from the (corrected) codeword
        StringBuilder out = new StringBuilder();
        for (int pos = 1; pos <= n; pos++) {
            if (!isPowerOfTwo(pos)) out.append(received[pos]);
        }
        System.out.println("Data bits          : " + out);
        sc.close();
    }}
