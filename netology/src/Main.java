import java.util.HashSet;
import java.util.Scanner;
import java.util.HashMap;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Address japanAddress = new Address("Япония", "Токио");
        Address usaAddress = new Address("США", "Нью-Йорк");
        Address firstIndiaAddress = new Address("Индия", "Дели");
        Address secondIndiaAddress = new Address("Индия", "Нью-Дели");
        Address brazilAddress = new Address("Бразилия", "Сан-Паулу");
        Address southAfricaAddress = new Address("ЮАР", "Претория");
        Address firstChinaAddress = new Address("Китай", "Пекин");
        Address secondChinaAddress = new Address("Китай", "Шанхай");

        HashMap<Address, Integer> costPerAddress = new HashMap<>();
        costPerAddress.put(japanAddress, 700);
        costPerAddress.put(usaAddress, 1500);
        costPerAddress.put(firstIndiaAddress, 650);
        costPerAddress.put(secondIndiaAddress, 600);
        costPerAddress.put(brazilAddress, 1000);
        costPerAddress.put(southAfricaAddress, 600);
        costPerAddress.put(firstChinaAddress, 400);
        costPerAddress.put(secondChinaAddress, 450);

        int sum = 0;
        Set<String> countries = new HashSet<>();

        while (true) {

            System.out.println("\nЗаполнение нового заказа.");
            System.out.print("Введите страну или end: ");
            String country = scanner.nextLine();
            if (country.equalsIgnoreCase("end")) {
                System.out.println("Программа завершена!");
                return;
            }
            System.out.print("Введите город: ");
            String city = scanner.nextLine();
            Address address = new Address(country, city);
            System.out.print("Введите вес товара в кг: ");
            int weight = Integer.parseInt(scanner.nextLine());

            if (costPerAddress.get(address) != null) {
                System.out.println("Стоимость доставки составит: " +
                        (costPerAddress.get(address) * weight) + " руб.");
                sum += costPerAddress.get(address) * weight;
                System.out.println("Общая стоимость всех доставок: " + sum + " руб.");
                countries.add(country);
                System.out.println("Число уникальных стран доставки: " + countries.size());
            } else {
                System.out.println("Доставки по этому адресу нет.");
            }
        }
    }
}