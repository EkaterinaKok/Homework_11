import java.time.LocalDate;

public class Main {

    //    Task 1 method
    public static void checkYear(int year) {
        int firstYearLeap = 1584;
        if (year >= firstYearLeap) {
            if ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)) {
                System.out.println("Год " + year + " является високосным.");
            } else {
                System.out.println("Год " + year + " не является високосным.");
            }
        } else {
            System.out.println("Год " + year + " должен быть больше или равен 1584 г.");
        }
    }

    //    Task 2 method
    public static void chooseAnApdate(int clientOS, int clientDeviceYear) {
        String operationSystem;
        short yearVersion = 2015;
        if (clientOS == 0) {
            operationSystem = "iOS";
        } else {
            operationSystem = "Android";
        }
        if (clientDeviceYear < yearVersion) {
            System.out.println("Установите облегченную версию приложения для " + operationSystem + " по ссылке.");
        } else {
            System.out.println("Установите обычную версию приложения для " + operationSystem + " по ссылке.");
        }
    }

    //    Task 3 - method
    public static void foundDeliveryTime(int deliveryDistance){
        short deliveryTime = 1;
        if (deliveryDistance <= 20) {
            System.out.println("Потребуется дней: " + deliveryTime);
        } else if (deliveryDistance <= 60) {
            deliveryTime += 1;
            System.out.println("Потребуется дней: " + deliveryTime);
        } else if (deliveryDistance <= 100) {
            deliveryTime += 2;
            System.out.println("Потребуется дней: " + deliveryTime);
        } else {
            System.out.println("Свыше 100 км доставки нет.");
        }
    }

    public static void main(String[] args) {

//        Task 1
        System.out.println("Задача 1");
        int year = 2021;
        checkYear(year);
        System.out.println();

//        Task 2
        System.out.println("Задача 2");
        byte clientOS = 1;
        int clientDeviceYear = LocalDate.now().getYear();
        chooseAnApdate(clientOS, clientDeviceYear);
        System.out.println();

//        Task 3
        System.out.println("Задача 3");
        short deliveryDistance = 95;
        foundDeliveryTime(deliveryDistance);
        System.out.println();
    }
}