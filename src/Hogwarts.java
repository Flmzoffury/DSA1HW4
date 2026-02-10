import java.util.ArrayList;
import java.util.Random;

public class Hogwarts
{
    ArrayList<Student> students;
    House griff;
    House huffle;
    House slith;
    House raven;

    Random randGen;

    public Hogwarts()
    {
        randGen = new Random();

        students = new ArrayList<Student>();

        griff = new House("Gryffindor");
        huffle = new House("Hufflepuff");
        slith = new House("Slytherin");
        raven = new House("Ravenclaw");
    }

    public void initializeNewStudents()
    {
        for (int i = 0; i < 100; i++)
        {
            students.add(new Student());
        }
    }

    public void pickingHatPicks()
    {
        while (!students.isEmpty())
        {
            if (students.get(0).getMainCharacterPotential() % 2 == 0)
            {
                if (randGen.nextInt(2) == 0)
                {
                    griff.addStudent(students.get(0));
                }
                else
                {
                    huffle.addStudent(students.get(0));
                }
            }
            else
            {
                if (randGen.nextInt(2) == 0)
                {
                    slith.addStudent(students.get(0));
                }
                else
                {
                    raven.addStudent(students.get(0));
                }
            }

            students.remove(0);
        }
    }

    public void runProgram()
    {
        initializeNewStudents();
        pickingHatPicks();

        System.out.println("Hogwarts House Total Potentials:");
        System.out.println(griff.getName() + ":\t" + griff.housePotential());
        System.out.println(huffle.getName() + ":\t" + huffle.housePotential());
        System.out.println(slith.getName() + ":\t" + slith.housePotential());
        System.out.println(raven.getName() + ":\t" + raven.housePotential());
    }
}
