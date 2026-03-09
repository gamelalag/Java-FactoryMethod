public class FactoryPatternDemo {
    static void main(String[] args) {
        ShapeFactory  shapeFactory = new ShapeFactory();
        Shape shape1 = shapeFactory.getShape("Circle");
        if(shape1!=null){
            shape1.draw();
        }
        Shape shape2 = shapeFactory.getShape("Square");
        if(shape2!=null){
            shape2.draw();
        }
        Shape shape3 = shapeFactory.getShape("Rectangle");
        if(shape3!=null){
            shape3.draw();
        }
    }
}
