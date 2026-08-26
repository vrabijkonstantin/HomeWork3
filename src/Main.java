public class Main {
    public static void main(String[] args) {
        System.out.println("Задача №1");
        int weight = 1832157829;
        byte temperature = -35;
        short metres = 29781;
        long spaceDistance = 12738745982163L;
        float gramm = 1.983149f;
        double microFraction = 3.6538971010398;
        System.out.println("Значение переменной weight с типом int = " + weight);
        System.out.println("Значение переменной temperature с типом byte = " + temperature);
        System.out.println("Значение переменной metres с типом short = " + metres);
        System.out.println("Значение переменной spaceDistance с типом long = " + spaceDistance);
        System.out.println("Значение переменной gramm с типом float = " + gramm);
        System.out.println("Значение переменной microFraction с типом double = " + microFraction);
        System.out.println();

        //Задача №2 - требовалась только инициализация, без вывода в консоль
        float f = 27.12f;
        long l = 987678965549L;
        float f2 = 2.786f;
        short s = 569;
        short s2 = -159;
        short s3 = 27897;
        byte b = 67;
        System.out.println();

        System.out.println("Задача №3");
        short studentsLp = 23;
        short studentsAs = 27;
        short studentsEa = 30;
        short paperSheets = 480;
        int studentsSum = studentsLp + studentsAs + studentsEa;
        int sheetsEveryStudents = paperSheets / studentsSum;
        System.out.println("На каждого ученика рассчитано " + sheetsEveryStudents + " листов бумаги");
        System.out.println();

        System.out.println("Задача №4");
        short oneCycle = 16 / 2;
        int cycle20Min = 20;
        int cycle1DayInMin = 24 * 60;
        int cycle3DaysInMin = 72 * 60;
        int cycle1MonthInMin = 30 * 24 * 60;
        System.out.println("За " + cycle20Min + " машина произвела " + oneCycle * cycle20Min);
        System.out.println("За " + cycle1DayInMin + "  машина произвела " + oneCycle * cycle1DayInMin);
        System.out.println("За " + cycle3DaysInMin + "  машина произвела " + oneCycle * cycle3DaysInMin);
        System.out.println("За " + cycle3DaysInMin + "  машина произвела " + oneCycle * cycle3DaysInMin);
        System.out.println("За " + cycle1MonthInMin + "  машина произвела " + oneCycle * cycle1MonthInMin);
        System.out.println();

        System.out.println("Задача №5");
        byte allCans = 120;
        byte oneRoom = 120 / (2 + 4);
        int whiteCans = oneRoom * 2;
        int brownCans = oneRoom * 4;
        System.out.println("В школе, где " + oneRoom + " классов, нужно " + whiteCans + " банок белой краски и " + brownCans + " коричневой краски");
        System.out.println();

        System.out.println("Задача №6");
        short bananasGramm = 5 * 80;
        short milkGramm = 2 * 105;
        short iceCreamGramm = 2 * 100;
        short eggsGramm = 4 * 70;
        int breakfastInGramm = bananasGramm + milkGramm + iceCreamGramm + eggsGramm;
        float breakfastInKilo = (bananasGramm + milkGramm + iceCreamGramm + eggsGramm) / 1000f;
        System.out.println("Завтрак спортсмена в граммах = " + breakfastInGramm);
        System.out.println("Завтрак спортсмена в килограммах = " + breakfastInKilo);
        System.out.println();

        System.out.println("Задача №7");
        short weightGramm = 7 * 1000;
        short lightLoseWeight = 250;
        short heavyLoseWeight = 500;
        int lightWeightResult = weightGramm / lightLoseWeight;
        int heavyWeightResult = weightGramm / heavyLoseWeight;
        int middleWeightResult = (lightWeightResult + heavyWeightResult) / 2;
        System.out.println("Количество дней при потере веса в 250 граммов в день = " + lightWeightResult);
        System.out.println("Количество дней при потере веса в 500 граммов в день = " + heavyWeightResult);
        System.out.println("Для нужного веса дней потребуется в среднем = " + middleWeightResult);
        System.out.println();

        System.out.println("Задача №8");
        int mashaSalary = 67760;
        int denisSalary = 83690;
        int kristinaSalary = 76230;

        float mashaPartUpSalary = mashaSalary * 0.1f;
        float mashaUpSalary = mashaSalary + mashaPartUpSalary;
        float mashaYearSalaryBefore = mashaSalary * 12;
        float mashaYearSalaryAfter = mashaUpSalary * 12;
        float mashaSalaryDifference = mashaYearSalaryAfter - mashaYearSalaryBefore;

        float denisPartUpSalary = denisSalary * 0.1f;
        float denisUpSalary = denisSalary + denisPartUpSalary;
        float denisYearSalaryBefore = denisSalary * 12;
        float denisYearSalaryAfter = denisUpSalary * 12;
        float denisSalaryDifference = denisYearSalaryAfter - denisYearSalaryBefore;

        float kristinaPartUpSalary = kristinaSalary * 0.1f;
        float kristinaUpSalary = kristinaSalary + kristinaPartUpSalary;
        float kristinaYearSalaryBefore = kristinaSalary * 12;
        float kristinaYearSalaryAfter = kristinaUpSalary * 12;
        float kristinaSalaryDifference = kristinaYearSalaryAfter - kristinaYearSalaryBefore;

        System.out.println("Маша теперь получает " + mashaUpSalary + " рублей");
        System.out.println("Годовой доход Маши до повышения " + mashaYearSalaryBefore + " рублей");
        System.out.println("Годовой доход Маши после повышения " + mashaYearSalaryAfter + " рублей");
        System.out.println("Годовой доход Маши вырос на " + mashaSalaryDifference + " рублей");
        System.out.println();

        System.out.println("Денис теперь получает " + denisUpSalary + " рублей");
        System.out.println("Годовой доход Дениса до повышения " + denisYearSalaryBefore + " рублей");
        System.out.println("Годовой доход Дениса после повышения " + denisYearSalaryAfter + " рублей");
        System.out.println("Годовой доход Дениса вырос на " + denisSalaryDifference + " рублей");
        System.out.println();

        System.out.println("Кристина теперь получает " + kristinaUpSalary + " рублей");
        System.out.println("Годовой доход Кристины до повышения " + kristinaYearSalaryBefore + " рублей");
        System.out.println("Годовой доход Кристины после повышения " + kristinaYearSalaryAfter + " рублей");
        System.out.println("Годовой доход Кристинв вырос на " + kristinaSalaryDifference + " рублей");
    }
}