import java.util.*;

class MenuSolution {
    public static void main(String[] args) {
        List<List<Object>> menuOne = new ArrayList<>();
        String[] orderOne = new String[]{"burger", "pasta"};
        String[] orderTwo = new String[]{"coke", "pizza", "burger"};
        String[] orderThree = new String[]{"sandwich", "coke"};
        
        // Adding menu items: [price, description]
        menuOne.add(Arrays.asList(5.00, "pizza"));
        menuOne.add(Arrays.asList(8.00, "sandwich,coke"));
        menuOne.add(Arrays.asList(4.00, "pasta"));
        menuOne.add(Arrays.asList(2.00, "coke"));
        menuOne.add(Arrays.asList(6.00, "pasta, coke,pizza"));
        menuOne.add(Arrays.asList(8.00, "burger,coke,pizza"));
        menuOne.add(Arrays.asList(5.00, "sandwich"));

        Menu mn = new Menu();
        System.out.println(mn.solution(menuOne, orderOne));
        mn = new Menu();
        System.out.println(mn.solution(menuOne, orderTwo));
        mn = new Menu();
        System.out.println(mn.solution(menuOne, orderThree));

        // Test case 2: Different price ranges
        List<List<Object>> menuTwo = new ArrayList<>();
        menuTwo.add(Arrays.asList(12.50, "steak"));
        menuTwo.add(Arrays.asList(3.25, "fries"));
        menuTwo.add(Arrays.asList(7.75, "chicken,salad"));
        menuTwo.add(Arrays.asList(1.50, "water"));
        menuTwo.add(Arrays.asList(9.00, "fish,rice,vegetables"));
        menuTwo.add(Arrays.asList(15.00, "lobster,wine"));
        String[] order = new String[]{"rice", "water"};
        Menu mn2 = new Menu();
        double result = mn2.solution(menuTwo, order);
        System.out.println(mn2.solution(menuOne, orderThree));
        System.out.println("Minimum cost for order: " + result);
        
        // Test case 3: Single items only
        List<List<Object>> menuThree = new ArrayList<>();
        menuThree.add(Arrays.asList(3.00, "coffee"));
        menuThree.add(Arrays.asList(4.50, "tea"));
        menuThree.add(Arrays.asList(6.00, "juice"));
        menuThree.add(Arrays.asList(2.75, "soda"));
        menuThree.add(Arrays.asList(5.25, "smoothie"));
        
        // Test case 4: Complex combinations
        List<List<Object>> menuFour = new ArrayList<>();
        menuFour.add(Arrays.asList(25.00, "premium_steak,wine,dessert,salad"));
        menuFour.add(Arrays.asList(18.50, "seafood_platter,bread,soup"));
        menuFour.add(Arrays.asList(14.75, "chicken_dinner,sides,drink"));
        menuFour.add(Arrays.asList(22.00, "surf_and_turf,appetizer,wine"));
        
        // Test case 5: Budget-friendly options
        List<List<Object>> menuFive = new ArrayList<>();
        menuFive.add(Arrays.asList(1.00, "chips"));
        menuFive.add(Arrays.asList(2.50, "hotdog"));
        menuFive.add(Arrays.asList(3.75, "nachos,cheese"));
        menuFive.add(Arrays.asList(4.25, "burger,fries"));
        menuFive.add(Arrays.asList(5.50, "combo_meal,drink"));
        
        // Test case 6: Empty menu
        List<List<Object>> menuSix = new ArrayList<>();
        
        // Test case 7: Same prices, different items
        List<List<Object>> menuSeven = new ArrayList<>();
        menuSeven.add(Arrays.asList(10.00, "pasta_carbonara"));
        menuSeven.add(Arrays.asList(10.00, "chicken_alfredo"));
        menuSeven.add(Arrays.asList(10.00, "beef_stroganoff"));
        menuSeven.add(Arrays.asList(10.00, "vegetarian_lasagna"));
        
        // Display all menus
        System.out.println("=== Menu Test Cases ===\n");
        
        System.out.println("Menu One (Original):");
        displayMenu(menuOne);
        
        System.out.println("\nMenu Two (Different price ranges):");
        displayMenu(menuTwo);
        
        System.out.println("\nMenu Three (Single items):");
        displayMenu(menuThree);
        
        System.out.println("\nMenu Four (Complex combinations):");
        displayMenu(menuFour);
        
        System.out.println("\nMenu Five (Budget-friendly):");
        displayMenu(menuFive);
        
        System.out.println("\nMenu Six (Empty menu):");
        displayMenu(menuSix);
        
        System.out.println("\nMenu Seven (Same prices):");
        displayMenu(menuSeven);
    }
    
    public static void displayMenu(List<List<Object>> menu) {
        if (menu.isEmpty()) {
            System.out.println("  (Empty menu)");
            return;
        }
        for (int i = 0; i < menu.size(); i++) {
            List<Object> item = menu.get(i);
            System.out.printf("  %d. $%.2f - %s%n", (i+1), item.get(0), item.get(1));
        }
    }
}