public class MilkDecorator extends CoffeeDecorator{

    public MilkDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String prepare() {
        return super.prepare() + " with milk";
    }

}
