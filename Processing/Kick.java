class Kick {

  float weight;
  boolean isKick;
  float stMap, val;
  int startMillis;
  
  Kick() {
     weight = 1;
     isKick = false;
     stMap = 1;
  }
  
  void show() {
    stroke(0);
    boolean down = false;
    
    if (isKick) {
      if (!down)
        stMap = map(millis() - startMillis, 0, 250, 5, 100); //Kick zooming, changes strokeWeight overtime on kick activation
      if (stMap >= 95) {
        stMap = map(millis() - startMillis, 250, 500, 100, 5); 
        down = true;
      }
      if (down && stMap <= 5) {
        isKick = false;
        stMap = 0;
      }
      strokeWeight(stMap);
      fill(255, 255, 255, 0);
      rect(0, 0, width - 1, height - 1);  

    }
     
  }
  
  void kick() {
    //start animation
    isKick = true;
    startMillis = millis();
  }
  
}