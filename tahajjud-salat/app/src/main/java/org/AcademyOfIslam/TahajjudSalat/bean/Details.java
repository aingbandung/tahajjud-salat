package org.AcademyOfIslam.TahajjudSalat.bean;


public class Details {
    private int categoryId;
    private int count;
    private int downloadId;
    private int id;
    private String isBookMark;
    private String name;

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCategoryId() {
        return this.categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public int getDownloadId() {
        return this.downloadId;
    }

    public void setDownloadId(int downloadId) {
        this.downloadId = downloadId;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIsBookMark() {
        return this.isBookMark;
    }

    public void setIsBookMark(String isBookMark) {
        this.isBookMark = isBookMark;
    }

    public int getCount() {
        return this.count;
    }

    public void setCount(int count) {
        this.count = count;
    }
}
