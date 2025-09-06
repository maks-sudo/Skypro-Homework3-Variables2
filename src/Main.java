//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // Задача 1

        byte byteVar = 20;
        short shortVar = 250;
        int intVar = 5000;
        long longVar = 11000L;

        float floatVar = 2.5f;
        double doubleVar = 3.888888888888;

        System.out.println("Значение переменной byteVar с типом byte равно " + byteVar);
        System.out.println("Значение переменной shortVar с типом short равно " + shortVar);
        System.out.println("Значение переменной intVar с типом int равно " + intVar);
        System.out.println("Значение переменной longVar с типом long равно " + longVar);
        System.out.println("Значение переменной floatVar с типом float равно " + floatVar);
        System.out.println("Значение переменной doubleVar с типом double равно " + doubleVar + "\n");


        // Задача 2

        float a = 27.12f;
        long b = 987678965549L;
        float c = 2.786f;
        short d = 569;
        short e = -159;
        short f = 27897;
        byte g = 67;


        // Задача 3

        byte lp = 23; // Ученика у Людмилы Павловны
        byte as = 27; // Учеников у Анны Сергеевны
        byte ea = 30; // Учеников у Екатерины Андреевны

        short paperLists = 480;

        int totalStudents = lp + as + ea;
        int listsPerStudent = paperLists / totalStudents;

        System.out.println("На каждого ученика рассчитано " + listsPerStudent + " листов бумаги \n");


        // Задача 4

        byte bottlesPerMinute = 16 / 2;
        System.out.println("За 20 минут машинна произвела " + (20 * bottlesPerMinute) + " штук бутылок");

        short minutesPerDay = 24 * 60;
        int bottlesPerDay = minutesPerDay * bottlesPerMinute;
        System.out.println("За сутки машинна произвела " + bottlesPerDay + " штук бутылок");

        int bottlesInThreeDays = 3 * bottlesPerDay;
        System.out.println("За 3 дня машинна произвела " + bottlesInThreeDays + " штук бутылок");

        int bottlesPerMonth = 30 * bottlesPerDay;
        System.out.println("За месяц машинна произвела " + bottlesPerMonth + " штук бутылок \n");


        // Задача 5

        byte whitePaintCansPerClassroom = 2;
        byte brownPaintCansPerClassroom = 4;
        byte totalPaintCans = 120;

        int paintCansPerClassroom = whitePaintCansPerClassroom + brownPaintCansPerClassroom;
        int totalClassrooms = totalPaintCans / paintCansPerClassroom;

        int totalWhiteCans = totalClassrooms * whitePaintCansPerClassroom;
        int totalBrownCans = totalClassrooms * brownPaintCansPerClassroom;

        System.out.println("В школе, где " + totalClassrooms + " классов, нужно " + totalWhiteCans + " банок белой краски и " + totalBrownCans + " банок коричневой краски \n");


        // Задача 6

        short totalBanansWeight = 5 * 80;
        short totalMilkWeight = 2 * 105;
        short totalIceCreamWeight = 2 * 100;
        short totalEggsWeight = 4 * 70;

        int totalWeightInGrams = totalBanansWeight + totalMilkWeight + totalIceCreamWeight + totalEggsWeight;
        int grPerKg = 1000;
        float weightKg = totalWeightInGrams/(float)grPerKg;

        System.out.println("Общий вес рецепта в граммах: " + totalWeightInGrams + ", в килограммах: " + weightKg + "\n");


        // Задача 7

        byte targetWeightLossKg = 7;
        short targetWeightLossGrams = (short) (targetWeightLossKg * 1000);

        short minDailyLossGrams = 250;
        short maxDailyLossGrams = 500;

        short daysAtMinLoss = (short) (targetWeightLossGrams / minDailyLossGrams);
        short daysAtMaxLoss = (short) (targetWeightLossGrams / maxDailyLossGrams);

        float averageDays = (daysAtMinLoss + daysAtMaxLoss) / 2.0f;

        System.out.println("Дней при потере 250 г/день: " + daysAtMinLoss);
        System.out.println("Дней при потере 500 г/день: " + daysAtMaxLoss);
        System.out.println("Среднее количество дней: " + averageDays + "\n");

        // Задача 8

        int salaryMasha = 67760;
        int salaryDenis = 83690;
        int salaryKristina = 76230;

        float raisePercent = 1.1f; // Повышение на 10%

        int newSalaryMasha = (int) (salaryMasha * raisePercent);
        int newSalaryDenis = (int) (salaryDenis * raisePercent);
        int newSalaryKristina = (int) (salaryKristina * raisePercent);

        int annualDifferenceMasha = (newSalaryMasha - salaryMasha) * 12;
        int annualDifferenceDenis = (newSalaryDenis - salaryDenis) * 12;
        int annualDifferenceKristina = (newSalaryKristina - salaryKristina) * 12;

        System.out.println("Маша теперь получает " + newSalaryMasha + " рублей. Годовой доход вырос на " + annualDifferenceMasha + " рублей.");
        System.out.println("Денис теперь получает " + newSalaryDenis + " рублей. Годовой доход вырос на " + annualDifferenceDenis + " рублей.");
        System.out.println("Кристина теперь получает " + newSalaryKristina + " рублей. Годовой доход вырос на " + annualDifferenceKristina + " рублей.");
    }
}