package kfcapplication;

public class order {
	int orderID;
	long mobileNumber;
	String order;
	@Override
	public String toString() {
		return "order [orderID=" + orderID + ", mobileNumber=" + mobileNumber + ", order=" + order + "]";
	}
	public order(int orderID, long mobileNumber, String order) {
		super();
		this.orderID = orderID;
		this.mobileNumber = mobileNumber;
		this.order = order;
	}
	public int getOrderID() {
		return orderID;
	}
	public void setOrderID(int orderID) {
		this.orderID = orderID;
	}
	public long getMobileNumber() {
		return mobileNumber;
	}
	public void setMobileNumber(long mobileNumber) {
		this.mobileNumber = mobileNumber;
	}
	public String getOrder() {
		return order;
	}
	public void setOrder(String order) {
		this.order = order;
	}

}
