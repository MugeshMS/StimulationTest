package com.meteoros.stimulation;

import org.eclipse.paho.client.mqttv3.*;
import java.util.Random;

public class TelemetrySender {
    
    private static final String HOST = "tcp://20.153.138.18:1883"; 
    private static final Random random = new Random();

    public static void send(String credentialId, String name) {

        try {
            MqttClient client = new MqttClient(HOST, MqttClient.generateClientId());
            MqttConnectOptions options = new MqttConnectOptions();
            options.setUserName(credentialId);
            options.setCleanSession(true);

            client.connect(options);

            String payload = getPayload();
            MqttMessage message = new MqttMessage(payload.getBytes());
            message.setQos(1);

            client.publish("v1/devices/me/telemetry", message);
            System.out.println("Sent -> " + name);
            System.out.println(payload);

            client.disconnect();
            client.close();

        } catch (Exception e) {
            System.out.println("Error sending to " + name + " : " + e.getMessage());
        }
    }
    private static String getPayload() {

        String[] keys = {
            "data_R_Line_voltage",
            "data_Y_Line_voltage",
            "data_B_Line_voltage",
            "data_thvd1",
            "data_R_Line_current",
            "data_Y_Line_current",
            "data_B_Line_current",
            "data_Neutral_current",
            "data_R_Power_factor",
            "data_Y_Power_factor",
            "data_B_Power_factor",
            "data_thvd2",
            "data_R_Active_power",
            "data_Y_Active_power",
            "data_B_Active_power",
            "data_Three_Phase_Active_power",
            "data_thcv1",
            "data_thcv2",
            "data_thcv3",
            "data_Three_Phase_Reactive_power",
            "data_Frequency",
            "data_thvd3",
            "data_Three_Phase_Active_Energy_Hourly",
            "data_Three_Phase_App_Energy_Hourly",
            "data_Cummulative_Energy",
            "data_Cummulative_Energy_Apparent",
            "data_appwr1",
            "data_appwr2",
            "data_appwr3",
            "data_ap3pwr",
            "data_RY_Voltage",
            "data_YB_Voltage",
            "data_BR_Voltage"
        };

        StringBuilder json = new StringBuilder("{");

        for (int i = 0; i < keys.length; i++) {
            json.append("\"").append(keys[i]).append("\":").append(get());
            if (i < keys.length - 1) json.append(",");
        }

        json.append("}");
        return json.toString();
    }


    private static double get() {
        return 20 + (random.nextDouble() * 20); // random double 20–40
    }
}
