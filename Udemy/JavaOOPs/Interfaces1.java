package JavaOOPs;

/**
 * The Interfaces1 interface defines a contract for classes that implement it.
 * It contains abstract methods that must be implemented by any concrete class.
 * 
 * Interfaces in Java provide a way to achieve abstraction and multiple inheritance.
 */
public interface Interfaces1 {

    /**
     * Abstract method representing an action related to Aashish.
     * Implementing classes must provide a definition for this method.
     */
    public void Aashish();

    /**
     * Abstract method representing an action related to Monika.
     * Implementing classes must provide a definition for this method.
     */
    public void Monika();

    /**
     * Abstract method representing an action related to Sourabh.
     * Implementing classes must provide a definition for this method.
     */
    public void Sourabh();

    /**
     * Abstract method representing an action related to Akhilendra.
     * Implementing classes must provide a definition for this method.
     */
    public void Akhilendra();

    /**
     * Abstract method representing an action related to Aashish2.
     * Note that the 'public' modifier is optional in interface methods 
     * as all methods in an interface are implicitly public and abstract.
     */
    void Aashish2(); 
}