
/**
 * Extension of employee class representing adjunct employees
 *
 * @author Joshua Rysedorph, jrysedorph@sdccd.edu
 * @version V1.0
 * @since 5/16/26
 */
public class Adjunct extends Employee
{
    double hours, hrRate;
    
    /**
     * Parameterized constructor for adjunct employees
     */
    public Adjunct(String inName, int inYear, String inId, double inHrs, double inRate) {
        super(inName, inYear, inId);
        hours = inHrs;
        hrRate = inRate;
    }
    
    /**
     * ToString method for adjunct employee objects
     * 
     * @return string with name, id number, hire year, years of service, hours per year, hourly pay rate, and salary.
     */
    public String toString() {
        String ftString = String.format
        ("Name: %s\nID Number: %s\nYear Hired: %d, Years of Service: %d\nHours: %.2f, Hourly Rate: $%,.2f, Salary: $%,.2f\n",
        getName(), idNum, hireYear, getServiceYears(), hours, hrRate, hours * hrRate);
        
        return ftString;
    }
    
    /**
     * Gets salary
     * 
     * @return hourly rate times hours per year.
     */
    public double getSalary() {
        return hours * hrRate;
    }
}
