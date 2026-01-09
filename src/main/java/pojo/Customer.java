package pojo;

import java.util.List;

public class Customer {
	private int id;
	private String email;
    private String firstname;
    private String lastname;
    private int group_id;
    private List<Address> addresses;
    private ExtensionAttributes extension_attributes;
    private List<CustomAttribute> custom_attributes;
    
    public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getFirstname() {
		return firstname;
	}
	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}
	public String getLastname() {
		return lastname;
	}
	public void setLastname(String lastname) {
		this.lastname = lastname;
	}
	public int getGroup_id() {
		return group_id;
	}
	public void setGroup_id(int group_id) {
		this.group_id = group_id;
	}
	public List<Address> getAddresses() {
		return addresses;
	}
	public void setAddresses(List<Address> addresses) {
		this.addresses = addresses;
	}
	public ExtensionAttributes getExtension_attributes() {
		return extension_attributes;
	}
	public void setExtension_attributes(ExtensionAttributes extension_attributes) {
		this.extension_attributes = extension_attributes;
	}
	public List<CustomAttribute> getCustom_attributes() {
		return custom_attributes;
	}
	public void setCustom_attributes(List<CustomAttribute> custom_attributes) {
		this.custom_attributes = custom_attributes;
	}
	


}
