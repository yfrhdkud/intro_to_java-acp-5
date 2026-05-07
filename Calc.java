class Add{
    int num1;
    int num2;

    Add(int num1, int num2){
        this.num1 = num1;
        this.num2 = num2;
    }

    void add(){
        System.out.println(num1 + num2);
    }
}

class Subtract extends Add{
    Subtract(int num1, int num2){
        super(num1, num2);
    }

    void subtract(){
        System.out.println(num1 - num2);
    }
}

class Multiply extends Add{
    Multiply(int num1, int num2){
        super(num1, num2);
    }

    void multiply(){
        System.out.println(num1 * num2);
    }
}

class Divide extends Add{
    Divide(int num1, int num2){
        super(num1, num2);
    }

    void divide(){
        System.out.println(num1 / num2);
    }
}