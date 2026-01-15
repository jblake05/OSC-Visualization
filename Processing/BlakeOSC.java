import oscP5.*;
OscP5 oscP5;

Chord c;
Snare snr;
Kick kick;
ArrayList<Shape> shapes;
ArrayList<Hats> hats;
int rand;

void setup() {
  //Initialization
  frameRate(25);
  size(600, 600);
  shapes = new ArrayList<Shape>();
  hats = new ArrayList<Hats>();
  c = new Chord(0,0,0,0, color(0));
  snr = new Snare();
  kick = new Kick();
  oscP5 = new OscP5(this, 12000);
}

void draw() {
  background(0);
  //order of drawing -- snare, chords, kick, shapes, hats
  snr.show();
  c.show();
  kick.show(); //kick could be over chords or at any layer depending on wants
  
  for (int i = 0; i < shapes.size(); i++) { //handles shapes, removes them once scaled down
      shapes.get(i).show(); 
      if (shapes.get(i).isReleased) {
        shapes.remove(i);
      }
  }
  
  for (int j = 0; j < hats.size(); j++) { //handles hats, removes them once scaled down
      hats.get(j).show(); 
      if (hats.get(j).isReleased) {
        hats.remove(j);
      }
  }
}

void oscEvent(OscMessage oMessage) { //Processes oscMessages, creates new objects based off of message
  String[] info = oMessage.addrPattern().split(",");
  
  float[] vals = new float[info.length];
   for (int i = 0; i < info.length; i++) {
     vals[i] = Float.parseFloat(info[i]);
   }
 
  int ID = Integer.parseInt(info[0]);

  switch (ID) {
  //Case 1: Melody, Case 2: Chords, Case 3: Kick, Case 4: Snare
    case 1:
      rand = (int) random(1, 5);
      shapes.add(new Shape(vals[1], vals[2], vals[3], vals[4], rand));
      break;
    case 2:
      color chCol = color(random(0, 255), random(0, 255), random(0, 255));
      c = new Chord(vals[1], vals[2], vals[3], vals[4], chCol);
      break;
    case 3:
      kick.kick();
      break;
    case 4:
      snr.snare();
      break;
    case 5:
      hats.add(new Hats(vals[1], vals[2]));
      break;
    default:
      println("Default");
      break;
  }
}