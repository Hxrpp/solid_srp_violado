package model;

import java.util.ArrayList;
import java.util.List;

public class Invoice {
    private String customer;
    private List<Item> items = new ArrayList<>();
    
    public List<Item> getItems() {
		return items;
	}

	public void setItems(List<Item> items) {
		this.items = items;
	}

	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}

	public Invoice(String customer) {
        this.customer = customer;
    }

    public boolean addItem(Item item) {
    	return items.add(item);
    }
    
    public double calculateTotal() {
        double total = 0;
        for (Item item : items) {
            total += item.getPrice() * item.getQuantity();
        }
        return total;
    }

}
