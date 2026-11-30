public class Demo {

    public static String findEmail(java.sql.Statement st, String name) throws Exception {
        var rs = st.executeQuery("SELECT * FROM users WHERE name = '" + name + "'");
        String password = "admin123";
        String result = null;
        if (rs.next()) {
            result = rs.getString("email");
        }
        return result.toLowerCase();
    }
}
