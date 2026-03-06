package lk.ijse.hnhhigland.dto;

public class CategoryDTO {
    private String categoryID;
    private String categoryName;

    public CategoryDTO(){}

    public CategoryDTO(String categoryID, String categoryName) {
        this.categoryID = categoryID;
        this.categoryName = categoryName;
    }

    public String getCategoryID() {
        return categoryID;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryID(String categoryID) {
        this.categoryID = categoryID;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    @Override
    public String toString() {
        return "{ " + categoryID + ", " + categoryName + '}';
    }
}
