package entities;

public class OrderItem {
private Integer quantity;
 private double price;

Product product;

public OrderItem(Integer quantity, double price, Product product) {
	this.quantity = quantity;
	this.price = price;
	this.product = product;
}

public Integer getQuantity() {
	return quantity;
}

public void setQuantity(Integer quantity) {
	this.quantity = quantity;
}

public double getPrice() {
	return price;
}

public void setPrice(double price) {
	this.price = price;
}

public Product getProduct() {
	return product;
}

public void setProduct(Product product) {
	this.product = product;
}

public double subTotal() {
	price=product.getPrice()*quantity;
	return price;
}
public String toString() {
	StringBuilder sb =new StringBuilder();
	sb.append(product.getName());
	sb.append(", ");
	sb.append(quantity);
	sb.append(", $");
	sb.append(subTotal());
	
	return sb.toString();
}
}
