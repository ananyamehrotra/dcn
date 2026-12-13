import java.util.*;
class crc{
        static final String GENERATOR="10001000000100001";

        public static String mod2div(String dividend, String divisor){
                char[] d=dividend.toCharArray();
                int g=divisor.length();
                for(int i=0;i<=d.length-g;i++){
                        if(d[i]=='1'){
                                for(int j=0;j<g;j++){
                                        d[i+j]=(d[i+j]==divisor.charAt(j))?'0':'1';
                                }
                        }
                }
                return new String(d).substring(d.length-(g-1));
        }
        public static void main(String[] args){
                Scanner sc=new Scanner(System.in);
                int r=GENERATOR.length()-1;
                System.out.println("enter the bit:");
                String div=sc.next();
                if(!div.matches("[01]+")){
                        System.out.println("invalid");
                        return;}
                String padded=div+"0".repeat(r);
                String c=mod2div(padded,GENERATOR);
                String codeword=div+c;
                System.out.println("Generator polynomial : " + GENERATOR);
        System.out.println("CRC (16 bits)        : " + c);
        System.out.println("Transmitted codeword : " + codeword);
                System.out.print("\nEnter the received codeword (or type 'same' to use the transmitted one): ");
        String received = sc.next();
        if (received.equalsIgnoreCase("same")) received = codeword;
        if (!received.matches("[01]+") || received.length() <= r) {
            System.out.println("Invalid received codeword.");
            return;
        }

        String rem = mod2div(received, GENERATOR);
        System.out.println("Remainder at receiver: " + rem);
        if (rem.contains("1")) {
            System.out.println("Result: ERROR detected in the received data.");
        } else {
            System.out.println("Result: No error. Data received correctly: "
                               + received.substring(0, received.length() - r));
        }
        sc.close();
    }
}
