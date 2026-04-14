
package javaapplication43;
public class JavaApplication43 {
    public static void main(String[] args) {
        
        Doubly d1 = new Doubly();
        
        d1.insert(10);
        d1.insert(20);
        d1.insert(40);
        d1.insert(50);
        
        d1.insertAtPosition(30, 3);
        
        d1.display();
    }
}
