const int touch = 2, led = 13;
void setup() {
pinMode(touch, INPUT_PULLUP);
pinMode(led, OUTPUT);
Serial.begin(9600);
}
void loop() {
if (digitalRead(touch) == LOW) {
digitalWrite(led, HIGH);
Serial.println("Finger detected");
} else {
digitalWrite(led, LOW);
Serial.println("No finger");
}
delay(200);
}



////int sensor=2, led=13;

void setup() {
  pinMode(sensor,INPUT);
  pinMode(led,OUTPUT);
}

void loop() {
  digitalWrite(led,digitalRead(sensor));
}