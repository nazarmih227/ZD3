import java.util.ArrayList;
import java.util.List;

public class zd2 {
    public static void main(String[] args) {

        List<String> animal = new ArrayList<>();
        animal.add("Шиншилла");
        animal.add("Крокодил");
        animal.add("Лев");
        animal.add("Медведь");
        animal.add("Слон");
        List<String> rasp = new ArrayList<>();
        int[] order = {1, 4, 0, 2, 3};
        rasp.add("9:00");
        rasp.add("10:00");
        rasp.add("11:00");
        rasp.add("12:00");
        rasp.add("13:00");
        System.out.println("Сегодня в зоопарке можно увидеть кормления " + animal.size() + " животных.");
        for(int i = 0; i < animal.size(); i++){
            System.out.println(animal.get(i));
        }
        System.out.println("Расписание кормлений:");
        for(int i = 0; i < order.length; i++){
            System.out.println("В " + rasp.get(i) + " - " + animal.get(order[i]));
        }
    }
}