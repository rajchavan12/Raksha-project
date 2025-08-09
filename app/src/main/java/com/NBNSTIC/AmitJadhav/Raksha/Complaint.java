package com.NBNSTIC.AmitJadhav.Raksha;
public class Complaint {
    private String id; // Add this field
    private String complainTitle;
    private String complainUsername;
    private String complainType;
    private String complainHostel;
    private String complainHouseNo;
    private String complainDetails;
    private String complainEmail;
    private boolean complainIsPrivate;
    private String complainReceivers;
    private long complainTime;
    private int status;

    // Default constructor required for calls to DataSnapshot.getValue(Complaint.class)
    public Complaint() {
    }

    public Complaint(String id, String complainTitle, String complainUsername, String complainType,
                     String complainHostel, String complainHouseNo, String complainDetails,
                     String complainEmail, boolean complainIsPrivate, String complainReceivers,
                     long complainTime, int status) {
        this.id = id;
        this.complainTitle = complainTitle;
        this.complainUsername = complainUsername;
        this.complainType = complainType;
        this.complainHostel = complainHostel;
        this.complainHouseNo = complainHouseNo;
        this.complainDetails = complainDetails;
        this.complainEmail = complainEmail;
        this.complainIsPrivate = complainIsPrivate;
        this.complainReceivers = complainReceivers;
        this.complainTime = complainTime;
        this.status = status;
    }

    // Getters and setters for all fields, including the ID
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getComplainTitle() {
        return complainTitle;
    }

    public void setComplainTitle(String complainTitle) {
        this.complainTitle = complainTitle;
    }

    public String getComplainUsername() {
        return complainUsername;
    }

    public void setComplainUsername(String complainUsername) {
        this.complainUsername = complainUsername;
    }

    public String getComplainType() {
        return complainType;
    }

    public void setComplainType(String complainType) {
        this.complainType = complainType;
    }

    public String getComplainHostel() {
        return complainHostel;
    }

    public void setComplainHostel(String complainHostel) {
        this.complainHostel = complainHostel;
    }

    public String getComplainHouseNo() {
        return complainHouseNo;
    }

    public void setComplainHouseNo(String complainHouseNo) {
        this.complainHouseNo = complainHouseNo;
    }

    public String getComplainDetails() {
        return complainDetails;
    }

    public void setComplainDetails(String complainDetails) {
        this.complainDetails = complainDetails;
    }

    public String getComplainEmail() {
        return complainEmail;
    }

    public void setComplainEmail(String complainEmail) {
        this.complainEmail = complainEmail;
    }

    public boolean isComplainIsPrivate() {
        return complainIsPrivate;
    }

    public void setComplainIsPrivate(boolean complainIsPrivate) {
        this.complainIsPrivate = complainIsPrivate;
    }

    public String getComplainReceivers() {
        return complainReceivers;
    }

    public void setComplainReceivers(String complainReceivers) {
        this.complainReceivers = complainReceivers;
    }

    public long getComplainTime() {
        return complainTime;
    }

    public void setComplainTime(long complainTime) {
        this.complainTime = complainTime;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }
}
