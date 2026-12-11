public class ChocolateDecorator extends CoffeeDecorator{

    public ChocolateDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String prepare() {
        return super.prepare() + " with chocolate";
    }

}
