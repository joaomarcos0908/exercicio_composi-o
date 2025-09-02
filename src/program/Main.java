package program;

import java.text.ParseException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter; 
import java.util.Scanner;

import entities.Client;
import entities.Order;
import entities.OrderItem;
import entities.Product;
import entities.enumeracao.OrderStatus;

public class Main {

	public static void main(String[] args) throws ParseException {
		
		Scanner sc= new Scanner(System.in);
		DateTimeFormatter fmtDate=DateTimeFormatter.ofPattern("dd/MM/yyyy");
		
		System.out.println("enter client data:");
		System.out.println("NAME:");
		String name= sc.nextLine();
		System.out.println("EMAIL:");
		String email= sc.nextLine();
		System.out.println("Birth date (DD/MM/YYYY):");
		LocalDate birthdate=LocalDate.parse(sc.next(),fmtDate);
		
		System.out.println();
		System.out.println("Enter a order data:");
		System.out.print("status:");
		sc.	nextLine();
		String status=sc.nextLine();
		Order order= new Order(LocalDateTime.now(),OrderStatus.valueOf(status), new Client(name,email,birthdate));
		
		System.out.println("How many item to this order?");
		Integer n=sc.nextInt();
		for(int i=1;i<=n;i++) {
			System.out.println("enter #"+ i +" intem data :");
			System.out.println("Product name: ");
			sc.nextLine();
			String nameProduct=sc.nextLine();
			System.out.println("Product price:");
			double priceProduct=sc.nextDouble();
			System.out.println("Quantity: ");
			Integer quantityProduct=sc.nextInt();
		   OrderItem item= new OrderItem(quantityProduct, priceProduct, new Product(nameProduct, priceProduct));
			order.addItem(item);
			
		}
		System.out.println("Order Sumary:");
		System.out.println("Order moment: "+order.getMoment());
		System.out.println("Order status: "+order.getStatus());
		System.out.println("Client: "+order.getClient());
		System.out.println("Order Items:");
		for(OrderItem i: order.getItems()) {
			System.out.println(i);
			
		}
        System.out.println("Total price: "+"$ "+String.format("%.2f",order.total()));
		sc.close();
	}

}
