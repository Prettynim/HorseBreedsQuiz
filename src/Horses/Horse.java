package Horses;

import java.text.DecimalFormat;
import java.util.Objects;

/**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
 *<pre>
 * Class         Horse.java
 * Description   A subclass of the Animal class representing a horse breed.
 *               Implements Comparable to allow sorting by breed and age.
 * Project       Horse Breeds Quiz
 * Platform      jdk 25; NetBeans IDE 28; PC Windows 11
 * Course        CS 142--Project 2, Winter 2026, Edmonds College
 * @author       <!>Young Min Kim<!>
 * Date          2/16/2026
 * History Log   2/16/2026 
 * @see          Horses.Animal
 * @see          java.lang.Comparable
 *</pre>
 *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
public class Horse extends Animal implements Comparable<Horse> 
{
    // Private instance variables for horse-specific attributes
    private double weight;      // Maximum weight of male horses
    private boolean isRacing;   // Race horse status
    private String description; // Brief text description of the breed
    
    private final DecimalFormat oneDecimal = new DecimalFormat("#,##0.0");
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Constructor   Horse() - Default
     * Description   Default constructor using this() to invoke the overloaded 
     *               constructor with baseline default values.
     * @author       <!>Young Min Kim<!>
     * Date          2/13/2026
     * History Log   2/13/2026
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public Horse() 
    {
        this("", 0, 0.0, false, "");
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Constructor   Horse() - Overloaded
     * Description   Full constructor initializing all attributes. Uses super()
     *               to set breed and age in the Animal parent class. 
     * @param        breed String - The breed of the horse.
     * @param        age int - The age of the horse.
     * @param        weight double - The average weight.
     * @param        isRacing boolean - Racing status.
     * @param        description String - Text description.
     * @author       <!>Young Min Kim<!>
     * Date          2/13/2026
     * History Log   2/13/2026
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public Horse(String breed, int age, double weight, boolean isRacing, String description) 
    {
        super(breed, age); 
        this.weight = weight;
        this.isRacing = isRacing;
        this.description = description;
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Constructor   Horse() - Copy Constructor
     * Description   Creates a new Horse instance by copying fields from an 
     *               existing source Horse object.
     * @param        other Horse 
     * @author       <!>Young Min Kim<!>
     * Date          2/13/2026
     * History Log   2/13/2026
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public Horse(Horse other) 
    {
        super(other.getBreed(), other.getAge());
        this.weight = other.weight;
        this.isRacing = other.isRacing;
        this.description = other.description;
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Method        getWeight
     * Description   Getter method to return the weight of the horse breed.
     * @return       double
     * @author       <!>Young Min Kim<!>
     * Date          2/16/2026
     * History Log   2/16/2026
     * </pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public double getWeight() 
    { 
        return weight; 
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Method        setWeight
     * Description   Setter method to update the weight of the horse breed.
     * @param        weight double 
     * @author       <!>Young Min Kim<!>
     * Date          2/16/2026
     * History Log   2/16/2026
     * </pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public void setWeight(double weight) 
    { 
        this.weight = weight; 
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Method        getRacing
     * Description   Getter method to return the racing status of the horse.
     * @return       boolean 
     * @author       <!>Young Min Kim<!>
     * Date          2/16/2026
     * History Log   2/16/2026
     * </pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public boolean getRacing() 
    { 
        return isRacing; 
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Method        setRacing
     * Description   Setter method to update the racing status of the horse.
     * @param        isRacing boolean 
     * @author       <!>Young Min Kim<!>
     * Date          2/16/2026
     * History Log   2/16/2026
     * </pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public void setRacing(boolean isRacing) 
    { 
        this.isRacing = isRacing; 
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Method        getDescription
     * Description   Getter method to return the breed description.
     * @return       String 
     * @author       <!>Young Min Kim<!>
     * Date          2/16/2026
     * History Log   2/16/2026
     * </pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public String getDescription() 
    { 
        return description; 
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Method        setDescription
     * Description   Setter method to update the breed description.
     * @param        description String 
     * @author       <!>Young Min Kim<!>
     * Date          2/16/2026
     * History Log   2/16/2026
     * </pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public void setDescription(String description) 
    { 
        this.description = description; 
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Method        getBreed
     * Description   Required override to access the breed field from the 
     *               abstract Animal parent class.
     * @return       String 
     * @author       <!>Young Min Kim<!>
     * Date          2/13/2026
     * History Log   2/16/2026
     * </pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    @Override
    public String getBreed() 
    { 
        return breed; 
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method        compareTo()
     * Description   Compares two horses by breed name (case-insensitive) 
     *               and then by age for tie-breaking.
     * @param        another Horse 
     * @return       int
     * @author       <!>Young Min Kim<!>
     * Date          2/13/2026
     * History Log   2/13/2026
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    @Override
    public int compareTo(Horse another) 
    {
        if (this.getBreed().equalsIgnoreCase(another.getBreed())) 
        {
            return Integer.compare(this.age, another.age);
        }
        return this.getBreed().compareToIgnoreCase(another.getBreed());
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Method        toString()
     * Description   Provides a formatted string summary of the horse including 
     *               parent attributes and formatted weight.
     * @return       String 
     * @author       <!>Young Min Kim<!>
     * Date          2/13/2026
     * History Log   2/16/2026
     * </pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    @Override
    public String toString() 
    {
        return super.toString() + ", Weight: " + oneDecimal.format(weight) + 
               ", Racing: " + isRacing;
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Method        equals()
     * Description   Checks for structural equality between this Horse and another 
     *               object based on all parent and child fields.
     * @param        obj Object 
     * @return       boolean 
     * @author       <!>Young Min Kim<!>
     * Date          2/13/2026
     * History Log   2/16/2026
     * </pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    @Override
    public boolean equals(Object obj) 
    {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        if (!super.equals(obj)) return false;
        
        Horse horse = (Horse) obj;
        return Double.compare(horse.weight, weight) == 0 && 
               isRacing == horse.isRacing && 
               Objects.equals(description, horse.description);
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Method        hashCode()
     * Description   Generates a consistent hash code based on the combined 
     *               parent and child attributes.
     * @return       int 
     * @author       <!>Young Min Kim<!>
     * Date          2/13/2026
     * History Log   2/16/2026
     * </pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    @Override
    public int hashCode() 
    {
        return Objects.hash(super.hashCode(), weight, isRacing, description);
    }
}