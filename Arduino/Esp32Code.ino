#include <WiFi.h>

const char* ssid="TeslaRoadster";
const char* password="chrischris";
int sensorPin = 32;
int analogValue = 0;
char temp = '1';
char humidity;
int internalLED = 2;

WiFiServer server(80);
WiFiClient client;

float floatMap(float x, float in_min, float in_max, float out_min, float out_max) {
  return (x - in_min) * (out_max - out_min) / (in_max - in_min) + out_min;
}

void setup() {
  
  //Server
  Serial.begin(9600);
  Serial.println("start");

  pinMode(4, INPUT);
  pinMode(internalLED, OUTPUT);
  digitalWrite(internalLED, LOW);
  
  delay(1000);
 
  WiFi.begin(ssid, password);
 
  while (WiFi.status() != WL_CONNECTED) {
    delay(1000);
    Serial.println("Connecting to WiFi..");
  }
 
  Serial.println("Connected to the WiFi network");
  Serial.println(WiFi.localIP());
  digitalWrite(internalLED, HIGH);
 
  server.begin();
}

void blinkLED() {

  for(int x = 0; x < 25; x++) {
    digitalWrite(internalLED, LOW);
    delay(100);
    digitalWrite(internalLED, HIGH);
    delay(100);
  }

}

void loop() {
  // read the input on analog pin GPIO35:
  int analogValue = analogRead(sensorPin);
  int temp = map(analogValue, 0, 4095, 0, 50);
  // Rescale to potentiometer's voltage (from 0V to 3.3V):
  float humidity = floatMap(analogValue, 0, 4095, 0.0, 60);

  String tempStr = String(temp);
  String humidityStr = String(humidity);

  if (client.connected()) {
    Serial.println("Client connected...");
    Serial.print("Writing temperature data...");
    Serial.println(temp);
    client.println(tempStr);
    Serial.print("Writing humidity data...");
    Serial.println(humidity);
    client.println(humidityStr);
    client.print('\n');
  }

  // Check for incoming connections
  if (!client || !client.connected()) {
    client = server.available();
    if (!client) {
      delay(100);
      return; // No client available, return to loop
    }
    Serial.println("Incoming data available...");
  }

  // Receive data from client
  if (client.available()) {
    String data = client.readStringUntil('\n');
    Serial.println("Data received.");
    Serial.println("Setting device temperature..." + data);
    blinkLED();
  } else {
    Serial.println("No incoming data...");
  }

  // Close client if disconnected
  if (!client.connected()) {
    client.stop();
    Serial.println("Client disconnected");
  }

  delay(100);
}