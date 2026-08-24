class HR
{
    // Fresher Hiring
    void hire(String name, String clgName,
              float tenPer, float twlPer,
              String grad, String skills)
    {
        System.out.println("Fresher Hiring Details");
        System.out.println("Name : " + name);
        System.out.println("College : " + clgName);
        System.out.println("10th % : " + tenPer);
        System.out.println("12th % : " + twlPer);
        System.out.println("Graduation : " + grad);
        System.out.println("Skills : " + skills);
    }

    // Experienced Hiring
    void hire(String name, String prevComp,
              int prevSal, int expSalary,
              int expInYear, String prevUAN,
              String prevDesignation)
    {
        System.out.println("\nExperienced Hiring Details");
        System.out.println("Name : " + name);
        System.out.println("Previous Company : " + prevComp);
        System.out.println("Previous Salary : " + prevSal);
        System.out.println("Expected Salary : " + expSalary);
        System.out.println("Experience : " + expInYear + " Years");
        System.out.println("UAN : " + prevUAN);
        System.out.println("Designation : " + prevDesignation);
    }

    // Freelancer Hiring
    void hire(String name, String projName,
              String startDate, String endDate,
              int perHourRate)
    {
        System.out.println("\nFreelancer Hiring Details");
        System.out.println("Name : " + name);
        System.out.println("Project : " + projName);
        System.out.println("Start Date : " + startDate);
        System.out.println("End Date : " + endDate);
        System.out.println("Per Hour Rate : " + perHourRate);
    }
}

public class HiringApplication
{
    public static void main(String x[])
    {
        HR hr = new HR();

        // Fresher
        hr.hire(
            "Vishu",
            "Deogiri College",
            85.5f,
            78.2f,
            "BCS",
            "Java, SQL"
        );

        // Experienced
        hr.hire(
            "Rahul",
            "TCS",
            400000,
            700000,
            3,
            "UAN12345",
            "Java Developer"
        );

        // Freelancer
        hr.hire(
            "Amit",
            "Book Store Project",
            "01-06-2026",
            "30-09-2026",
            500
        );
    }
}