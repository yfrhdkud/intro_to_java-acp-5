class Main{
    public static void main(String[] args){
        Add addition = new Add(1,2);
        Subtract subtraction = new Subtract(5,3);
        Multiply multiplication = new Multiply(2,5);
        Divide division = new Divide(2,5);

        addition.add();
        subtraction.subtract();
        multiplication.multiply();
        division.divide();
    }
}