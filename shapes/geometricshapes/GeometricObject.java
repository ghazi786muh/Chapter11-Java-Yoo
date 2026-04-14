package shapes.geometricshapes;


import java.util.Date;

public class GeometricObject {

private String color;
private boolean filled;
private Date dateCreated = new Date();

public GeometricObject() {
    this.color = "white";
    this.filled = false;
 
 }
public GeometricObject(String userColor, boolean userFilled) {
 this.color = userColor;
 this.filled = userFilled;
 
 }

public String getColor() {
  return this.color;
 }
public void setColor(String color) {
  this.color = color;
 }
public boolean getFilled() {
  return this.filled;
 }
public void setFilled(boolean filled) {
 this.filled = filled;
 }
public Date getDateCreated() {
 return this.dateCreated;
 }
public String toString() {
 return this.dateCreated+"\nColor: "+this.color+"\nFilled: "+this.filled;
 }

}
