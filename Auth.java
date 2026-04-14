class Auth {
    private String username = "Dhivya";
    private String password = "divi@123";

    boolean login(String u, String p) {
        return username.equalsIgnoreCase(u) && password.equals(p);
    }
}