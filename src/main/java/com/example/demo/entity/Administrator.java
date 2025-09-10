package com.example.demo.entity;

/**
 * 对应数据库表 administrator
 */
public class Administrator {
    private Integer manageID;
    private Integer manageSno;
    private Integer managePassword;

    // ===== Getter & Setter =====
    public Integer getManageID() {
        return manageID;
    }
    public void setManageID(Integer manageID) {
        this.manageID = manageID;
    }
    public Integer getManageSno() {
        return manageSno;
    }
    public void setManageSno(Integer manageSno) {
        this.manageSno = manageSno;
    }
    public Integer getManagePassword() {
        return managePassword;
    }
    public void setManagePassword(Integer managePassword) {
        this.managePassword = managePassword;
    }
}
