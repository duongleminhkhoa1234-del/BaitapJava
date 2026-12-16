package chuong2;

public class vidu {

    int x;
    int y;

    public vidu() {
        this.x = 0;
        this.y = 0;
    }
    public void khoi_gan(int a, int b) {
        this.x = a;
        this.y = b;
    }

    
    public void di_chuyen(int dx, int dy) {
        this.x += dx;
        this.y += dy;
    }

    
    void hien_thi() {
        System.out.print("Toa do: ");
        System.out.print("(x, y) = (" + x + "," + y + ")\n");
    }


    public static void main(String[] args) {
         vidu p1 = new vidu();
        p1.hien_thi();

         p1.khoi_gan(3, 5);        
        p1.hien_thi();

       p1.di_chuyen(2, 5);       
        p1.hien_thi();

        System.out.print("\n");
     }
  }

