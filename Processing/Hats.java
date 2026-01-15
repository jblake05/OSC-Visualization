class Hats {
 
  float rate, pan;
  int startMillis;
  boolean isReleased;
  color c;
  
  Hats(float rate, float pan){
    this.rate = rate;
    this.pan = pan;
    isReleased = false;
    startMillis = millis();
    c = color(random(0, 255), random(0, 255), random(0, 255));
  }
  
  void show() {
    float size = 10;
    float xMap = map(pan, -1, 1, size, width - size);
    float yMap = map(rate, 0.5, 1.5, height - size, size);
    
    //Draws a pitch and pan based x, then scales it down over time
    float scMap = map(millis() - startMillis, 0, 1000, 0, size); 
     
     if (scMap >= size)
       isReleased = true;
    
    float diff = size - scMap;
    
    fill(c);
    stroke(c);
    line(xMap, yMap, xMap + diff, yMap + diff);
    line(xMap, yMap + diff, xMap + diff, yMap);
  }
  
  
}