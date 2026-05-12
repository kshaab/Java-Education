void main() {
    int age = 25;
    if (age >= 18) {
        System.out.println("Если возраст человека равен " + age + ", то он совершеннолетний.");

    }
    else {
        System.out.println("Если возраст человека равен " + age + ", то он не достиг совершеннолетия, нужно немного подождать.");
    }

    int degree = 6;
    if (degree < 5){
        System.out.println("На улице " + degree + " градусов, нужно надеть шапку.");
    }
    if (degree > 5){
        System.out.println("На улице " + degree + " градусов, можно идти без шапки.");
    }

    int speed = 80;
    if (speed > 60){
        System.out.println("Если скорость " + speed + ", то придется заплатить штраф.");
    }
    else{
        System.out.println("Если скорость " + speed + ", то можно ездить спокойно.");
    }

    int age2 = 46;
    if (2 <= age2 && age2 <= 6){
        System.out.println("Если возраст человека равен " + age2 + ", то ему нужно ходить в детский сад.");
    }
    else if (7 <= age2 && age2 <= 17){
        System.out.println("Если возраст человека равен " + age2 + ", то ему нужно ходить в школу.");
    }
    else if (18 <= age2 && age2 <= 24){
        System.out.println("Если возраст человека равен " + age2 + ", то ему нужно ходить в университет.");
    }
    else{
        System.out.println("Если возраст человека равен " + age2 + ", то ему нужно ходить на работу.");
    }

    int age3 = 15;
    if (age3 < 5){
        System.out.println("Если возраст ребенка равен " + age3 + ", то ему нельзя кататься на аттракционе.");
    }
    else if (age3 >= 5 && age3 < 14){
        System.out.println("Если возраст ребенка равен " + age3 + ", то ему можно кататься на аттракционе в сопровождении взрослого.");
    }
    else{
        System.out.println("Если возраст ребенка равен " + age3 + ", то ему можно кататься на аттракционе без сопровождения взрослого.");
    }

    int people = 120;
    if (people < 60){
        System.out.println("Есть сидячие места.");
    }
    else if (people >= 60 && people < 102){
        System.out.println("Есть только стоячие места.");
    }
    else{
        System.out.println("Мест нет.");
    }

    int one = 7;
    int two = 9;
    int three = 67;
    if (two < one && one > three){
        System.out.println(one + " большее число.");
    }
    if (two > one && two > three){
        System.out.println(two + " большее число.");
    }
    else{
        System.out.println(three + " большее число.");
    }
}