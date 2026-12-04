package com.example.userapp.model;

public class PdfFile {
    private Integer id;
    private String filename;
    private String contentType;
    private byte[] data;

    public PdfFile() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getFilename() { return filename; }
    public void setFilename(String filename) { this.filename = filename; }

    public String getContentType() { return contentType; }
    public void setContentType(String contentType) { this.contentType = contentType; }

    public byte[] getData() { return data; }
    public void setData(byte[] data) { this.data = data; }
}