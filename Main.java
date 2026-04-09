import java.util.InputMismatchException;
import java.util.Vector;

public class Main {
    public static void main(String[] args) {
        Vector<Integer> vector = new Vector<>();
        MyVector vector1 = new MyVector();
        try {
            vector1.add_El();
        vector1.add_In_The_End();
        vector1.add_In_Between();
        vector1.add_In_Start();
        vector1.get();
        vector1.delete_el_for_index();
        System.out.println("Capacity: " + vector.capacity());
        System.out.println("Size: " + vector.size());
        System.out.println("Чищення всього вектора");
        vector.clear();
    } catch (InputMismatchException e) {
            System.out.println("Ви ввели не вірне значення");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Помилка, не вірно вказано індекс");
        }
    }
}
