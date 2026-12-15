const int sensor = 2, led = 13;
void setup() {
pinMode(sensor, INPUT_PULLUP);
pinMode(led, OUTPUT);
Serial.begin(9600);
}

void loop() {
if (digitalRead(sensor) == LOW) {
digitalWrite(led, HIGH);
Serial.println("Vibration detected!");
delay(500);
} else {
digitalWrite(led, LOW);
}
}

