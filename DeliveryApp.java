import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DeliveryApp {
    private static final Scanner scanner = new Scanner(System.in);
    private static List<Parcel> allParcels = new ArrayList<>();
    private static List<Trackable> trackableItems = new ArrayList<>();

    private static ParcelBox<StandardParcel> standardBox = new ParcelBox<>(20);
    private static ParcelBox<FragileParcel> fragileBox = new ParcelBox<>(20);
    private static ParcelBox<PerishableParcel> perishableBox = new ParcelBox<>(20);

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            showMenu();
            int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    addParcel();
                    break;
                case 2:
                    sendParcels();
                    break;
                case 3:
                    calculateCosts();
                    break;
                case 4:
                    trackParcels();
                    break;
                case 5:
                    showBoxContent();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Неверный выбор.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("Выберите действие:");
        System.out.println("1 — Добавить посылку");
        System.out.println("2 — Отправить все посылки");
        System.out.println("3 — Посчитать стоимость доставки");
        System.out.println("4 — Изменить место доставки");
        System.out.println("5 — Показать содержимое коробки");
        System.out.println("0 — Завершить");
    }

    // реализуйте методы ниже

    private static void addParcel() {
        // Подсказка: спросите тип посылки и необходимые поля, создайте объект и добавьте в allParcels
        System.out.println("Выберите тип посылки:");
        System.out.println("1 — СТАНДАРТНАЯ");
        System.out.println("2 — ХРУПКАЯ");
        System.out.println("3 — СКОРОПОРТЯЩАЯСЯ");


        int typeOfParcel = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Введите описание:");

        String description = scanner.nextLine();
        System.out.println("Введите вес посылки:");

        int weight = scanner.nextInt();
        System.out.println("Введите адрес доставки:");
        scanner.nextLine();
        String deliveryAddress = scanner.nextLine();

        System.out.println("Введите день доставки:");
        int sendDay = scanner.nextInt();
        Parcel parcel = null;
        switch (typeOfParcel) {
            case 1 -> {
                StandardParcel p = new StandardParcel(description, weight, deliveryAddress, sendDay);
                standardBox.addParcel(p);
                parcel = p;
            }
            case 2 -> {FragileParcel p = new FragileParcel(description, weight, deliveryAddress, sendDay);
                fragileBox.addParcel(p);
                parcel = p;
            }
            case 3 -> {
                System.out.print("Срок (дней): ");
                scanner.nextLine();
                int timeToLive = Integer.parseInt(scanner.nextLine());
                PerishableParcel p = new PerishableParcel(description, weight, deliveryAddress, sendDay, timeToLive);
                perishableBox.addParcel(p);
                parcel = p;
        }
    }
        if (parcel != null) {
            allParcels.add(parcel);
            if (parcel instanceof Trackable) {
                trackableItems.add((Trackable) parcel);
            }
            System.out.println("Посылка успешно добавлена!");
        }
    }

    private static void sendParcels() {
        // Пройти по allParcels, вызвать packageItem() и deliver()
            if (!allParcels.isEmpty()){
                for (Parcel item : allParcels) {
                    item.packageItem();
                    System.out.println("Посылка " + item + " отправлена");
                    item.deliver();
                    System.out.println();
                }
            }else System.out.println("Список посылок пуст!");
    }

    private static void trackParcels() {
        if (trackableItems.isEmpty()) {
            System.out.println("Нет посылок для отслеживания.");
            return;
        }
        scanner.nextLine();
        System.out.print("Введите новое местоположение: ");
        String newLocation = scanner.nextLine();
        for (Trackable item : trackableItems) {
            item.reportStatus(newLocation);
        }
    }

        private static void calculateCosts() {
        // Посчитать общую стоимость всех доставок и вывести на экран
            int totalCost = 0;
        // Проходим циклом по всем объектам
            for (Parcel item : allParcels) {
                totalCost += item.calculateDeliveryCost();
            }
            System.out.println("Общая стоимость всех посылок: " + totalCost);
    }

    private static void showBoxContent() {

        System.out.println("Какую коробку проверить? 1-Стандарт, 2-Хрупкая, 3-Скоропортящаяся");
        scanner.nextLine();
        int type = scanner.nextInt();

        switch (type) {
            case 1 -> printList(standardBox);
            case 2 -> printList(fragileBox);
            case 3 -> printList(perishableBox);
            default -> System.out.println("Неверный выбор.");
        }
    }

    // Вспомогательный метод для печати содержимого любой коробки
    private static <T extends Parcel> void printList(ParcelBox<T> box) {
        var parcels = box.getAllParcels();
        if (parcels.isEmpty()) {
            System.out.println("Коробка пуста.");
        } else {
            System.out.println("Содержимое коробки:");
            for (T p : box.getAllParcels()) {
                System.out.println("Описание: " + p.description + " Вес: " + p.weight);
            }
        }
    }
}
