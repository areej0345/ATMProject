public class Session {

    // Step 1: States define karo
    public enum State {
        IDLE,
        PIN_ENTRY,
        AUTHENTICATED
    }

    // Step 2: Current state ka field
    private State currentState;

    // Step 3: Constructor - session shuru hote hi IDLE hoga
public Session() {
    this.currentState = State.IDLE;
}

// Step 4: State change karna
public void setState(State newState) {
    this.currentState = newState;
}

// Step 5: Current state dekhna
public State getState() {
    return currentState;
}

}