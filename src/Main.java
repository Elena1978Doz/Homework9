//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //System.out.println("Задача 1");
    int firstFriday = 5;
    System.out.println(" Напоминание о сдачи отчета !");
    System.out.println("================================");
    for (int day = 1; day <= 31; day++) {
        if (day >= firstFriday && (day - firstFriday) % 7 == 0) {
            System.out.println("Сегодня пятница," + day + "-е число. Необходимо подготовить отчет. ");
        }
    }
    //System.out.println("Задача 2");
    int distanceCovered = 0;
    int step = 500;
    int marathonDistance = 42195;
    do {
        int remainindDistance = marathonDistance - distanceCovered;
        System.out.println(" Держись! Осталось " + remainindDistance + " метров");
        distanceCovered += step;
    } while (distanceCovered < marathonDistance);
    for (int distance = 0; distanceCovered < marathonDistance; distanceCovered += step) {
        int remainindDistance = marathonDistance - distanceCovered;
        System.out.println(" Держись! Осталось " + remainindDistance + " метров");
    }
    //System.out.println("Задача3");
    int budget = 1000;
    int day = 1;
    while (budget > 0) {
        if (day % 5 == 0) { //для каждого пятого дня
            System.out.println(" День " + day + " БЕСПЛАТНО ! Бюджет : " + budget + " руб. ");
            day++;
            continue;
        }
        if (budget < 100) { //сорри, денег не хватает
            break;
        }
        budget -= 100;
        System.out.println(" День " + day + " : - 100 руб., остаток " + budget + " руб ");
        day++;
    }
    System.out.println(" Итого: бюджет " + budget + " руб. хватит на " + (day - 1) + " дней ");
    int totalDays = 0;
    for (totalDays = 1; budget > 0; totalDays++) {
        if (totalDays % 5 == 0) { // для каждого пятого дня
            System.out.println(" День " + totalDays + " БЕСПЛАТНО ! Бюджет : " + budget + " руб. ");
            continue;
        }
        if (budget < 100) { //нет денег
            break;
        }
        budget -= 100;
        System.out.println(" Итого: бюджет " + budget + " руб. хватит на " + totalDays + " дней ");
    }
    //System.out.println("Задача4");
    int month = 0;
    double total = 0;
    while (true) {
        month++;
        total += 15000;
        if (month % 6 == 0) { // кратность месяца
            total += total * 0.07; // начисление 7% за 6 месяцев
            System.out.printf(" Бюджет: %.2f Месяц:%d%n ", total, month);
        }
        System.out.printf(" Бюджет: %.2f Месяц:%d%n ", total, month);
        if (total >= 12000000) {
            break;
        }
    }
    //System.out.println("Задача5");
    int charge = 20;
    int minute = 0;
    int overheats = 0;
    System.out.println(" Начало зарядки. Текущий заряд: " + charge + " % ");
    while (charge < 100 && overheats <= 3) {
        minute++;// увеличение минут
        if (minute % 10 == 0) { // перегрев каждые 10 минут
            overheats++;// увеличиваем перегрев
            System.out.println(" Перегрев! Зарядка прерывается на 2 минуты. Перегрев № " + overheats);
            if (overheats >= 3) { // если три перегрева и больше
                System.out.println(" Зарядка прекращена. Текущий заряд " + charge + " % ");
                break;
            }
            System.out.println(" Остановка заряда на 2 минуты ");
            minute += 2;
            continue;
        }
        charge += 2;
        System.out.println(" Время зарядки составило " + minute + " минут." + " Уровень заряда составляет " + charge + " % ");
    }
}











