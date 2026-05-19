package samplespringboot.NTFY_url;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;



@Service

public class NTFYNotification {

    private  final String NTFY_URl="https://ntfy.sh/springbootcontroller";


    public void sendnotification(String message){

        try{
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.TEXT_PLAIN);
        HttpEntity<String> request = new HttpEntity<>(message,headers);
        restTemplate.postForEntity(NTFY_URl,request,String.class);

    }catch(Exception e){
            System.out.println("Notification Error:"+e.getMessage());}
    }
}
