package locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class L_5 {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

//		driver.get("http://demowebshop.tricentis.com/");
//		driver.findElement(By.linkText("Log in")).click();
//System.out.println("-----------------------------------------");
//		driver.get("https://www.facebook.com/");
//		driver.findElement(By.partialLinkText("Forgot")).click();
//System.out.println("-----------------------------------------");		
//		driver.get("https://demowebshop.tricentis.com/");
//		driver.findElement(By.className("button-1 search-box-button\"")).click();

//System.out.println("-----------------------------------------");	

		driver.get("https://www.flipkart.com/");
		Thread.sleep(4000);
		List<WebElement> link = driver.findElements(By.tagName("a"));
		System.out.println(link.size());
		for (WebElement alllinks : link) {
			System.out.println(alllinks.getText());
		}

	}

}
/*
 
 436



Login









Cart

Become a Seller





Minutes
Mobiles
TVs & Appliances
Electronics
Fashion
Home & Kitchen
Beauty & toys
Furniture
Flight Bookings
Grocery









Apple iPhone 16
From ₹55,999*
Galaxy S24 5G
From ₹40,999
Motorola-G57 Power
Just ₹13,999*
Vivo T4x 5G
From ₹14,999*
Poco-C75 5G
Just ₹7,999
Samsung Galaxy A35 5G
From₹17,999









Brand Directory
OPPO Reno15 Pro
OPPO Reno15 Pro Mini
Republic Day Sale
MOTOROLA Edge 70
Ray-Ban Meta Smart Glasses
MOTOROLA g67 power 5G
Wedding Sale
Lehenga
Google Pixel 10 Pro Fold
iPhone 17
iPhone Air
vivo v60e
moto g06 power 5g
Apple iPhone 17 Pro Max
Google Pixel 10
Google Pixel 10 Pro
Google Pixel 10 Pro XL
Samsung Galaxy Z Flip7 5G
REDMI Note 14 SE 5G
Mens Watch
Womens Watch
Men's Jackets
Nothing Phone 3
Soundbars
Rings
Earrings
Sony Soundbars
Jewellery
Airpods
JBL Soundbars
Urbn Power Banks
Boult Wireless Earphones
Bose Soundbars
Oneplus Wireless Earphones
vivo X Fold 5
MOTOROLA Edge 60 5G
SAMSUNG Galaxy S25 Edge
MOTOROLA Razr 60
CMF Phone 2 Pro
Google Pixel 9A
SAMSUNG F16
Nothing Phone 3a
iPhone 16e
SAMSUNG Galaxy S25 Ultra
SAMSUNG Galaxy S25 Plus
SAMSUNG Galaxy S25
iPhone 16
iPhone 16 Plus
iPhone 16 Pro
iPhone 16 Pro Max
vivo V50
OPPO Reno13 Pro
POCO X7
realme 14 Pro Plus
REDMI Note 14 Pro+ 5G
OPPO Find X8
CMF by Nothing Phone 1
Infinix Note 40 Pro 5G
iPhone 15
Infinix Note 40 5G
Vivo x 100
SAMSUNG Flip5
SAMSUNG Fold5
Flipkart Axis Bank Super Elite Credit card
5G Mobile Phones
Grievance Redressal
Track Orders
Manage Orders
MOBILES
Infinix SMART 10
OPPO Reno 14 Pro
Motorola g64 5G
OPPO Reno 12
Motorola G45 5G
Motorola Edge 50 Fusion
Realme 12+ 5G
Infinix Smart 8
vivo V30
Samsung Galaxy S24 5G
Infinix HOT 30i
Realme 10 Pro 5G
Motorola 5g Phone
Realme 5g Smartphone
Apple 5g Phone
Iqoo 5g Phones
Oneplus 5g Phones
Vivo 5g Phones
Oppo 5g Smart Phones
4G Mobile
Nokia Mobile
Samsung Mobile
Oppo Mobile
Vivo Mobile
Apple Mobile
CAMERA
GoPro Action Camera
Nikon Camera
Canon Camera
Sony Camera
Canon DSLR
Nikon DSLR
LAPTOPS
Asus ROG Ally
MacBook Pro M2
Premium Laptop
ASUS ROG Strix SCAR 16 (2023) Core i9 13th Gen
ASUS ROG Zephyrus M16 (2023) Core i9 13th Gen
ASUS Zenbook 14 OLED (2022)
Realme Book Prime Core i5 11th Gen
Microsoft Surface Go Pentium 128GB
Apple Laptops
Acer Laptops
Lenovo Laptops
Dell Laptops
Asus Laptops
HP Laptops
Msi Laptops
Samsung Laptops
2 in 1 Laptops
Infinix INBook Y1 Plus
SAMSUNG Galaxy Book3
12th Gen Intel Core Laptops
TVS
TV
LG TV
Sony TV
Samsung TV
TCL TV
Mi TV
Panasonic TV
OnePlus TVs
Iffalcon Tv
32 Inch TV
40 Inch TV
43 Inch TV
50 Inch TV
55 Inch TV
65 Inch TV
75 Inch TV
LED TV
OLED TV
QLED TV
Electric Cookers
Air Fryer
Sandwich Maker
Electric Jug(Heater) / Travel Kettles
Induction Cooktops
Inverters / stabilizer
Wet Grinders
French Press
Milk/Coffee Frother
Chimneys
Microwave Ovens
Vacuum Cleaners
Fan
CLOTHING
Sarees
Men's Jeans
Tops
Mens Footwear
Shacket
Designer blouses
Women's Haldi Dress
Women's Mehndi Dress
Lavender Saree
Blouse designs
Shirts
Cotton saree blouse designs
Tshirts
Men's Blazer
Dresses
One pieces
Readymade saree
Groom wedding sherwani
Designer Salwar Suits
Bra
Track Pant
Mens Kurta
Party Dresses
Palazzo Suits
Anarkali
Gowns
Cut out dress
Salwar Suits
Kurtis
Kurta set for women
Designer Sarees
Leggings
Shorts
Georgette Sarees
Ethnic Wear
Blouse back design
Jodhpur pants
Adidas Shoes
Reebok Shoes
Nike Shoes
Puma Shoes
Boots
Bata Shoes
Crocs
Woodland Shoes
Skechers Shoes
Sneakers
Womens Boots
Sports Shoes
Loafers
Sandals
Lotto Sports Shoes
Casual Shoes
Womens Skechers Shoes
Asics Sports Shoes
Formal Shoes
School Shoes
GROCERIES
PhonePe Grocery Voucher
Hand Wash
Soap
Cashew Nuts
Sunflower Oil
Eggs
Toilet Cleaner
Harpic Toilet Cleaner
Dettol Soap
Mustard Oil
Biscuits
Cheese
Patanjali Atta
Fortune Oil
Aashirvaad Atta
Tea
BEST SELLING ON FLIPKART
Best Gas Geyser
Kitchen Geyser
Nutri Blenders
Portable Air Cooler
Best Air Cooler
Bags
Hitachi Refrigerator 3 Door
Books
Candles
Helmets
Wall Clocks
Baby Food
Chocolates
Calculators
Lipsticks
Mask
Bangles
Vertiv UPS
Fastrack Watches
Wallets
Gold Coins
Realme Pad Mini
conekt SW2 Smartwatch
Mivi DuoPods a350
Speaker Cleaner
FURNITURE
Furniture
Beds
Dining sets
Wardrobes
TV Units
Tables
Chairs
Shelves
Bean Bags
Office Chairs
Computer Table
Office Tables
Red Sofa
Wakefit Beds
White Sofa
Wakefit Mattress
Green Sofa
Black Sofa
Brown Sofa
Car Accessories
Bike Accessories
Car Dashcams
Vehicle Battery
Engine Oil
Car Air Fresheners
Shampoo
Whey Protein
Homeopathy
Cricket
Cycles
Footballs
Treadmills
Fitness Accessories
Online Guitar
Books Store
Musical Instrument Store
Energy Drinks
Milk Drink Mixes
Protein Supplements
smartphones
back covers
earbuds
smartwatches
fitness bands
laptops
gaming laptops
bluetooth speakers
headphones
digital cameras
home theatre systems
refrigerators
washing machines
air conditioners
water purifiers
mixer-grinders
electric kettles
coffee makers
irons
air purifiers
Handbags
watches
sunglasses
makeup
haircare
fragrances
home lighting
home decor
curtains
wall paintings
photo frames
sofa sets
cupboards
modular kitchen
mandir
mattress
household supplies
diapers
toys
scooters
motorcycles
electric vehicles
cycling
musical instruments
Gift Cards
SuperCoins
Flipkart Plus
Flipkart Flights
Flipkart Minutes
sell old phones
Flipkart Exchange Store
Flipkart Kilos
Flipkart offers
Contact Us
About Us
Careers
Flipkart Stories
Press
Corporate Information
Myntra
Cleartrip
Shopsy
Payments
Shipping
Cancellation & Returns
FAQ
Cancellation & Returns
Terms Of Use
Security
Privacy
Sitemap
Grievance Redressal
EPR Compliance
FSSAI Food Safety Connect App




044-45614700
044-67415800
Become a Seller
Advertise
Gift Cards
Help Cent
 */
