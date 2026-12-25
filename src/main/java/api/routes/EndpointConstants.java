package api.routes;

import lombok.Getter;

@Getter
public class EndpointConstants {
	
	private EndpointConstants() {}
	
	public static final String CREATE_ACCOUNT="/api/createAccount";
	public static final String GET_USER_BY_EMAIL="/api/getUserDetailByEmail";
	public static final String UPDATE_ACCOUNT="/api/updateAccount";
	public static final String DELETE_ACCOUNT="/api/deleteAccount";
	public static final String VERIFY_LOGIN="/api/verifyLogin";
	public static final String SEARCH_PRODUCT="/api/searchProduct";
	

}
