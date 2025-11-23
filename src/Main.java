import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList();
        employees.add(new Employee("Ali", "09123456789", "Chef", (double)5.0E7F));
        employees.add(new Employee("Maryam", "09129876543", "Accountant", (double)4.0E7F));
        employees.add(new Employee("Reza", "09127654321", "Waiter", (double)3.0E7F));
        List<Customer> customers = new ArrayList();
        customers.add(new Customer("Hassan", "09351234567"));
        customers.add(new Customer("Fatemeh", "09359876543"));
        customers.add(new Customer("Mohammad", "09357654321"));
        customers.add(new Customer("Zahra", "09351112233"));
        customers.add(new Customer("Ahmad", "09354445566"));
        List<MenuItem> menu = new ArrayList();
        menu.add(new Food("Pizza", (double)450000.0F, "Medium", 25));
        menu.add(new Food("Burger", (double)250000.0F, "Mild", 15));
        menu.add(new Food("Pasta", (double)350000.0F, "Spicy", 20));
        menu.add(new Food("Salad", (double)150000.0F, "Mild", 10));
        menu.add(new Beverage("Tea", (double)60000.0F, "Large", "Hot"));
        menu.add(new Beverage("Coffee", (double)80000.0F, "Medium", "Hot"));
        menu.add(new Beverage("Soda", (double)50000.0F, "Small", "Cold"));
        menu.add(new Beverage("Juice", (double)70000.0F, "Medium", "Cold"));
        List<Order> orders = new ArrayList();
        Random random = new Random();

        for(Customer customer : customers) {
            for(int i = 0; i < 3; ++i) {
                Order order = new Order(customer);
                int itemCount = random.nextInt(3) + 2;

                for(int j = 0; j < itemCount; ++j) {
                    int menuIndex = random.nextInt(menu.size());
                    order.addItem((MenuItem)menu.get(menuIndex));
                }

                order.calculateTotal();
                orders.add(order);
            }
        }

        ((Employee)employees.get(0)).addHoursWorked(180);
        ((Employee)employees.get(1)).addHoursWorked(160);
        ((Employee)employees.get(2)).addHoursWorked(170);
        Customer mostLoyalCustomer = (Customer)customers.get(0);

        for(Customer customer : customers) {
            if (customer.getLoyaltyPoints() > mostLoyalCustomer.getLoyaltyPoints()) {
                mostLoyalCustomer = customer;
            }
        }

        System.out.println("=== اطلاعات کارمندان ===");

        for(Employee employee : employees) {
            System.out.println(employee.getInfo());
            System.out.println("حقوق محاسبه شده: " + employee.calculateSalary());
            System.out.println();
        }

        System.out.println("\n=== اطلاعات مشتریان ===");

        for(Customer customer : customers) {
            System.out.println(customer.getInfo());
        }

        System.out.println("\n=== وفادارترین مشتری ===");
        System.out.println(mostLoyalCustomer.getInfo());
        System.out.println("\n=== آیتم\u200cهای منو ===");

        for(MenuItem item : menu) {
            System.out.println(item.getDetails());
        }

        System.out.println("\n=== نمونه\u200cای از سفارش\u200cها ===");

        for(int i = 0; i < 3; ++i) {
            System.out.println(((Order)orders.get(i)).getOrderSummary());
            System.out.println();
        }

    }
}