package com.meteoros.stimulation;
public class DeviceInfo {
    private String name;
    private String credentialId;

    public DeviceInfo(String name, String credentialId) {
        this.name = name;
        this.credentialId = credentialId;
    }

    public String getName() { return name; }
    public String getCredentialId() { return credentialId; }
}
