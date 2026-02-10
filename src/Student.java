import java.util.Random;

public class Student
{
    int mainCharacterPotential;

    Random randGen = new Random();

    Student()
    {
        mainCharacterPotential = randGen.nextInt(101);
    }

    public int getMainCharacterPotential()
    {
        return mainCharacterPotential;
    }
}
