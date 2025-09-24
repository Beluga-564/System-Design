package DesignPatterns.CreationalDesignPatterns;

class Logger {
    public static Logger logger = null;
    public static Logger getLogger() throws Exception {
        if (logger == null) {
            synchronized(Logger.class) {
                if (logger == null) { // double checking mechanism is very imp
                    logger = new Logger();
                }
            }
        }
        return logger;
    } 

    public void log(String message) {
        System.out.println("Log: " + message);
    }
}

public class SingletonDesignPattern {
    public static void main(String[] args) {
        try {
            Logger logger = Logger.getLogger();
            logger.log("Hello World");
        } catch(Exception ex) {
            System.out.println("Exception Occured " + ex.getMessage());
        }
    }
}
