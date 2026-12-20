import java.util.*;

class person
{
    Scanner sc = new Scanner(System.in);

    String name;
    int duration;
    double caloriesburned;

    person()
    {
         name = sc.nextLine();
         duration = sc.nextInt();
         caloriesburned = sc.nextDouble();
    }
}

class FitnessEnthusiast extends person
{
    FitnessEnthusiast()
    {
        super();
    }

    void calculatecalories()
    {
        double calculation = Math.round((duration * caloriesburned)*100.0)/100.0;
        System.out.println(calculation + "calories");
    }

    public static void main(String[] args)
    {
        FitnessEnthusiast fe = new FitnessEnthusiast();
        fe.calculatecalories();
    }
}

