package src;

public class Test {
    public static void main(String[] args) {
        
        System.out.println("POINT");
        Point p1 = new Point(1.5f, 2.5f);
        System.out.println("Point p1: " + p1); 
        
        p1.setXY(3.0f, 4.0f);
        System.out.println("p1 after setXY: " + p1); 
        
        System.out.println("\nMOVABLEPOINT");
        MovablePoint mp1 = new MovablePoint(1.0f, 2.0f, 0.5f, 0.5f);
        System.out.println("MovablePoint mp1: " + mp1); 

        System.out.println("mp1 moving...");
        mp1.move();
        System.out.println("mp1 after move 1 time: " + mp1); 

        mp1.move();
        System.out.println("mp1 after move 2 time: " + mp1); 
        
        MovablePoint mp2 = new MovablePoint(5.0f, 5.0f);
        System.out.println("mp2 (set speed): " + mp2); 
    }
}
