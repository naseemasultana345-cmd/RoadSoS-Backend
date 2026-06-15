package com.roadsos.dto;

public class DashboardResponse {

    private long totalUsers;
    private long totalHospitals;
    private long totalSOS;
    private long activeSOS;
    private long resolvedSOS;

    public DashboardResponse() {
    }

    public DashboardResponse(
            long totalUsers,
            long totalHospitals,
            long totalSOS,
            long activeSOS,
            long resolvedSOS) {

        this.totalUsers = totalUsers;
        this.totalHospitals = totalHospitals;
        this.totalSOS = totalSOS;
        this.activeSOS = activeSOS;
        this.resolvedSOS = resolvedSOS;
    }

    public long getTotalUsers() {
        return totalUsers;
    }

    public void setTotalUsers(long totalUsers) {
        this.totalUsers = totalUsers;
    }

    public long getTotalHospitals() {
        return totalHospitals;
    }

    public void setTotalHospitals(long totalHospitals) {
        this.totalHospitals = totalHospitals;
    }

    public long getTotalSOS() {
        return totalSOS;
    }

    public void setTotalSOS(long totalSOS) {
        this.totalSOS = totalSOS;
    }

    public long getActiveSOS() {
        return activeSOS;
    }

    public void setActiveSOS(long activeSOS) {
        this.activeSOS = activeSOS;
    }

    public long getResolvedSOS() {
        return resolvedSOS;
    }

    public void setResolvedSOS(long resolvedSOS) {
        this.resolvedSOS = resolvedSOS;
    }
}