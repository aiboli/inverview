
import java.util.*;

class DepNodeSulotion {
    public static void main(String[] args) {
        DepNodeClass dnc = new DepNodeClass();
        dnc.set_value("A", 5);
        dnc.set_value("B", 10);
        List<String> deps = new ArrayList<>();
        deps.add("A");
        deps.add("B");
        dnc.set_sum("C", deps);
        System.out.println(dnc.get_value("C") + "");
        List<String> deps2 = new ArrayList<>();
        deps2.add("C");
        deps2.add("C");
        deps2.add("A");
        dnc.set_sum("D", deps2);
        System.out.println(dnc.get_value("D") + "");
        dnc.set_value("A", 50);
        System.out.println(dnc.get_value("C") + "");
        System.out.println(dnc.get_value("D") + "");
    }
}