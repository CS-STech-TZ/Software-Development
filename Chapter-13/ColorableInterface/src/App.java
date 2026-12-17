public class App {
    public static void main(String[] args) {
        
        GeometricObject[] geoObjectArray = {
            new Triangle(),
            new Triangle(1.5, 2.6, 3),
            new Triangle(),
            new Triangle(5, 10, 14, "orange", false),
            new Triangle(39.1, 57.9, 83.2, "green", true)
        };

        for (GeometricObject object: geoObjectArray) {
            System.out.print("Area: " + object.getArea());
            
            if ((Triangle)object instanceof Colorable) {
                System.out.print(" How to color: "); 
                ((Triangle)object).howToColor();
            }
                
        }
    }
}
