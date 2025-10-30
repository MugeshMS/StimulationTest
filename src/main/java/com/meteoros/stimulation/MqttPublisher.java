package com.meteoros.stimulation;
import org.eclipse.paho.client.mqttv3.MqttClient;
import org.eclipse.paho.client.mqttv3.MqttMessage;
import org.eclipse.paho.client.mqttv3.MqttConnectOptions;

public class MqttPublisher {

    private final String host = "tcp://20.153.138.18:1883";

    public void publish(String accessId, double value) {
        try {
            MqttClient client = new MqttClient(host, MqttClient.generateClientId());

            MqttConnectOptions options = new MqttConnectOptions();
            options.setUserName(accessId);
            options.setAutomaticReconnect(true);

            client.connect(options);

            String payload = "{ \"temperature\": " + value + " }";

            MqttMessage message = new MqttMessage(payload.getBytes());
            message.setQos(1);

            client.publish("v1/devices/me/telemetry", message);
            client.disconnect();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
