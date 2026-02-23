public class Main {
    public static void main(String[] args) {
        //Задача 1:
        byte byteType;
        short shortType;
        int intType;
        long longType;
        float floatType;
        double doubleType;

        byteType = -121;
        System.out.println("Значение переменной byteType с типом byte равно " + byteType);

        shortType = 32123;
        System.out.println("Значение переменной shortType с типом short равно " + shortType);

        intType = 1234554321;
        System.out.println("Значение переменной intType с типом int равно " + intType);

        longType = 9000880001000880009L;
        System.out.println("Значение переменной longType с типом long равно " + longType);

        floatType = 7.654321f;
        System.out.println("Значение переменной floatType с типом float равно " + floatType);

        doubleType = 1234567.7654321;
        System.out.println("Значение переменной doubleType с типом double равно " + doubleType);

        //Задача 2:
        doubleType = 27.12;
        longType = 987678965549L;
        floatType = (float) 2.786;
        shortType = 569;
        shortType = -159;
        intType = 27897;
        byteType = 67;

        //Задача 3:
        short lP = 23; // Людмила Павловна
        short aS = 27; // Анна Сергеевна
        short eA = 30; // Екатерина Андреевна
        int totalLists = 480;
        System.out.println("На каждого ученика рассчитано " + (totalLists / (lP + aS + eA)) + " листов бумаги");

        //Задача 4:
        short perfOneMinute = 16 / 2;
        short min20 = 20;
        System.out.println("За 20 минут машина произвела " + perfOneMinute * min20 + " штук бутылок");

        int oneDayToMin = 60 * 24;
        System.out.println("За сутки машина произвела " + perfOneMinute * oneDayToMin + " штук бутылок");

        int threeDayToMin = oneDayToMin * 3;
        System.out.println("За три дня машина произвела " + perfOneMinute * threeDayToMin + " штук бутылок");

        int oneMonthToMin = oneDayToMin * 31;
        System.out.println("За 1 месяц мемашина произвела " + perfOneMinute * oneMonthToMin + " штук бутылок");

        //Задача 5:
        short totalPaint = 120;
        short classPaintWhite = 2;
        short classPaintBrown = 4;
        int calssTotal = totalPaint / (classPaintWhite + classPaintBrown);
        System.out.println("В школе, где " + calssTotal + " классов, нужно " + (calssTotal * classPaintWhite) +
                " банок белой краски и " + (calssTotal * classPaintBrown) + " банок коричневой краски");

        //Задача 6:
        short weightOneBananGr = 80;
        short countBanan = 5;
        short weight100MlMilkToGr = 105;
        short totaleMilkMl = 200;
        short weightIcecreamGr = 100;
        short countIcecream = 2;
        short weightEggGr = 70;
        short countEgg = 4;
        int totalMixGr = (weightOneBananGr * countBanan) + (weight100MlMilkToGr * (totaleMilkMl / 100)) +
                (weightIcecreamGr * countIcecream) + (weightEggGr * countEgg);
        double totalMixKg = totalMixGr / 1000.00;
        System.out.println("Завтрака спортсмена по рецепту весит " + totalMixGr + " грамм, что соотсветсвует " +
                totalMixKg + " кг");

        //Задача 7:
        int allWeight = 7000;
        int minWeight = 250;
        int maxWeight = 500;
        int averageWeight = (minWeight + maxWeight) / 2;
        System.out.println("Для сброса 7 кг при еждневном похдении на 250 гр потребуется " +
                (allWeight / minWeight) + " дней");
        System.out.println("Для сброса 7 кг при еждневном похдении на 500 гр потребуется " +
                (allWeight / maxWeight) + " дней");
        System.out.println("Для сброса 7 кг при среднем похдении на " + averageWeight + " гр потребуется " +
                (allWeight / averageWeight) + " дней");

        //Задача 8:
        int oldSalaryMisha = 67760;
        int newSalaryMisha = oldSalaryMisha + ((oldSalaryMisha / 100) * 10);
        int oldSalaryDenis = 83690;
        int newSalaryDenis = oldSalaryDenis + ((oldSalaryDenis / 100) * 10);
        int oldSalaryKristina = 76230;
        int newSalaryKristina = oldSalaryKristina + ((oldSalaryKristina / 100) * 10);
        System.out.println("Маша теперь получает " + (newSalaryMisha * 12) + " рублей. Годовой доход вырос на " +
                ((newSalaryMisha - oldSalaryMisha) * 12) + " рублей");
        System.out.println("Денис теперь получает " + (newSalaryDenis * 12) + " рублей. Годовой доход вырос на " +
                ((newSalaryDenis - oldSalaryDenis) * 12) + " рублей");
        System.out.println("Кристина теперь получает " + (newSalaryKristina * 12) + " рублей. Годовой доход вырос на " +
                ((newSalaryKristina - oldSalaryKristina) * 12) + " рублей");

    }
}