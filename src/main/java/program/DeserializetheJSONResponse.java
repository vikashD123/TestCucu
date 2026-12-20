package program;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown=true)
public class DeserializetheJSONResponse {

	/*{
    "name": "Tenali3 Ramakrishna",
    "email": "tenali3@example.com",
    "gender": "male",
    "status": "active"

	 */
	
	public String name;
	public String email;
	public String gender;
	public String status;
	
	
	
	
	
}
