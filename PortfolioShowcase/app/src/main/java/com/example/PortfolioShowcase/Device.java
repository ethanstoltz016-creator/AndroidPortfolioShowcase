package com.example.PortfolioShowcase;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Device {
    public String ipAddress, status, macAddress, vendorName;
    public List<Integer> openPorts;

    public Device(String ipAddress) {
        this.ipAddress = ipAddress;
        this.status = "Scanning...";
        this.macAddress = "N/A";
        this.vendorName = "Unknown";
        this.openPorts = new ArrayList<>();
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Device device = (Device) o;
        return Objects.equals(ipAddress, device.ipAddress) &&
                Objects.equals(status, device.status) &&
                Objects.equals(openPorts, device.openPorts) &&
                Objects.equals(macAddress, device.macAddress) &&
                Objects.equals(vendorName, device.vendorName);
    }


    @Override
    public String toString() {
        return "Device{" +
                "ipAddress='" + ipAddress + '\'' +
                ", status='" + status + '\'' +
                ", macAddress='" + macAddress + '\'' +
                ", vendorName='" + vendorName + '\'' +
                ", openPorts=" + openPorts +
                '}';
    }
}
