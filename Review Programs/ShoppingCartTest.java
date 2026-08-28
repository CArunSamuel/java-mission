class OrderItem{
	
	String name;
	double  quantity;
	double unitPrice;
	
	OrderItem(String name, double  quantity, 	double unitPrice){
		this.name = name;
		this.quantity = quantity;
		this.unitPrice = unitPrice;
	}
	
	double getUnitPrice(){
		return unitPrice;
	}
	
	double getQuantity(){
		return quantity;
	}
}

class ShoppingCart{
	
	OrderItem[] orderItems;	
	
	ShoppingCart(OrderItem[] orderItems){
		this.orderItems = orderItems;
	}
	
	double calculateOrderTotal(){
		
		double orderTotal = 0;
		for(int i = 0; i < orderItems.length; i++){
		double itemTotal = 	orderItems[i].getQuantity() * orderItems[i].getUnitPrice();
			orderTotal += itemTotal;
		}
		return orderTotal;
	}
	
}

public class ShoppingCartTest{
	public static void main(String[] args){
		
		OrderItem orderItem1 = new  OrderItem("Shoe" , 1 , 500.50 );
		OrderItem orderItem2 = new  OrderItem("watch" , 1 , 1500.50 );
		
		OrderItem[] orderItems = {orderItem1, orderItem2};
		
		ShoppingCart shoppingCart = new ShoppingCart(orderItems);
		// test = expectations;
		double result = shoppingCart.calculateOrderTotal();
		if(result == 2001){
			System.out.println("PASS");
		}
		else{
			System.out.println("FAILED");    // Test driven Development
		}
		
	}
		
}

/* interactive program 
//in seperate class dont disturb this class
user ta irunthu input ;
predefined orderitems like shoe , watch,  ++ 
quantity solalanum
price already defined 
ithuna porul nu sona vudane orderitem[] add aganum
final orderTotal */