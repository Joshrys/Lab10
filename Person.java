
/**
 * Class to create a person object which holds a name.
 *
 * @author Joshua Rysedorph, @jrysedorph@sdccd.edu
 * @version V1.0
 * @since 5/16/26
 */
public class Person
{
    private String name;
    public static final int CURRENT_YEAR = 2025;
    
    /**
     * Default constructor for person objects
     */
    public Person () {
        name = "No name yet";
    }
    
    /**
     * Parameterized constructor for person objects
     * 
     * @param  name  person's name
     */
    public Person (String name) {
        name = name;
    }
    
    /**
     * Method to set the name of a person object
     * 
     * @param  inName  new name
     */
    public void setName(String inName) {
        name = inName;
    }
    
    /**
     * Method to retrieve name of a person object
     * 
     * @return  name  name of person object
     */
    public String getName() {
        return name;
    }
    
    /**
     * ToString method for person objects
     */
    public String toString() {
        return name;
    }
}
