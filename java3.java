public class java3 {
    public static void main(String[] args) {
        generateNumbers(6);
    }
    static void generateNumbers(int a){
        if(a % 2 == 0){
            a -= 1;
        }
        int i = 1;
        while(a>0){
            if(i % 2 != 0){
                System.out.print(i+" ");
                i++;
                a--;
            }
            i++;
        }
    }
}
