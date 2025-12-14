package day4;

public class PaymentDetails extends PurchaseDetails {
	public void paymentType() {
		System.out.println("Enter the Payment Type");
	}
	public void paymentId() {
		System.out.println("Enter the Payment Transaction Id:");
	}
	public void paymentSuccess() {
		System.out.println("Your Payment has Successfully Done");
	}
	public static void main(String[] args) {
		PaymentDetails pd=new PaymentDetails();
		pd.shopName();
		pd.purchaseName();
		pd.paymentType();
		pd.paymentId();
		pd.paymentSuccess();
	}

}

// Multilevel Inheritance
// Hierarchy Inheritance
