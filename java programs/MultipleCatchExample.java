class MultipleCatchExample {
    public static void main(String[] args) {

        try {
            int[] numbers = {10, 20, 30};

            // Type mistake
            Object obj = "Hello";
            Integer value = (Integer) obj;

            int result = numbers[4] / 0;

            System.out.println(result);
            System.out.println(value);
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Invalid array index.");
        }
        catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero.");
        }
        catch (ClassCastException e) {
            System.out.println("Error: Invalid type casting.");
        }
        catch (Exception e) {
            System.out.println("Some other exception occurred.");
        }
    }
}