package pojo;

import java.util.List;

public class Address {
	private int region_id;
	private String country_id;
    private List<String> street;
    private String telephone;
    private String postcode;
    private String city;
    private String firstname;
    private String lastname;
    private boolean default_shipping;
    private boolean default_billing;
    private List<CustomAttribute> custom_attributes;
    
    public int getRegion_id() {
		return region_id;
	}
	public void setRegion_id(int region_id) {
		this.region_id = region_id;
	}
	public String getCountry_id() {
		return country_id;
	}
	public void setCountry_id(String country_id) {
		this.country_id = country_id;
	}
	public List<String> getStreet() {
		return street;
	}
	public void setStreet(List<String> street) {
		this.street = street;
	}
	public String getTelephone() {
		return telephone;
	}
	public void setTelephone(String telephone) {
		this.telephone = telephone;
	}
	public String getPostcode() {
		return postcode;
	}
	public void setPostcode(String postcode) {
		this.postcode = postcode;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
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
	public boolean isDefault_shipping() {
		return default_shipping;
	}
	public void setDefault_shipping(boolean default_shipping) {
		this.default_shipping = default_shipping;
	}
	public boolean isDefault_billing() {
		return default_billing;
	}
	public void setDefault_billing(boolean default_billing) {
		this.default_billing = default_billing;
	}
	public List<CustomAttribute> getCustom_attributes() {
		return custom_attributes;
	}
	public void setCustom_attributes(List<CustomAttribute> custom_attributes) {
		this.custom_attributes = custom_attributes;
	}
	
}
