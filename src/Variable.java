void main() {
    var box =5;
    System.out.println(box);
    System.out.println("Hello World!");
    System.out.println("Можно положить " + box + " кг вещей");
    var x = 1;
    var y = 3;
    var result = x + y;
    System.out.println ("x + y = " + result );
    var stuffWeight = 35;
    var productsWeight = 6;
    var liftingCapacity = 3;
    var overload = (stuffWeight + productsWeight) % liftingCapacity;
    System.out.println("Перегруз на " + overload + " кг!"); //остаток от деления
}