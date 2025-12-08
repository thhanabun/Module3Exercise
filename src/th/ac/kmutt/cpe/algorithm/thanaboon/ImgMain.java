package th.ac.kmutt.cpe.algorithm.thanaboon;

import th.ac.kmutt.cpe.algorithm.thanaboon.image.Image;

public class ImgMain {

    public static Image brighten(Image img, int n){
        Image temp = new Image(img.getHeight(), img.getWidth());  
        for (int i = 0; i < temp.getHeight(); i++) {
            for (int j = 0; j < temp.getWidth(); j++) {
                int curPix = img.getPixels(i, j);
                if(curPix + n > 255){
                    temp.setPixels(i, j, 255);
                }else{
                    temp.setPixels(i, j, curPix + n);
                }
            }
        }
        return temp;
    }

    public static Image darken(Image img, int n){
        Image temp = new Image(img.getHeight(), img.getWidth());  
        for (int i = 0; i < temp.getHeight(); i++) {
            for (int j = 0; j < temp.getWidth(); j++) {
                int curPix = img.getPixels(i, j);
                if(curPix - n < 0){
                    temp.setPixels(i, j, 0);
                }else{
                    temp.setPixels(i, j, curPix - n);
                }
            }
        }
        return temp;
    }
    public static void main(String[] args) {
        Image img = new Image("src/th/ac/kmutt/cpe/algorithm/thanaboon/Wongsatorn.jpg");
        Image brighten = brighten(img,100);
        Image darken = darken(img,100);
        img.export("grayScaleWongsatorn.jpg");
        brighten.export("brightWongsatorn.jpg");
        darken.export("darkWongsatorn.jpg");
    }
}
