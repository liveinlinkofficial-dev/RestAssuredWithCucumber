package resources;

import pojo.AddPlace;
import pojo.Location;

import java.util.ArrayList;
import java.util.List;

public class TestDataBuild {
public AddPlace addPlacePayload(){
    AddPlace p = new AddPlace();
    p.setAccuracy(50);
    p.setAddress("29, side layout, cohen 09");
    p.setLanguage("Frech-IN");
    p.setPhone_number("(+91) 9838933937");
    p.setWebsites("https://rahulshettyacadeny.com");
    p.setName("Frontline house");
    List<String> myList = new ArrayList<String>();
    myList.add("Shoe park");
    myList.add("shop");
    p.setTypes(myList);
    Location l = new Location();
    l.setLat(-38.383494);
    l.setLng(33.427362);
    p.setLocation(l);
    return p;
}
}
