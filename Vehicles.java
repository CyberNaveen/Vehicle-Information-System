public class Vehicles{
  String vnum,on,vt,bn,mn,ft;
  public Vehicles(String vnum,String on,String vt,String bn,String mn,String ft){
    this.vnum=vnum;
    this.on=on;
    this.vt=vt;
    this.bn=bn;
    this.mn=mn;
    this.ft=ft;
  }
  public String getVnum(){
    return vnum;
  }
  public String getOn(){
    return on;
  }
  public String getVt(){
    return vt;
  }
  public String getBn(){
    return bn;
  }
  public String getMn(){
    return mn;
  }
  public String getFt(){
    return ft;
  }
  public void setVnum(String vnum){
    this.vnum=vnum;
  }
  public void setOn(String on){
    this.on=on;
  }
  public void setVt(String vt){
    this.vt=vt;
  }
  public void setBn(String bn){
    this.bn=bn;
  }
  public void setMn(String mn){
    this.mn=mn;
  }
  public void setFt(String ft){
    this.ft=ft;
  }
  @Override
    public String toString(){
        return "Owner Name: "+on+"\nVehicle Type: "+vt+"\nBrand: "+bn+"\nModel: "+mn+"\nFuel Type: "+ft;
    }
}
