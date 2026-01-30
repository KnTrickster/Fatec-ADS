//link do projeto no Wokui, onde a simulação está disponível: https://wokwi.com/projects/402164916661432321

#define botaoPreto 2
#define botaoAmarelo 3
#define botaoBranco 4
int ledAzul = 11;
int ledAmarelo = 12;
int ledBranco = 13;

void setup() {
  // Configurar os pinos dos LEDs como OUTPUT
  pinMode(ledAzul, OUTPUT);
  pinMode(ledAmarelo, OUTPUT);
  pinMode(ledBranco, OUTPUT);

  // Configurar os pinos dos botões como INPUT_PULLUP
  pinMode(botaoPreto, INPUT_PULLUP);
  pinMode(botaoAmarelo, INPUT_PULLUP);
  pinMode(botaoBranco, INPUT_PULLUP);
}

void loop() {
  // Verificar o estado de cada botão e controlar os LEDs correspondentes
  if (digitalRead(botaoPreto) == LOW) {
    while (digitalRead(botaoAmarelo) == HIGH && digitalRead(botaoBranco) == HIGH){
      digitalWrite(ledBranco, HIGH);
      delay(500);
      digitalWrite(ledBranco, LOW);
      digitalWrite(ledAmarelo, HIGH);
      delay(500);
