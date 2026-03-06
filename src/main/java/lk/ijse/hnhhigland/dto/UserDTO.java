package lk.ijse.hnhhigland.dto;

public class UserDTO {
    private String userID;
    private String userName;
    private String userPassword;
    private String userRole;

    public UserDTO(String userID, String userName, String userPassword, String userRole) {
        this.userID = userID;
        this.userName = userName;
        this.userPassword = userPassword;
        this.userRole = userRole;
    }

    public UserDTO() {

    }

    public String getUserID() {
        return userID;
    }

    public String getUserName() {
        return userName;
    }

    public String getUserPassword() {
        return userPassword;
    }

    public String getUserRole() {
        return userRole;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setUserPassword(String userPassword) {
        this.userPassword = userPassword;
    }

    public void setUserRole(String userRole) {
        this.userRole = userRole;
    }

    @Override
    public String toString() {
        return "{ " + userID + ", " + userName + ", " + userPassword + ", " + userRole + " }";
    }
}
