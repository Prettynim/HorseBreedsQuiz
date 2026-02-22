package Horses;

import java.util.Objects;

/**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
 *<pre>
 * Class         Animal.java
 * Description   An abstract class with two instance variables: breed and age.
 *               Serves as the root of the inheritance hierarchy for the 
 *               Horse Breeds Quiz application.
 * Project       Horse Breeds Quiz
 * Platform      jdk 25; NetBeans IDE 28; PC Windows 11
 * Course        CS 142, Winter 2026, Edmonds College
 * @author       <!>Young Min Kim<!>
 * Date          2/13/2026
 * History Log   2/13/2026 
 *</pre>
 ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
public abstract class Animal 
{
    // Protected instance variables to allow subclass access 
    protected String breed;
    protected int age;
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Constructor   Animal - Default
     * Description   Default constructor using this() to invoke the overloaded 
     *               constructor with baseline default values.
     * @author       <!>Young Min Kim<!>
     * Date          2/13/2026
     * History Log   2/13/2026
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public Animal() 
    {
        this("", 0);
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Constructor   Animal - Overloaded
     * Description   Initializes the animal instance with a specific breed and 
     *               age provided as arguments.
     * @param        breed String 
     * @param        age int
     * @author       <!>Young Min Kim<!>
     * Date          2/13/2026
     * History Log   2/13/2026
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public Animal(String breed, int age) 
    {
        this.breed = breed;
        this.age = age;
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Constructor   Animal - Copy Constructor
     * Description   Creates a new Animal instance by copying fields from another.
     * @param        another Animal 
     * @author       <!>Young Min Kim<!>
     * Date          2/13/2026
     * History Log   2/13/2026
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public Animal(Animal another) 
    {
        this.breed = another.breed;
        this.age = another.age;
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method        getBreed
     * Description   Getter method to return the breed of the animal.
     * @return       String - breed
     * @author       <!>Young Min Kim<!>
     * Date          2/13/2026
     * History Log   2/13/2026
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public String getBreed() 
    { 
        return breed; 
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method        setBreed
     * Description   Setter method to update the animal's breed name.
     * @param        breed String 
     * @author       <!>Young Min Kim<!>
     * Date          2/13/2026
     * History Log   2/13/2026
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public void setBreed(String breed) 
    { 
        this.breed = breed; 
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method        getAge
     * Description   Getter method to return the animal's age.
     * @return       int
     * @author       <!>Young Min Kim<!>
     * Date          2/13/2026
     * History Log   2/13/2026
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public int getAge() 
    { 
        return age; 
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method        setAge
     * Description   Setter method to update the animal's age.
     * @param        age int 
     * @author       <!>Young Min Kim<!>
     * Date          2/13/2026
     * History Log   2/13/2026
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public void setAge(int age) 
    { 
        this.age = age; 
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method        toString
     * Description   Provides a formatted string representation of the Animal object.
     * @return       String 
     * @author       <!>Young Min Kim<!>
     * Date          2/13/2026
     * History Log   2/13/2026
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    @Override
    public String toString() 
    {
        return "Breed: " + breed + ", Age: " + age;
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method        equals
     * Description   Checks for structural equality between this Animal and 
     *               another object based on breed and age match.
     * @param        obj Object 
     * @return       boolean 
     * @author       <!>Young Min Kim<!>
     * Date          2/13/2026
     * History Log   2/13/2026
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    @Override
    public boolean equals(Object obj) 
    {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Animal other = (Animal) obj;
        return age == other.age && Objects.equals(breed, other.breed);
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method        hashCode
     * Description   Generates a hash code for Animal objects using breed and age.
     * @return       int 
     * @author       <!>Young Min Kim<!>
     * Date          2/13/2026
     * History Log   2/13/2026
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    @Override
    public int hashCode() 
    {
        return Objects.hash(breed, age);
    }
}