public class Main {
    public static void main(String[] args) {

        // Task 1
        System.out.println("Task 1");
        // С помощью цикла for выведите в консоль все целые числа от 1 до 10.
        for (int a = 1; a <= 10; a++) {
            System.out.println(a);
        }

        // Task 2
        // С помощью цикла for выведите в консоль все целые числа от 10 до 1.
        System.out.println("Task 2");
        // Используем обратный цикл for
        for (int b = 10; b >= 1; b--) {
            System.out.println(b);
        }

        // Task 3
        // Выведите в консоль все четные числа от 0 до 17.
        System.out.println("Task 3");
        for (int c = 0; c <= 17; c++) {
            if (c % 2 == 0) {
                System.out.println(c);
            }
        }

        // Task 4
        // Выведите в консоль все числа от 10 до −10 от бо́льшего числа к меньшему.
        System.out.println("Task 4");
        // Используем обратный цикл for
        for (int d = 10; d >= -10; d--) {
            System.out.println(d);
        }

        // Task 5
        // все високосные года, начиная с 1904 года до 2096.
        System.out.println("Task 5");
        for (int e = 1904; e < 2096; e = e + 4) {
            System.out.println(e + " год является високосным");
            // Добавляем условие остановки
            if (e == 2096) { // например, остановимся на 2096 году
                break;
            }
        }

        // Task 6
        //  выводим в консоль последовательность чисел: от 7 до 98
        System.out.println("Task 6");
        for (int f = 7; f < 98; f = f + 7) {
            System.out.println(f);
        }

        // Task 7
        // выводим в консоль последовательность чисел:1 2 4 8 16 32 64 128 256 512
        System.out.println("Task 7");
        for (int g = 1; g < 512; g = g *2){
            System.out.println(g);
        }

        // Task 8
        // каждый месяц откладываем по 29к р
        System.out.println("Task 8");
        // Сумма ежемесячных накоплений
        int savings = 29000;
        // Общая сумма накоплений
        int total = 0;
        // Цикл по всем месяцам года
        for (int h=1; h<=12; h++) {
            // Добавляем ежемесячные накопления
            total += savings;
            // Выводим результат в заданном формате
            System.out.println("Месяц " + h + ", сумма накоплений равна " + total + " рублей");
        }

        // Task 9
        // каждый месяц откладываем по 29к р + 12% || 1%
        System.out.println("Task 9");
        // Сумма ежемесячных накоплений
        int savings1 = 29000;
        // Общая сумма накоплений
        int total1 = 0;
        // Цикл по всем месяцам года
        for (int h=1; h <=12; h++) {
            // Добавляем ежемесячные накопления
            total1 += total1 / 100;
            total1 += savings;
            // Выводим результат в заданном формате
            System.out.println("Месяц " + h + ", сумма накоплений равна " + total1 + " рублей");
        }

        //Task 10
        //Напишите программу, которая выводит в консоль таблицу умножения на 2: от 2*1=2 до 2*10=20
        System.out.println("Task 10");
        // Выводим таблицу умножения на 2
        for (int i = 1; i <= 10; i++) {
            // Вычисляем произведение и выводим результат
            int result = 2 * i;
            System.out.println("2 * " + i + " = " + result);
        }
    }
}