class Chord {
  float p1, p2, p3, p4, stMap, kickX;
  color chCol;
  
  Chord(float p1, float p2, float p3, float p4, color chCol) {
    this.p1 = p1;
    this.p2 = p2;
    this.p3 = p3;
    this.p4 = p4;
    this.chCol = chCol;
    kickX = 0;
  }
  
  void show() {   
    //Draws chords based off of pitch
    float p1Map = map(p1, 60, 82, height - 100, 100);
    float p2Map = map(p2, 60, 82, height - 100, 100);
    float p3Map = map(p3, 60, 82, height - 100, 100);
    float p4Map = map(p4, 60, 82, height - 100, 100);
    
    stroke(chCol);
    strokeWeight(2);
    int j = 0;
    int oper1 = 25;
    int oper2 = 0;
    int i = 0;

  while (i <= width) {
    if (j%2 == 0) {
      oper1 = 0;
      oper2 = -25;
    }
    else {
      oper1 = -25;
      oper2 = 0;
    }
    //draws a pattern of triangles
    line(i, p1Map + oper1, i + 50, p1Map + oper2);
    line(i, p2Map + oper1, i + 50, p2Map + oper2);
    line(i, p3Map + oper1, i + 50, p3Map + oper2);
    line(i, p4Map + oper1, i + 50, p4Map + oper2);

    j++;
    i+=50;
    }
  }

}