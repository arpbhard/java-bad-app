public class NekoE2E {
  public static void main(String[] args) {
    String q = "SELECT * FROM users WHERE id = " + args[0];
PreparedStatement st = conn.prepareStatement(
  "SELECT * FROM users WHERE id = ?");
st.setString(1, userId);
}
