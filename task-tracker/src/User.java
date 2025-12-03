import java.io.Serializable;

public class User implements Serializable {
    private static final long serialVersionUID = 1L;
    public String uSER, pASS;
    public boolean adminIsYes;

    public User(String uSER, String pASS, boolean adminIsYes) {
        this.uSER = uSER;
        this.pASS = pASS;
        this.adminIsYes = adminIsYes;
    }
}
