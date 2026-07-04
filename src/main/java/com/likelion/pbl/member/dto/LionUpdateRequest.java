package com.likelion.pbl.member.dto;

public class LionUpdateRequest {
    private String major; private int generation; private String part; private String studentId;
    public LionUpdateRequest() {}
    public String getMajor()      { return major; }
    public int    getGeneration() { return generation; }
    public String getPart()       { return part; }
    public String getStudentId()  { return studentId; }
    public void setMajor(String v)      { major = v; }
    public void setGeneration(int v)    { generation = v; }
    public void setPart(String v)       { part = v; }
    public void setStudentId(String v)  { studentId = v; }
}
