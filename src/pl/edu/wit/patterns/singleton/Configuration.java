package pl.edu.wit.patterns.singleton;


public class Configuration {
    private String databaseUrl;

    private Configuration() {
        this.databaseUrl = "jdbc:mysql://localhost:3306/university";
    }

    private static class Holder {
        private static final Configuration INSTANCE = new Configuration();
    }

    public static Configuration getInstance() {
        return Holder.INSTANCE;
    }

    public String getDatabaseUrl() {
        return databaseUrl;
    }

    public static void main(String[] args) {
        Configuration c = Configuration.getInstance();
        System.out.println("Database URL: " + c.getDatabaseUrl());
    }
}
