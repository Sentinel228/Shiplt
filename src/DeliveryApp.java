import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;

public class DeliveryApp {

    private static final Scanner scanner = new Scanner(System.in);
    private static List<Parcel> allParcels = new ArrayList<>();
    private static List<FragileParcel> trackerParcels = new ArrayList<>();

    private static ParcelBox<StandardParcel> standardBox = new ParcelBox<>(15);
    private static ParcelBox<FragileParcel> fragileBox = new ParcelBox<>(28);
    private static ParcelBox<PerishableParcel> perishableBox = new ParcelBox<>(37);

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            showMenu();
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    addParcel();
                    break;
                case 2:
                    sendParcels();
                    break;
                case 3:
                    calculateCosts(allParcels);
                    break;
                case 4:
                    getLocation();
                    break;
                case 5:
                    getBoxParcels();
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
        System.out.println("4 - Вывести информацию трекинга посылок");
        System.out.println("5 - Показать содержимое коробки.");
        System.out.println("0 — Завершить");
    }

    // реализуйте методы ниже

    private static void addParcel() {
        // Подсказка: спросите тип посылки и необходимые поля, создайте объект и добавьте в allParcels
        System.out.println("Выберите тип посылки");
        System.out.println("1 - Стандартная");
        System.out.println("2 - Хрупкая");
        System.out.println("3 - Скоропортящаяся");
        int command = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Введите краткое описание: ");
        String description = scanner.nextLine();
        System.out.println("Введите вес посылки: ");
        int weight = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Введите адрес доставки: ");
        String deliveryAddress = scanner.nextLine();
        System.out.println("Введите дату отправки: ");
        int sendDay = scanner.nextInt();
        scanner.nextLine();

        switch(command){
            case 1:
                StandardParcel newStandardParcel = new StandardParcel(description, weight, deliveryAddress, sendDay, 2);
                if (standardBox.addParcel(newStandardParcel)){
                    allParcels.add(newStandardParcel);
                }
                break;
            case 2:
                FragileParcel newFragileParcel = new FragileParcel(description, weight, deliveryAddress, sendDay, 3);
                if (fragileBox.addParcel(newFragileParcel)){
                    allParcels.add(newFragileParcel);
                    trackerParcels.add(newFragileParcel);
                }
                break;
            case 3:
                System.out.println("Введите срок годности посылки (Количество дней): ");
                int timeToLive = scanner.nextInt();
                scanner.nextLine();
                PerishableParcel newPerishableParcel = new PerishableParcel(description, weight, deliveryAddress,
                        sendDay,   timeToLive, 4);
                if (perishableBox.addParcel(newPerishableParcel)){
                    allParcels.add(newPerishableParcel);
                }
                break;
        }
    }

    private static void sendParcels() {
        // Пройти по allParcels, вызвать packageItem() и deliver()
        for (Parcel parcel : allParcels){
            parcel.packageItem();
            parcel.deliver();
        }
    }

    public static int calculateCosts(List<Parcel> allParcels) {
        // Посчитать общую стоимость всех доставок и вывести на экран
        int sum = 0;
        for (Parcel parcel : allParcels){
            sum+=parcel.calculateDeliveryCost();
        }
        return sum;
    }

    private static void getLocation(){
        for (FragileParcel parcel: trackerParcels){
            System.out.println("Введите новое местоположение для посылки " + parcel.description + ": ");
            String newLocation = scanner.nextLine();
            parcel.reportStatus(newLocation);
        }
    }

    private static void getBoxParcels(){
        System.out.println("Выберите коробку:");
        System.out.println("1 - Стандартная");
        System.out.println("2 - Хрупкая");
        System.out.println("3 - Скоропортящаяся");
        int command = scanner.nextInt();
        scanner.nextLine();
        switch(command){
            case 1:
                standardBox.getAllParcels();
                break;
            case 2:
                fragileBox.getAllParcels();
                break;
            case 3:
                perishableBox.getAllParcels();
                break;
        }
    }
}

