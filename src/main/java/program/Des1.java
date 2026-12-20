package program;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown=true)
public class Des1 {

	public String name;
	public String email;
	public  String gender;
	public String status;
	
}
