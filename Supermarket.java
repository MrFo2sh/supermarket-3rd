import java.util.Scanner;

public class Supermarket {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("1) list all items in menu.");
            System.out.println("2) add item to menu.");
            System.out.println("3) Create Order.");
            System.out.println("4) Exit.");

            int choice  = sc.nextInt();

            sc.nextLine();

            switch (choice) {
                case 1:
                    {
                        System.out.println("Menu:\n" + Item.menu);
                        break;
                    }

                case 2:
                    {
                        System.out.println("Enter item name: ");
                        String name = sc.nextLine();
                        System.out.println("Enter item price: ");
                        double price = sc.nextDouble();

                        System.out.println("Enter 1 for F&V, 2 for Dairy products: ");
                        choice = sc.nextInt();
                        sc.nextLine();
                        if(choice == 1){
                            System.out.println("Enter weight (in kgs): ");
                            double weight = sc.nextDouble();
                            FruitAndVegies fav = new FruitAndVegies(name, price, weight);
                            Item.menu.add(fav);
                            sc.nextLine();
                        }
                        else if (choice ==2 ){
                            System.out.println("Enter expDate: ");
                            String expDate = sc.nextLine();
                            System.out.println("Brand name: ");
                            String brandName = sc.nextLine();

                            Dairy d = new Dairy(name, price, expDate, brandName);
                            Item.menu.add(d);
                        }
                        else {
                            System.out.println("Invalid choice.");
                        }
                        break;
                    }

                    case 3:
                    {
                        System.out.println("Enter 1 if existing customer, 2 for a new customer: ");
                        choice = sc.nextInt();
                        sc.nextLine();

                        Customer customer = null;
                        if(choice == 1){
                            System.out.println("Enter customer name: ");
                            String customerName = sc.nextLine();
                            customer = Customer.findCustomerByname(customerName);
                            if(customer == null) {
                                System.out.println("Customer not found!");
                                break;
                            }


                        }
                        else if (choice == 2){
                            System.out.println("Enter customer name: ");
                            String customerName = sc.nextLine();

                            System.out.println("Enter customer addr: ");
                            String customerAddr = sc.nextLine();

                            customer = new Customer(customerName, customerAddr);
                        }

                        Order order = new Order(customer);

                        while(true){
                            System.out.println("Enter item name or 'checkout' to exit.");
                            String itemName = sc.nextLine();

                            if(itemName.equalsIgnoreCase("checkout"))
                                break;

                            Item item = Item.findItemByName(itemName);

                            if(item == null){
                                System.err.println("Invalid item name");
                                continue;
                            }

                            order.addItem(item);

                        }
                        System.out.println(order);

                        break;
                    }

                    case 4:{
                        System.exit(0);
                    }
            
                default:
                    System.out.println("Wrong choice.");;
            }
        }
    }
}
