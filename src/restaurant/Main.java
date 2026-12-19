package restaurant;

import java.util.Scanner;
import java.util.Locale;

public class Main {
    private static void printDish(Dish dish) {
        System.out.printf("%s | price %.2f | portions %d%n",
                dish.getName(), dish.getPrice(), dish.getPortions());
    }

    private static void printOrder(RestaurantOrder order) {
        System.out.printf("%s | quantity %d | total %.2f | paid %s%n",
                order.getDishName(), order.getQuantity(), order.total(), order.isPaid());
    }

    public static void main(String[] args) {
        Dish[] menu = {
                new Dish("Soup", 1800, 8),
                new Dish("Pasta", 2900, 6),
                new Dish("Salad", 2100, 5)
        };
        System.out.println("Menu");
        for (Dish dish : menu) {
            printDish(dish);
            System.out.printf("  Two portions cost %.2f%n", dish.priceFor(2));
        }

        Dish customDish = new Dish();
        try (Scanner scanner = new Scanner(System.in).useLocale(Locale.US)) {
            System.out.print("Enter a dish name: ");
            if (scanner.hasNextLine()) {
                customDish.setName(scanner.nextLine());
            }
            System.out.print("Enter price: ");
            if (scanner.hasNextDouble()) {
                customDish.setPrice(scanner.nextDouble());
            }
            System.out.print("Enter number of portions: ");
            if (scanner.hasNextInt()) {
                customDish.setPortions(scanner.nextInt());
            }
        }
        System.out.println("Custom dish before preparation");
        printDish(customDish);
        System.out.println("Prepare one portion: " + customDish.prepare(1));
        printDish(customDish);

        Table table = new Table(4, 4, false);
        Table spareTable = new Table();
        System.out.printf("Table %d seats 3 guests: %s%n", table.getNumber(), table.canSeat(3));
        System.out.println("Reserve table: " + table.reserve(3));
        System.out.println("Reserved: " + table.isReserved());
        table.release();
        System.out.println("After release: " + table.isReserved());
        System.out.printf("Default table %d has %d seats%n", spareTable.getNumber(), spareTable.getSeats());

        RestaurantOrder order = new RestaurantOrder(menu[0].getName(), menu[0].getPrice(), 2, false);
        RestaurantOrder defaultOrder = new RestaurantOrder();
        defaultOrder.setQuantity(2);
        System.out.printf("Default order unit price %.2f%n", defaultOrder.getUnitPrice());
        System.out.println("Default order");
        printOrder(defaultOrder);
        System.out.println("Order before changes");
        printOrder(order);
        System.out.println("Add one item: " + order.addItems(1));
        System.out.println("Pay: " + order.pay());
        System.out.println("Order after changes");
        printOrder(order);
        System.out.println("Add after payment: " + order.addItems(1));
        System.out.println("Dishes created: " + Dish.getCreatedCount());
    }
}
