//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.Scanner;
import java.text.DecimalFormat;

public class Main {
    public static void main(String[] args) {
        int firstFriday = 3;
        for (int day = 1; day <= 31; day++) {
            if (day == firstFriday) {
                System.out.println("Сегодня пятница, " + firstFriday + "-е число. Необходимо подготовить отчет.");
                firstFriday = day + 7;
            }
        }
        {
            System.out.println("Вторая задача 1 способ");
            int TheWholeDistance = 42195;
            int distance = 0;
            int ReducinTheDistance = 500;
            do {
                distance += ReducinTheDistance;
                TheWholeDistance -= ReducinTheDistance;
                if (TheWholeDistance < 0) {
                    continue;
                }
                System.out.println("Держитесь! Осталось " + TheWholeDistance + " метров");
            }
            while (distance <= 42195);
        }
        {
            System.out.println("Вторая задача 2 способ");
            int TheWholeDistance = 42195;
            int ReducinTheDistance = 500;
            int distance = 0;
            for (int i = 0; i <= 42195; i += 500) {
                TheWholeDistance -= ReducinTheDistance;
                if (TheWholeDistance < 0) {
                    continue;
                }
                System.out.println("Держитесь! Осталось " + TheWholeDistance + " метров");
            }
        }
        {
            System.out.println("Задача №3");
            Scanner scanner = new Scanner(System.in);
            System.out.println("Введите оплату за парковку");
            int summa = scanner.nextInt();
            int day = 0;
            while (summa > 0) {
                day++;
                if (day % 5 == 0) {
                    continue;
                }
                summa -= 100;

            }
            System.out.println("Можешь оставить автомобиль на " + day);
        }
        {
            System.out.println("Задача №3 второй способ");
            Scanner scanner2 = new Scanner(System.in);
            System.out.println("Введите оплату за парковку");
            int summa2 = scanner2.nextInt();
            int day2 = 0;
            for (; summa2 > 0; ) {
                day2++;
                if (day2 % 5 == 0) {
                    continue;
                }

                summa2 -= 100;

            }
            System.out.println("Можешь оставить автомобиль на " + day2);
            scanner2.close();
        }
        {
            System.out.println("Задача №4 ");
            int month = 0;
            double total = 0.0;
            DecimalFormat df = new DecimalFormat("#0.00");
            while (true) {
                month++;
                total += 15000;
                if (month % 6 == 0) {
                    total *= 1.07;
                }
                System.out.println("Текущий месяц " + month + " Накопления составили " + df.format(total));
                {
                    if (total >= 12000000) {
                        break;
                    }
                }
            }
        }
        {
            System.out.println("Задача №5 ");
            int charge = 20;
            int minute = 0;
            int overheats = 0;
            int cycle = 0;
            while (charge < 100 && overheats <= 3) {
                minute++;
                if (minute % 10 == 0) {
                    overheats++;
                    if (overheats == 3) {
                        System.out.println("Досрочное прекращение зарядки. Время зарядки составило " + minute + " минут. Текущий заряд:  " + charge + " %");
                        break;
                    }
                    minute ++;
                    System.out.println("Перегрев. Зарядка прекращена. Текущий заряд:  " + charge + " %. Время зарядки составило " + minute + " минут. ");
                    continue;
                } else charge += 2;
            }
        }
    }
}


