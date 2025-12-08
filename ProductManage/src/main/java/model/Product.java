package model;

public class Product {

	private int productId;
	private String productName;
	private int price;
	private int stock;
	private int categoryId;
	private String categoryName;

	public Product() {
   }
	
	public Product(int productId, String productName, int price, int stock,
			int categoryId, String categoryName) {
		this.productId = productId;
		this.productName = productName;
		this.price = price;
		this.stock = stock;
		this.categoryId = categoryId;
		this.categoryName = categoryName;
	}
	
	public int getProductId() {
		return productId;
	}
	
	public void setProductId(int productId) {
		this.productId = productId;
	}
	
	public String getProductName() {
		return productName;
	}
	
	public void setProductName(String productName) {
		this.productName = productName;
	}
	
	public int getPrice() {
		return price;
	}
	
	public void setPrice(int price) {
		this.price = price;
	}
	
	public int getStock() {
		return stock;
	}
	
	public void setStock(int stock) {
		this.stock = stock;
	}
	
	public int getCategoryId() {
		return categoryId;
	}
	
	public void setCategoryId(int categoryId) {
		this.categoryId = categoryId;
	}
	
	public String getCategoryName() {
		return categoryName;
	}
	
	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}
	
	@Override
	public String toString() {
		return "Product [productId=" + productId + ", productName=" + productName +
				", price=" + price + ", stock=" + stock + ", categoryId=" + categoryId +
				", categoryName=" + categoryName + "]";
	}
}
