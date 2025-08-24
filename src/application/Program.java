package application;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Scanner;
import entities.Client;
import entities.Order;
import entities.OrderItem;
import entities.Product;
import entities.enums.OrderStatus;

public class Program {

	public static void main(String[] args) throws ParseException {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		/*
		 * Instanciamos aqui para que seja possivel fazer a entrada em formato data e
		 * depois converter para string para poder ser armazenada.
		 */
		System.out.println("Enter cliente data: ");
		System.out.print("Name: ");
		String name = sc.nextLine();
		System.out.print("Email: ");
		String email = sc.nextLine();
		System.out.print("Birth date (DD/MM/YYYY) : ");
		Date birthDate = sdf.parse(sc.next());

		Client client = new Client(name, email, birthDate);
		sc.nextLine();

		System.out.println("Enter order data: ");
		System.out.print("Status: ");
		OrderStatus status = OrderStatus.valueOf(sc.next());

		Order order = new Order(new Date(), status, client);
		/*
		 * Sabemos que na classe "Order" esta como "Date moment", que indica que
		 * precisamos gerar uma data atual, e podemos instanciar aqui com o "new Date()"
		 * que vamos conseguir gerar a data atual do sistema do usuario
		 */

		sc.nextLine();
		System.out.print("How many items to this order? ");
		int n = sc.nextInt();
		int cont = 0;
		for (int i = 0; i < n; i++) {
			sc.nextLine();
			cont++;
			System.out.println("Enter #" + cont + " item data: ");
			System.out.print("Product name: ");
			String productName = sc.nextLine();
			System.out.print("Product price: ");
			Double productPrice = sc.nextDouble();

			Product product = new Product(productName, productPrice);

			System.out.print("Quantity: ");
			int quantity = sc.nextInt();

			OrderItem orderItem = new OrderItem(quantity, productPrice, product);

			order.addItem(orderItem);
		}

		sc.nextLine();
		System.out.println("ORDER SUMMARY: ");
		System.out.println(order);
	}

}
