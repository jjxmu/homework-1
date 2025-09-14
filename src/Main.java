//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Задача 1
        var dog = 8.0;
        var cat = 3.6;
        var paper = 763789;
        System.out.println(dog);
        System.out.println(cat);
        System.out.println(paper);

        //Задача 2
        dog = dog + 4;
        cat = cat + 4;
        paper = paper + 4;
        System.out.println(dog);
        System.out.println(cat);
        System.out.println(paper);

        //Задача 3
        dog = dog - 3.5;
        cat = cat - 1.6;
        paper = paper - 7639;
        System.out.println(dog);
        System.out.println(cat);
        System.out.println(paper);

        //Задача 4
        var friend = 19;
        System.out.println(friend);
        friend = friend + 2;
        System.out.println(friend);
        friend = friend / 7;
        System.out.println(friend);

        //Задача 5
        var frog = 3.5;
        System.out.println(frog);
        frog = frog * 10;
        System.out.println(frog);
        frog = frog / 3.5;
        System.out.println(frog);
        frog = frog + 4;
        System.out.println(frog);

        //Задача 6
        var boxerWeight1 = 78.2;
        var boxerWeight2 = 82.7;
        var totalBoxerWeight = boxerWeight1 + boxerWeight2;
        System.out.println(totalBoxerWeight);
        var boxerWeightDifference = boxerWeight2 - boxerWeight1;
        System.out.println(boxerWeightDifference);

        //Задача 7
        var boxerWeightRemainder = boxerWeight2 % boxerWeight1;
        System.out.println(boxerWeightRemainder);

        //Задача 8
        var totalWorkTime = 640;
        var workTimePerWorker = 8;
        var totalWorkers = totalWorkTime / workTimePerWorker;
        System.out.println("Всего работников в компании -- " + totalWorkers + " человек.");

        var totalWorkers2 = totalWorkers + 94;
        var totalWorkTime2 = totalWorkers2 * workTimePerWorker;
        System.out.println("Если в компании работает " + totalWorkers2 + " человек, то всего " + totalWorkTime2 + " часов работы может быть поделено между сотрудниками.");

    }
}