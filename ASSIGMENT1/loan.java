public class loan {
    public static void main(String[] args) {
        int P = 1200000;     
        int annualRate = 0.12;  
        double r = annualRate / 12;  
        int n = 5 * 12; 

        double payment = (P * r) / (1 - Math.pow(1 + r, -n));

        System.out.print("payment="+ payment);
    }
}
