package samplespringboot;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.Objects;

@RestController
@RequestMapping("/api/files")
@Tag(name="Multipart",description = "APIs for uploading file and save")
public class SampleMultiPortController {
    SampleMultiPortController(){
       System.out.println("Execution Dir:"+System.getProperty("user.dir"));
   }
    private static final String uploadDir=System.getProperty("user.dir")+"/upload";


    @PostMapping(value="/profile",consumes = "multipart/form-data")
    ResponseEntity<String> upload(@RequestParam("file") MultipartFile  file,
                                  @RequestParam("data") MultipartFile data){
        try{
            File uploadFile=new File(uploadDir);
            if(!uploadFile.exists()){
                uploadFile.mkdirs();
            }
            File saveFile =new File(uploadDir, (file.getOriginalFilename()));
            file.transferTo(saveFile);
            //data.transferTo(saveFile);
            File savefile2=new File(uploadDir, (data.getOriginalFilename()));
            data.transferTo(savefile2);
            return ResponseEntity.ok("File saved Successfully....");
        }catch(Exception e){
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }

}
