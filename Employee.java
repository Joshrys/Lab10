
/**
 * Extension of person class that also hold hire year and id number of an employee.
 *
 * @author Joshua Rysedorph, jrysedorph@sdccd.edu
 * @version V1.0
 * @since 5/16/26
 */
public class Employee extends Person
{
    int hireYear;
    String idNum;
    
    /**
     * Default constructor for employee objects
     */
    public Employee () {
        super();
        hireYear = 0;
        idNum = "Onboarding";
    }
    
    /**
     * Parameterized constructor for employee objects
     * 
     * @param  inName  name of employee
     * @param  inYear  year hired
     * @parma  inNum  id number
     */
    public Employee (String inName, int inYear, String inNum) {
        setName(inName);
        hireYear = inYear;
        idNum = inNum;
    }
    
    /**
     * Method to check if two objects are the same class and have the same id number
     * 
     * @param  o  object to compare with
     * @return true if object's class and id num match, false if else  
     */
    public boolean equals(Object o) {
        boolean isEqual = false;
        if (o != null && getClass() == o.getClass()) {
            Employee copy = (Employee)o;
            if (idNum.equalsIgnoreCase(copy.idNum)) {
                isEqual = true;
            }
        }
        return isEqual;
    }
    
    /**
     * Calculates and returns the amount of years an employee has worked
     * 
     * @return amount of years worked
     */
    public int getServiceYears() {
        return CURRENT_YEAR - hireYear;
    }
    
    /**
     * Gets employee's year of hiring
     * 
     * @return hire year
     */
    public int getHireYear() {
        return hireYear;
    }
    
    /**
     * Gets employee's id number
     * 
     * @return id number
     */
    public String getIdNum() {
        return idNum;
    }
    
    /**
     * Sets employee's year of hiring
     * 
     * @param  inYear  year of hiring
     */
    public void setHireYear(int inYear) {
        hireYear = inYear;
    }
    
    /**
     * Sets employee's id number
     * 
     * @param  inIdNum  new id number
     */
    public void setIdNum(String inIdNum) {
        idNum = inIdNum;
    }
    
    /**
     * ToString method for employee objects
     * 
     * @return string with name, hire year, and years of service
     */
    public String toString() {
        String empString = super.toString() + String.format
        ("\nID Number: %s\nYear Hired: %d, Years of Service: %d\n", idNum, hireYear, CURRENT_YEAR - hireYear);
        return empString;
    }
}
