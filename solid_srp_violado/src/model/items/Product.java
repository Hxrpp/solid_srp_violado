package model.items;

public class Product extends Item {
	private Double shipping;
	private Double insurance;
	
	public Product(String name,  Double cost,
			Double shipping, Double insureance) {
		super(name, cost);
		
		this.insurance = insureance;
		this.shipping = shipping;
	}
	
	public Double getShipping() {
		return shipping;
	}
	
	public Double getInsurance() {
		return insurance;
	}
	
	@Override
	public Double calculateFinalPrice() {
		// TODO criar somátorio de preços.
		return null;
	}
}
