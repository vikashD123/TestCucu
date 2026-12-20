package program;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown=true)
public class DesiVal {

	public String name;
	public String email;
	public String status;
	public String gender;

}
