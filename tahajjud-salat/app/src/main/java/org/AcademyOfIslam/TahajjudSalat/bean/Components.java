package org.AcademyOfIslam.TahajjudSalat.bean;


public class Components {
    private String afterFont;
    private String afterWord;
    private int buttonId;
    private String content;
    private int detailId;
    private String font;
    private int id;
    private String title;
    private String type;

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getDetailId() {
        return this.detailId;
    }

    public void setDetailId(int detailId) {
        this.detailId = detailId;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public int getButtonId() {
        return this.buttonId;
    }

    public void setButtonId(int buttonId) {
        this.buttonId = buttonId;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getFont() {
        return this.font;
    }

    public void setFont(String font) {
        this.font = font;
    }

    public String getAfterWord() {
        return this.afterWord;
    }

    public void setAfterWord(String afterWord) {
        this.afterWord = afterWord;
    }

    public String getAfterFont() {
        return this.afterFont;
    }

    public void setAfterFont(String afterFont) {
        this.afterFont = afterFont;
    }
}
