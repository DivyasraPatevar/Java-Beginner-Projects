class ExceptionProperties {
    public static void main(String[] args) {

        try {
            int result = 10 / 0;
        }
        catch (ArithmeticException e) {

            System.out.println("Message: " + e.getMessage());
            System.out.println("Details: " + e.toString());

            e.printStackTrace();
        }
    }
}