package vendora.app.util;

public final class BaseURL {
    private BaseURL() {} 
    public static final String BASE_URL ="/api/v1/stanel";
    public static final String PRODUCTS_URL = BASE_URL+"/products";
    public static final String USERS_URL = BASE_URL+"/users";
    public static final String CART_URL = BASE_URL+"/carts";
    public static final String STORES_URL = BASE_URL+"/stores";
    public static final String STORE_OWNERS_URL = BASE_URL+"/stores-owners";

}
