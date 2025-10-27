package com.sibsutis.devices;

import com.sibsutis.Printable;

public abstract class Device implements Printable {
    protected int device;
    protected int price;
    protected String ip;


    public Device(int id, int price, String ip) {
        this.device = id;
        this.price = price;
        this.ip = ip;
    }

    public int split() {
        return this.device;
    }

    public abstract String getDeviceType();

    @Override
    public String sprint() {
        return String.format("Device{id=%d, price=%d, ip=%s, type=%s}", 
                           device, price, ip, getDeviceType());
    }

    public int getDevice() {
        return device;
    }

    public int getPrice() {
        return price;
    }

    public String getIp() {
        return ip;
    }
}