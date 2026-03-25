public class Main {
    public static void main(String[] args) {
        
        Student s = new Student("Ana", "Bogotá", "Ingeniería", 3, 1500.5);
        System.out.println(s);

        Staff st = new Staff("Luis", "Medellín", "Universidad Nacional", 2500.0);
        System.out.println(st);

        s.setProgram("Sistemas");
        s.setYear(4);
        s.setFee(1800);

        System.out.println("Después de cambios:");
        System.out.println(s);
    }
}
