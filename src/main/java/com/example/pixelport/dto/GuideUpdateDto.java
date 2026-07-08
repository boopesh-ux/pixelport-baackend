package com.example.pixelport.dto;

public class GuideUpdateDto {

    private String title;
    private String contentMarkdown;
    private String primaryHex;
    private String secondaryHex;

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getContentMarkdown() { return contentMarkdown; }
    public void setContentMarkdown(String contentMarkdown) { this.contentMarkdown = contentMarkdown; }

    public String getPrimaryHex() { return primaryHex; }
    public void setPrimaryHex(String primaryHex) { this.primaryHex = primaryHex; }

    public String getSecondaryHex() { return secondaryHex; }
    public void setSecondaryHex(String secondaryHex) { this.secondaryHex = secondaryHex; }

}
