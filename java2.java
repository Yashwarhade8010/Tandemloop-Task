public class java2 {
    public static void main(String[] args) {
        generateNumbers(10);
    }

    static void generateNumbers(int a){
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
