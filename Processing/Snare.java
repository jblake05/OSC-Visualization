class Snare {
  color bkgrd;
  
  Snare() {
     bkgrd = color(random(0, 255), random(0, 255), random(0, 255));
  }
  
  void show() {
    fill(bkgrd);
    stroke(0);
     
    rect(0, 0, width - 1, height - 1);  
  }
  
  
  void snare() { //changes background color
    bkgrd = color(random(0, 255), random(0, 255), random(0, 255), random(0, 127));
  }
  
}