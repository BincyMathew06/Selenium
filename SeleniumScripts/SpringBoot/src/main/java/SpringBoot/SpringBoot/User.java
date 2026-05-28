package SpringBoot.SpringBoot;

public class User {
	
	private String firstName;
	private String lastName;
	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	
	
	public User(String firstName,String lastName) {
		
		this.firstName=firstName;
		this.lastName=lastName;
		
	
	}

	
	/*public product(String name , String description,double price,int category_id) {
	  
	  setName(name);
	  setDescription(description);
	  setPrice(price);
	  setCategory_id(category_id);
  }*/
}
