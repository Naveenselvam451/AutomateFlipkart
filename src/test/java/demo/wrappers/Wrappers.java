package demo.wrappers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.rmi.server.ExportException;
import java.time.Duration;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */
    String url = "https://www.flipkart.com/";
    WebDriver driver;

    public Wrappers(WebDriver driver){
        this.driver = driver;
    }

    public void navigateToHomePage(){
        if(!this.driver.getCurrentUrl().equals(this.url)){
            this.driver.get(this.url);
        }
    }

    public boolean searchForProduct(String product){
        try {
            WebElement search = driver.findElement(By.xpath("//input[@title='Search for Products, Brands and More']"));
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@title='Search for Products, Brands and More']")));
            search.clear();
            search.sendKeys(product);
            search.sendKeys(Keys.ENTER);

            return true;
        } catch (Exception e) {
            System.out.println("Error while searing for a product: " + e.getMessage());
            return false;
        }

    }


    public boolean sortBy(String sortby){
        try {
            WebElement sorting = driver.findElement(By.xpath("//div[text()='"+sortby+"']"));
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='"+sortby+"']")));
            sorting.click();
            return true;
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println("Error occurs while sorting a product: " + e.getMessage());
            return false;
        }

    }

    public boolean countOfItems(String Rating){
        try {
           
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
           // wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='XQDdHH' and number(text())<="+Rating+"]")));
            List<WebElement> sorting = driver.findElements(By.xpath("//div[@class='XQDdHH' and number(text())<="+Rating+"]"));
            if(sorting.size()!=0){
            int count = sorting.size();
            System.out.println("Count of Items: "+count);
            }else{
                System.out.println("No Product available in the mentioned rating");
            }
           
            return true;
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println("Error occurs while get the countOfItems: " + e.getMessage());
            return false;
        }
    }

    public boolean DiscountOfPercentage(int Percentage){
        try {
           List<WebElement> discountele = driver.findElements(By.xpath("//div[@class='UkUFwK']/span"));
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='UkUFwK']/span")));
            String ProductWithPercentage = "";
            for( WebElement ele : discountele ){
                String discountText = ele.getText();
                String discountPercentage = discountText.replaceAll("[^0-9]", "");
                int value =Integer.parseInt(discountPercentage);
               // System.out.println(value);
                if(value>Percentage){
                    WebElement TitleEle = ele.findElement(By.xpath("./ancestor::a//div[@class='KzDlHZ']"));
                    String Title = TitleEle.getText();
                     ProductWithPercentage= "Title of the Product: "+Title+ " Discount Percentage: "+discountPercentage +"%";
                    System.out.println(ProductWithPercentage);
                }
            }
            if(ProductWithPercentage==""){
                System.out.println("No Product avaliable for this discount percentage");
            }

            return true;
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println("Error occurs while get the discount percentage: " + e.getMessage());
            return false;
        }

    }

    public class ProductData {
       public String image;
       public String productTitle;
       public int reviewcount;

        public ProductData(String image,String productTitle,int reviewcount){
            this.image =image;
            this.productTitle =productTitle;
            this.reviewcount = reviewcount;
        }

        @Override
        public String toString(){
            return "Title: " + productTitle + " ,ReviewCount: "+ reviewcount +" ,Image URL" +image;
        }
        
    }

    public boolean TitleAndImageurl(){
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
             wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='slAVV4']")));
            List<WebElement> parent = driver.findElements(By.xpath("//div[@class='slAVV4']"));

            ArrayList<ProductData> productData = new ArrayList<>();
           
            for(WebElement review : parent){
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",review);
                int reviewcount =0;
                String Producttext =review.findElement(By.xpath(".//a[@class='wjcEIp']")).getText().trim();
                try {
                    // wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'afFzxY')]/span[@class=\"Wphh3N\"]")));
                    
                     WebElement reviewEle = review.findElement(By.xpath("./div[contains(@class,'afFzxY')]/span[@class=\"Wphh3N\"]"));
                      reviewcount =Integer.parseInt(reviewEle.getText().trim().replaceAll("[^0-9]",""));
                     // System.out.println(reviewcount);
                } catch (Exception e) {
                    // TODO: handle exception
                    reviewcount=0;
                }
               
                String ImageUrl = review.findElement(By.xpath(".//img[@class='DByuf4']")).getAttribute("src");
               
                productData.add(new ProductData(ImageUrl, Producttext, reviewcount));
            }
            productData.sort((a,b)->Integer.compare(b.reviewcount, a.reviewcount));

            for(int i=0;i<Math.min(5,productData.size());i++){
                System.out.println(productData.get(i));
             }

           
            return true;

        } catch (Exception e) {
            // TODO: handle exception
            System.out.println("Error occurs while get the Title and Image URL: " + e.getMessage());

            return false;
        }

    }

    
}
