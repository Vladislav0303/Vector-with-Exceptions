import java.util.Scanner;
import java.util.Vector;

public class MyVector {
    Vector<Integer> vector = new Vector<>();
    Scanner sc = new Scanner(System.in);
    public void add_El() {
    Scanner sc = new Scanner(System.in);
    int c = 0;
    while (c < 10) {
        System.out.println("Введіть значення: ");
        int enter = sc.nextInt();
        vector.add(enter);
        System.out.println(vector);
        c++;
    }
}
    public void add_In_The_End() {
        System.out.println("Введіть значення яке хочете записати в кінець вектора: ");
        int enter1 = sc.nextInt();
        vector.add(enter1);
        System.out.println(vector);
    }
    public void add_In_Between() {
        System.out.println("Введіть значення яке хочете записати в середину вектора");
        int enter2 = sc.nextInt();
        vector.add(5, enter2);
        System.out.println(vector);
    }
    public void add_In_Start() {
        System.out.println("Введіть значення яке хочете записати в початок вектора");
        int enter3 = sc.nextInt();
        vector.addFirst(enter3);
        System.out.println(vector);
    }
    public void get() {
        System.out.println("Введіть індекс елемента який хочете отримати: ");
        int enter4 = sc.nextInt();
        System.out.println(vector.get(enter4));
    }
    public void delete_el_for_index() {
        System.out.println("Введіть індекс за яким хочете видалити елемент вектора: ");
        int enter5 = sc.nextInt();
        if(enter5 > vector.size() || enter5 < 0) {
            throw new MyExceptions("Помилка, не вірно вказано індекс");
        }
        vector.remove(enter5);
        System.out.println(vector);
    }
}
