public class java1 {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        System.out.println(calc.perform(1,99,"Division"));
    }

    static class Calculator {
        public double perform(int a, int b, String operation){
            switch (operation){
                case "Addition":
                    return a + b;
                case "Subtraction":
                    return a - b;
                case "Multiplication":
                    return a * b;
                case "Division":
                    if(b == 0){
                        System.out.println("Division by zero is not allowed");
                        return Double.NaN;
                    }
                    return (float) a / b;
            }
            System.out.println("Operation type required");
            return Double.NaN;
        }
    }
}
