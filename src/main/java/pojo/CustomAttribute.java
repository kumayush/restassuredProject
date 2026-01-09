package pojo;

public class CustomAttribute {
	private String attribute_code;
	private String value;
	
	public CustomAttribute(String attribute_code, String value) {
        this.attribute_code = attribute_code;
        this.value = value;
    }
    public String getAttribute_code() {
		return attribute_code;
	}
	public void setAttribute_code(String attribute_code) {
		this.attribute_code = attribute_code;
	}
	public String getValue() {
		return value;
	}
	public void setValue(String value) {
		this.value = value;
	}
	
}
