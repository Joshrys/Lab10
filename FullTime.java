
/**
 * This class is an extension of the employee class, and represents full time employees
 *
 * @author Joshua Rysedorph, jrysedorph@sdccd.edu
 * @version V1.0
 * @since 5/16/26
 */
public class FullTime extends Employee
{
    double salary;
    
    /**
     * Empty default constructor for full time employee objects 
     */
    public FullTime() {
        
    }
    
    /**
     * Parameterized constructor for full time employee objects
     */
    public FullTime(String inName, int inYear, String inId, double inSal) {
        super(inName, inYear, inId);
        salary = inSal;
    }
    
    /**
     * ToString method for full time employee objects
     * 
     * @return string with name, id number, hire year, years of service, and salary
     */
    public String toString() {
        String ftString = String.format
        ("Name: %s\nID Number: %s\nYear Hired: %d, Years of Service: %d\nSalary: $%,.2f\n",
        getName(), idNum, hireYear, getServiceYears(), salary);
        
        return ftString;
    }
    
    /**
     * Gets salary
     * 
     * @return salary
     */
    public double getSalary() {
        return salary;
    }
    
    /**
     * Sets salary
     * 
     * @param  inSal  new salary
     */
    public void setSalary(double inSal) {
        salary = inSal;
    }
}
