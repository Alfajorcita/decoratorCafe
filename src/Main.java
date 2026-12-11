public class Main {

    static void main() {
        Coffee coffee= new simpleCoffee();
        Coffee coffeWithMilk= new MilkDecorator(coffee);
        Coffee coffeWithChocolate= new ChocolateDecorator(coffee);


        System.out.println(coffee.prepare());
        System.out.println(coffeWithMilk.prepare());
        System.out.println(coffeWithChocolate.prepare());

        System.out.println("New order: " + "1 " + coffee.prepare() + " 3 " + coffeWithChocolate.prepare() + " 2 " + coffeWithMilk.prepare());
    }




}
