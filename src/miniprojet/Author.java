package miniprojet;

public class Author {
	private String name, email;
	private char gender;
	
	public String getName() {
		return this.name;
	}
	public String getEmail() {
		return this.email;
	}
	public char getGender() {
		return this.gender;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public void setGender(char gender) {
		this.gender = gender;
	}
	
	public Author(String name, String email, char gender) {
		this.name = name;
		this.email = email;
		this.gender = gender;
	}

}
