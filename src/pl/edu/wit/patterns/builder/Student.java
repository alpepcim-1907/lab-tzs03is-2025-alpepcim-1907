package pl.edu.wit.patterns.builder;


public class Student {
    private String firstName;
    private String lastName;
    private String email;

    private Student(Builder builder) {
        this.firstName = builder.firstName;
        this.lastName = builder.lastName;
        this.email = builder.email;
    }

    public static class Builder {
        private String firstName;
        private String lastName;
        private String email;

        public Builder firstName(String firstName) {
            this.firstName = firstName;
            return this;
        }

        public Builder lastName(String lastName) {
            this.lastName = lastName;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Student build() {
            return new Student(this);
        }
    }

    @Override
    public String toString() {
        return firstName + " " + lastName + " (" + email + ")";
    }

    public static void main(String[] args) {
        Student s = new Student.Builder()
                .firstName("Anna")
                .lastName("Kowalska")
                .email("anna.kowalska@edu.pl")
                .build();
        System.out.println(s);
    }
}
