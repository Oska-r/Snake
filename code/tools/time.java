package code.tools;

public class time {
    /**
     * Pausiert aktuellen Thread um gegebene Zeit.
     * @param milisec wie lange Thread pausiert wird.
     */
    public static void wait(int milisec) {
        try {
            Thread.sleep(milisec);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
