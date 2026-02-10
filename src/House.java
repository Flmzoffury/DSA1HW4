import java.util.ArrayList;

public class House
{
    String name;
    ArrayList<Student> students;

    public House(String inputName)
    {
        name = inputName;
        students = new ArrayList<Student>();
    }

    public void addStudent(Student inputStudent)
    {
        students.add(inputStudent);
    }

    public String getName()
    {
        return name;
    }

    public ArrayList<Student> getStudents()
    {
        return students;
    }

    public int housePotential()
    {
        int totalPotential = 0;

        for (int i = 0; i < students.size(); i++)
        {
            totalPotential += students.get(i).getMainCharacterPotential();
        }

        return totalPotential;
    }

}
