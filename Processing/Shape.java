class Shape {
  
  float stroke, pitch, pan, release, amp, rotation;
  int rand, startMillis;
  boolean isReleased;
  color col;
  
  Shape(float pitch, float pan, float release, float amp, int rand) {
    this.pitch = pitch;
    this.pan = pan;
    this.release = release;
    this.amp = amp;
    this.rand = rand;
    col = color(random(0, 255), random(0, 255), random(0, 255));
    startMillis = millis();
    rotation = random(0, PI);
  }
  
  void show() {
    float aMap = map(amp, 0, 0.75, 1, width/4);
    float xMap = map(pan, -1, 1, aMap, width - aMap);
    float yMap = map(pitch, 48, 71, height - aMap, aMap);

    //draws a pitch and pan based shape, then rotates it randomly, scales down over time
    pushMatrix();
    
    translate(xMap, yMap);
    rotate(rotation);
    strokeWeight(2);
    fill(col); 
    stroke(col);
    float scMap = map(millis() - startMillis, 0, release*1000, 0, aMap); 
     
     if (scMap >= aMap)
       isReleased = true;
    
    float size = aMap - scMap;
    
    switch (rand) {
     case 1:
       rect(0, 0, size, size);
       break;
     case 2:
       circle(0, 0, size);
        break;
     case 3:
       triangle(0, 0, size, -size, (2*size), 0);
       break;
     case 4:
       line(0, 0, size, size);
       break;
     default: 
       rect(0, 0, size, size);
       break;
      }
      popMatrix();
    }
}