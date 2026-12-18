package api.routes;

import lombok.Getter;

public class EndpointConstants {
	
	private EndpointConstants() {}
	
	private final @Getter String CREATE_ACCOUNT="/api/createAccount";
	private final @Getter String GET_USER_BY_EMAIL="/api/getUserDetailByEmail";
	private final @Getter String UPDATE_ACCOUNT="/api/updateAccount";
	private final @Getter String DELETE_ACCOUNT="/api/deleteAccount";
	private final @Getter String VERIFY_LOGIN="/api/verifyLogin";
	private final @Getter String SEARCH_PRODUCT="/api/searchProduct";
	

}
