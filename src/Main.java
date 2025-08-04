import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<String>names = new ArrayList<String>();
        names.add("Lux");
        names.add("Anex");
        names.add("Sma");
        names.add("Anitah");
        names.add("Nanka");
        names.add("Ruth");
        names.add("Matt");
        names.set(2, "Nelisiwe");
        names.set(3, "Jack");
        names.remove("Lux");
        names.remove("Matt");

        System.out.println(names);

    }


}