package org.AcademyOfIslam.TahajjudSalat.bean;


public class Category {
    private int id;
    private String isBookMark;
    private String name;
    private int parentId;

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getParentId() {
        return this.parentId;
    }

    public void setParentId(int parentId) {
        this.parentId = parentId;
    }

    public String getIsBookMark() {
        return this.isBookMark;
    }

    public void setIsBookMark(String isBookMark) {
        this.isBookMark = isBookMark;
    }
}
