void main() {
    int[] num = new int[3];
    num[0] = 1;
    num[1] = 2;
    num[2] = 3;

    double[] weight = {1.57, 7.654, 9.986};

    String[] letters = {"a", "b", "c"};

    System.out.println(Arrays.toString(num));
    System.out.println(Arrays.toString(weight));
    System.out.println(Arrays.toString(letters));

    for (int i = num.length - 1; i >= 0; i--){
        System.out.print(num[i]);
        if (i > 0) {
            System.out.print(", ");
        }
    }

    System.out.println();

    for (int v = weight.length - 1; v >= 0; v--){
        System.out.print(weight[v]);
         if (v > 0){
             System.out.print(", ");
         }
    }

    Collections.reverse(Arrays.asList(letters));
    System.out.println();
    System.out.println(Arrays.toString(letters));

    for (int index = 0; index < num.length; index++){
        if(num[index] % 2 != 0){
            num[index] = num[index] + 1;
        }
    }
    System.out.println(Arrays.toString(num));



}