import java.util.*;

class DepNodeClass {

    private HashMap<String, DepNode> nodes;
    public DepNodeClass() {
        nodes = new HashMap<>();
    }

    public void set_value(String node, int value) {
        // This method would set the value of a node in a dependency graph
        // Implementation would depend on how the graph is structured
        if (nodes.containsKey(node)) {
            nodes.get(node).setValue(value);
        } else {
            DepNode nn = new DepNode(value);
            nodes.put(node, nn);
        }
    }

    public void set_sum(String node, List<String> dependencies) {
        // This method would set the sum of values of dependencies for a node
        // Implementation would depend on how the graph is structured
        if (nodes.containsKey(node)) {
            DepNode depNode = nodes.get(node);
            List<DepNode> depList = new ArrayList<>();
            for (String dep : dependencies) {
                if (nodes.containsKey(dep)) {
                    depList.add(nodes.get(dep));
                }
            }
            depNode.setDependencies(depList);
        } else {
            DepNode nn = new DepNode(dependencies.stream().map(nodes::get).toList());
            nodes.put(node, nn);
        }
        
    }

    public Integer get_value(String node) {
        // This method would return the value of a node in a dependency graph
        // Implementation would depend on how the graph is structured
        if (!nodes.containsKey(node)) {
            throw new IllegalArgumentException("Node not found: " + node);
        }
        Integer sum = 0;
        if (nodes.get(node).getValue() == null) {
            for(DepNode dep : nodes.get(node).getDependencies()) {
                sum += get_value(dep);
            }
            return sum;
        }
        return nodes.get(node).getValue();
    }

    public Integer get_value(DepNode node) {
        // This method would return the value of a node in a dependency graph
        // Implementation would depend on how the graph is structured
        Integer sum = 0;
        if (node.getValue() == null) {
            for(DepNode dep : node.getDependencies()) {
                sum += get_value(dep);
            }
            return sum;
        }
        return node.getValue();
    }

    public class DepNode {
        private Integer value;
        private List<DepNode> dependencies;

        public DepNode(int value) {
            this.value = value;
            this.dependencies = new ArrayList<>();
        }

        public DepNode(List<DepNode> dependencies) {
            this.dependencies = dependencies;
        }

        public Integer getValue() {
            return value;
        }

        public void setValue(Integer value) {
            this.value = value;
        }

        public List<DepNode> getDependencies() {
            return dependencies;
        }

        public void addDependency(DepNode node) {
            dependencies.add(node);
        }

        public void setDependencies(List<DepNode> dependencies) {
            this.dependencies = dependencies;
        }
    }
}