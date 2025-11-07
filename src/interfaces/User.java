package interfaces;

public class User implements IUser, IAuthorization{

    @Override
    public String getLogin() {
        return "";
    }

    @Override
    public String getPassword() {
        return "";
    }

    @Override
    public String getUserName() {
        return "";
    }

    @Override
    public String getToken(byte[] s) {
        return "";
    }
}
