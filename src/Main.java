public class Main {

    static void main() {
        Coffee coffee= new simpleCoffee();
        Coffee coffeWithMilk= new MilkDecorator(coffee);
        Coffee coffeWithChocolate= new ChocolateDecorator(coffee);


        System.out.println(coffee.prepare());
        System.out.println(coffeWithMilk.prepare());
        System.out.println(coffeWithChocolate.prepare());
    }




}
