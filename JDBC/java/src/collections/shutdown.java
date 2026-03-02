package collections;

import java.io.IOException;

public class shutdown {
    public static void main(String[] args) {
        try {
            // This command shuts down the system immediately
            Runtime.getRuntime().exec("shutdown -s -t 0");
            System.out.println("Shutting down the system...");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

