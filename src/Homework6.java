void main() {
  int total = 0;
  int salary = 15000;
  int m = 0;
  while (total < 2459000){
    m++;
    total = total + salary;
    System.out.println("Месяц " + m + " ,сумма накоплений равна " + total + " рублей");
  }
  System.out.println(m);

  int i = 0;
  while (i < 10){
    i++;
    System.out.print(i + " ");
  }

  System.out.println();

  for (i = 10; i >= 1; i--){
    System.out.print(i + " ");
  }

  System.out.println();

  int population = 12000000;
  int year = 0;
  while (year < 10){
    int birthRate = population * 17 / 1000;
    int deathRate = population * 8 / 1000;
    population = population + birthRate - deathRate;
    year++;
    System.out.println("Год " + year + ", численность населения составляет " + population);
  }
  System.out.println(population);

  int downPayment = 15000;
  int month = 0;
  while (downPayment < 12000000){
    month++;
    downPayment = downPayment + downPayment * 7 / 100;
    System.out.println("Месяц " + month + " ,сумма накоплений равна " + downPayment + " рублей");
  }
  System.out.println(month);

  int downPayment2 = 15000;
  int month2 = 0;
  while (downPayment2 < 12000000){
    month2++;
    downPayment2 = downPayment2 + downPayment2 * 7 / 100;
    if (month2 % 6 == 0){
      System.out.println("Месяц " + month2 + " ,сумма накоплений равна " + downPayment2 + " рублей");
    }
  }

  int downPayment3 = 15000;
  for (int month3 = 1; month3 <= 9 * 12; month3++){
    downPayment3 = downPayment3 + downPayment3 * 7 / 100;
    if (month2 % 6 == 0){
      System.out.println("Месяц " + month3 + " ,сумма накоплений равна " + downPayment3 + " рублей");
    }
    break;
  }

  int friday = 5;
  do{
    System.out.println("Сегодня пятница, " + friday + "-е число. Необходимо подготовить отчет.");
    friday = friday + 7;
  } while(friday < 31);

  int currentYear = 2026;
  int startedYear = 2026 - 200;
  int endYear = 2026 + 100;
  int year2 = 0;
  while (year <= endYear){
    if (year > startedYear){
      System.out.println(year);
    }
    year = year + 79;
  }


}